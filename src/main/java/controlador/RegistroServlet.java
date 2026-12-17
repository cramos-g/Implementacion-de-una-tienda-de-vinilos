package controlador;

import java.io.IOException;
import java.util.Map;

import dao.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Rol;
import modelo.Usuario;
import seguridad.AlmacenPasswords;
import validacion.ValidadorUsuario;

@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	// GET: muestra el formulario vacío
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
		throws IOException, ServletException {
		String webINF = "/WEB-INF/views/registro.jsp";
		request.getRequestDispatcher(webINF).forward(request, response);
	}
	
	// POST: recibe el formulario, valida y guarda
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
		throws IOException, ServletException {
		request.setCharacterEncoding("UTF-8");
		String nombre = request.getParameter("nombre");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String confirmacion = request.getParameter("confirmacion");
		
		Map<String, String> errores = ValidadorUsuario.validar(nombre, email, password, confirmacion);
		
		if (!errores.isEmpty()) {
			// hay errores: volvemos al formulario con los mensajes
			String webINF = "/WEB-INF/views/registro.jsp";
			
			request.setAttribute("errores", errores);
			request.getRequestDispatcher(webINF).forward(request, response);
			return;
		}
		
		// todo ok: usuario en la BD y contraseña cifrada en el fichero
		UsuarioDAO.guardar(new Usuario(nombre, email, Rol.CLIENTE));
		AlmacenPasswords.guardar(email, password);
		response.sendRedirect(request.getContextPath() + "/login");
	}
}
