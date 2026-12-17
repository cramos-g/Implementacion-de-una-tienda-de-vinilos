package controlador;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import dao.CategoriaDAO;
import dao.ViniloDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Categoria;
import modelo.Vinilo;

@WebServlet(name = "CatalogoServlet", urlPatterns = {"/admin/vinilos"})
public class AdminViniloServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accion = request.getParameter("accion");
        
        if ("nuevo".equals(accion))
        	mostrarFormularioAlta(request, response);
    }
	
	private void mostrarListado (HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		List<Vinilo> vinilos = ViniloDAO.listarTodos();
        request.setAttribute("vinilos", vinilos);
        request.getRequestDispatcher("/WEB-INF/views/admin/vinilos.jsp").forward(request, response);
	}
	
	private void mostrarFormularioAlta (HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		mostrarFormulario(request, response, null, null);
	}
	
	private void mostrarFormulario (HttpServletRequest request, HttpServletResponse response, Vinilo vinilo, Map<String, String> errores) throws ServletException, IOException 
	{
		request.setAttribute("categorias", CategoriaDAO.listarTodas());
		request.setAttribute("vinilo", vinilo);
		request.setAttribute("errores", errores);
		request.getRequestDispatcher("/WEB-INF/views/admin/formulario-vinilo.jsp").forward(request, response);
	}
}
