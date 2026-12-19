package controlador;

import java.io.IOException;
import java.util.List;

import dao.ViniloDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Vinilo;

/**
 * Página de inicio (mockup 01).
 * La URL "" es la raíz de la aplicación: localhost:8080/casa-del-vinilo/
 * Pide unos vinilos al DAO para el carrusel y pasa el control a inicio.jsp,
 * porque la JSP no debe acceder a la base de datos (MVC).
 */
@WebServlet("")
public class InicioServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	// número de vinilos que se muestran en el carrusel
	private static final int DESTACADOS = 4;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {
		List<Vinilo> vinilos = ViniloDAO.listarTodos();

		// nos quedamos solo con los primeros
		if (vinilos.size() > DESTACADOS) {
			vinilos = vinilos.subList(0, DESTACADOS);
		}

		request.setAttribute("vinilos", vinilos);
		request.getRequestDispatcher("/WEB-INF/views/inicio.jsp").forward(request, response);
	}
}
