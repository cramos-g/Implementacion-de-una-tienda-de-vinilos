package controlador;

import java.io.IOException;

import dao.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import modelo.Usuario;
import seguridad.AlmacenPasswords;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	// GET: muestra el formulario de login
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	throws IOException, ServletException {
		String webINF = "/WEB-INF/views/login.jsp";
		
		request.getRequestDispatcher(webINF).forward(request, response);
	}
	
	// POST: comprobar email y contraseña 
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	throws IOException, ServletException {
		request.setCharacterEncoding("UTF-8");
		
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		
		Usuario usuario = null;
		if (email != null && password != null && AlmacenPasswords.comprobar(email, password)) {
			usuario = UsuarioDAO.buscarPorEmail(email);
		}
		
		if (usuario == null) {
			// mensaje genérico: no decimos si falla el email o la contraseña
			request.setAttribute("error", "Email o contraseña incorrectos.");
			String webINF = "/WEB-INF/views/login.jsp";
			request.getRequestDispatcher(webINF).forward(request, response);
			return;
		}
		
		// login correcto: guardamos el usuario en la sesión
		HttpSession session = request.getSession();
		session.setAttribute("usuario", usuario);
			
		// si el filtro guardó la pág que se quería ver, volvemos a ella
		String destino = (String) session.getAttribute("destino");
		session.removeAttribute("destino");
		
		if (destino == null) {
			destino = request.getContextPath() + "/catalogo"; 
		
		}
		response.sendRedirect(destino);
	}
}
