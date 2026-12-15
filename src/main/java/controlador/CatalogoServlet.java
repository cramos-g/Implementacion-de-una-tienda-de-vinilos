package controlador;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Vinilo;

import java.io.IOException;
import java.util.List;

import dao.ViniloDAO;
@WebServlet(name = "CatalogoServlet", urlPatterns = {"/catalogo"})
public class CatalogoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
		List<Vinilo> vinilos;
		Integer idCategoria = null;
		
		if (request.getParameter("categoria") != null)
		{
			try {
				idCategoria = Integer.parseInt(request.getParameter("categoria"));
			} catch (NumberFormatException e)
			{
				response.sendError(HttpServletResponse.SC_BAD_REQUEST);
				return ;
			}
		}
		
		String texto = request.getParameter("texto");
		
		if (texto != null && !texto.isBlank())
			vinilos = ViniloDAO.buscarPorTexto(texto);
		else if (idCategoria != null)
			vinilos = ViniloDAO.buscarPorCategoria(idCategoria);
		else
			vinilos = ViniloDAO.listarTodos();
		
		request.setAttribute("vinilos", vinilos);
		request.getRequestDispatcher("/WEB-INF/views/catalogo.jsp").forward(request, response);
    }
	
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }
}
