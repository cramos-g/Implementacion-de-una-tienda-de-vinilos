package controlador;

import java.io.IOException;

import dao.ViniloDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Vinilo;

@WebServlet(name = "DetalleServlet", urlPatterns = {"/detalle"})
public class DetalleServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
		String idParam = request.getParameter("id");
		if (idParam == null)
		{
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
			return ;
		}
		
		int idVinilo;

		try {
			idVinilo = Integer.parseInt(idParam);
		} catch (NumberFormatException e)
		{
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
			return ;
		}
		
		Vinilo vinilo = ViniloDAO.buscarPorId(idVinilo);
		if (vinilo == null)
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
		else
		{
			request.setAttribute("vinilo", vinilo);
			request.getRequestDispatcher("/WEB-INF/views/detalle.jsp").forward(request, response);
		}
    }
	
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }
}
