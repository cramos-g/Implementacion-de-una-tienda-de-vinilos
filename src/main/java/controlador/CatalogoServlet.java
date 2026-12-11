package controlador;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import dao.ViniloDAO;
@WebServlet("/catalogo")
public class CatalogoServlet extends HttpServlet{
	
	private final ViniloDAO viniloDao = new ViniloDAO();
	
	

}
