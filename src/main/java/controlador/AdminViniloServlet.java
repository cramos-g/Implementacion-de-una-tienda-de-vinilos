package controlador;

import java.io.IOException;
import java.math.BigDecimal;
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
import validacion.ValidadorVinilo;

@WebServlet(name = "AdminViniloServlet", urlPatterns = {"/admin/vinilos"})
public class AdminViniloServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accion = request.getParameter("accion");
        
        if ("nuevo".equals(accion))
        	mostrarFormularioAlta(request, response);
        else if ("editar".equals(accion))
        	mostrarFormularioEdicion(request, response);
        else
        	mostrarListado(request, response);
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
	
	private void mostrarFormularioEdicion(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		String idParam = request.getParameter("id");
		if (idParam == null)
		{
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
			return ;
		}
		
		int id;
		try {
			id = Integer.parseInt(idParam);
		} catch (NumberFormatException e)
		{
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
			return ;
		}
		
		Vinilo v = ViniloDAO.buscarPorId(id);
		if (v == null)
		{
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return ;
		}
		
		mostrarFormulario(request, response, v, null);
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accion = request.getParameter("accion");
        
        if ("crear".equals(accion))
        	crear(request, response);
        else if ("actualizar".equals(accion))
        	actualizar(request, response);
        else if ("borrar".equals(accion))
        	borrar(request, response);
        else
        	response.sendRedirect(request.getContextPath() + "/admin/vinilos");
    }
	
	private int parsearEntero(String n, int porDefecto)
	{
		try {
			return (Integer.parseInt(n));
		} catch (NumberFormatException e)
		{
			return (porDefecto);
		}
	}
	
	private BigDecimal parsearDecimal(String d)
	{
		if (d == null)
			return (null);
		try {
			return (new BigDecimal(d.replace(',', '.')));
		} catch (NumberFormatException e)
		{
			return (null);
		}
	}
	
	private Categoria buscarCategoria(String id)
	{
		try {
			return (CategoriaDAO.buscarPorId(Integer.parseInt(id)));
		} catch (NumberFormatException e)
		{
			return (null);
		}
	}
	
	private Vinilo construirVinilo(HttpServletRequest request)
	{
		int id = parsearEntero(request.getParameter("id"), 0);
		String nombre = request.getParameter("nombre");
		String artista = request.getParameter("artista");
		String descripcion = request.getParameter("descripcion");
		int stock = parsearEntero(request.getParameter("stock"), -1);
		BigDecimal precio = parsearDecimal(request.getParameter("precio"));
		String imagen = request.getParameter("imagen");
		Categoria categoria = buscarCategoria(request.getParameter("categoria"));
		return (new Vinilo(id, nombre, artista, descripcion, stock, precio, imagen, categoria));
	}
	
	private void crear(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		Vinilo v = construirVinilo(request);
		Map<String, String> errores = ValidadorVinilo.validar(v.getId(), v.getNombre(), v.getArtista(), v.getPrecio(), v.getStock(), v.getImagen(), v.getCategoria());
		
		if (!errores.isEmpty())
		{
			mostrarFormulario(request, response, v, errores);
			return ;
		}
		
		if (ViniloDAO.buscarPorId(v.getId()) != null)
		{
			errores.put("id", "El id del vinilo introducido ya existe. Seleccione otro.");
			mostrarFormulario(request, response, v, errores);
			return ;
		}
		
		ViniloDAO.guardar(v);
		response.sendRedirect(request.getContextPath() + "/admin/vinilos");
	}
	
	private void actualizar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		Vinilo v = construirVinilo(request);
		Map<String, String> errores = ValidadorVinilo.validar(v.getId(), v.getNombre(), v.getArtista(), v.getPrecio(), v.getStock(), v.getImagen(), v.getCategoria());
		
		if (!errores.isEmpty())
		{
			mostrarFormulario(request, response, v, errores);
			return ;
		}
		
		if (ViniloDAO.buscarPorId(v.getId()) == null)
		{
			errores.put("id", "El vinilo que intenta modificar no existe.");
			mostrarFormulario(request, response, v, errores);
			return ;
		}
		
		ViniloDAO.actualizar(v);
		response.sendRedirect(request.getContextPath() + "/admin/vinilos");
	}
	
	private void borrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		int id = parsearEntero(request.getParameter("id"), -1);
		
		if (id <= 0)
		{
			response.sendRedirect(request.getContextPath() + "/admin/vinilos");
			return ;
		}
		
		try {
			ViniloDAO.borrar(id);
			response.sendRedirect(request.getContextPath() + "/admin/vinilos");
		} catch (IllegalStateException e)
		{
			response.sendRedirect(request.getContextPath() + "/admin/vinilos?error=borrado");
		}
	}
}
