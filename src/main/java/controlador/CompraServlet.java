package controlador;

import java.io.IOException;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import modelo.Carrito;
import modelo.Pedido;
import modelo.Usuario;
import pago.PasarelaSimulada;
import servicios.CompraService;
import servicios.StockInsuficienteException;

@WebServlet(name = "CompraServlet", urlPatterns = {"/compra"})
public class CompraServlet extends HttpServlet {
private static final long serialVersionUID = 1L;
	
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession sesion = request.getSession();
        Carrito c = (Carrito) sesion.getAttribute("carrito");
        if (c == null || c.estaVacio())
        {
        	response.sendRedirect(request.getContextPath() + "/carrito");
        	return ;
        }
        request.getRequestDispatcher("/WEB-INF/views/compra.jsp").forward(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        HttpSession sesion = request.getSession();
        
        Usuario u = (Usuario) sesion.getAttribute("usuario");
        if (u == null)
        {
        	response.sendRedirect(request.getContextPath() + "/login");
        	return ;
        }
        
        Carrito c = (Carrito) sesion.getAttribute("carrito");
        if (c == null || c.estaVacio())
        {
        	response.sendRedirect(request.getContextPath() + "/carrito");
        	return ;
        }
        
        String titular = request.getParameter("titular");
        String numero = request.getParameter("numero");
        String caducidad = request.getParameter("caducidad");
        String cvv = request.getParameter("cvv");
        
        Map<String, String> errores = PasarelaSimulada.procesar(titular, numero, caducidad, cvv);
        if (!errores.isEmpty())
        {
        	mostrarFormulario(request, response, errores, titular);
        	return ;
        }
        
        Pedido p;
        try {
        	p = CompraService.realizarCompra(u, c);
        } catch (StockInsuficienteException e)
        {
        	errores.put("general", e.getMessage());
        	mostrarFormulario(request, response, errores, titular);
        	return ;
        } catch (IllegalStateException e)
        {
        	errores.put("general", "No se pudo completar la compra. Inténtalo de nuevo.");
        	mostrarFormulario(request, response, errores, titular);
        	return ;
        }
        
        c.vaciar();
        response.sendRedirect(request.getContextPath() + "/pedidos?id="+p.getId());
    }
    
    private void mostrarFormulario(HttpServletRequest request, HttpServletResponse response, Map<String, String> errores, String titular) throws ServletException, IOException {
    	request.setAttribute("errores", errores);
    	request.setAttribute("titular", titular);
    	request.getRequestDispatcher("/WEB-INF/views/compra.jsp").forward(request, response);
    }
}
