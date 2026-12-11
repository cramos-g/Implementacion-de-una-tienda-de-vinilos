package controlador;

import java.io.IOException;
import java.util.List;

import dao.PedidoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import modelo.Pedido;
import modelo.Usuario;

/**
 * Controlador de los pedidos del usuario.
 *
 *   /pedidos        -> historial de pedidos (RF-29)  -> pedidos.jsp
 *   /pedidos?id=X   -> resumen de un pedido (RF-28)  -> pedido.jsp
 *
 * Método: solo GET.
 * Acceso: solo con sesión iniciada (lo comprueba FiltroAutenticacion, RF-08).
 */
@WebServlet(name = "PedidosServlet", urlPatterns = {"/pedidos"})
public class PedidosServlet extends HttpServlet {
	
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
     response.setContentType("text/html;charset=UTF-8");
    	
    	// el usuario será guardado en la clase LoginServlet en la sesión cuyo nombre será "usuario"
    	Usuario usuario = (Usuario) request.getSession().getAttribute("usuario");
    	
    	if (usuario == null) {
    	    response.sendRedirect(request.getContextPath() + "/login");
    	    return;
    	}
    	
    	/*
    	 * Recogemos el idParam porque tiene la siguiente intención:
    	 * Si el usuario abre /pedidos, el idParem vale null y el servlet lo que hace es
    	 * listar todos los pedidos en pedidos.jsp
    	 * 
    	 * Si el usuario abre /pedidos?id=5 el idParem vale "5" con lo cual se va a mostrar
    	 * el pedido número 5 en pedido.jsp 
    	 */
    	
    	// aquí están todos los pedidos de este usuario
    	List<Pedido> pedidos = PedidoDAO.buscarPorUsuario(usuario.getId());
    	
    	String idParam = request.getParameter("id");
    	
    	// realizamos el historial de pedidos poniendo como condición si idParam es nulo 
    	// y enviamos los datos del servlet a JSP
    	if (idParam == null) {
    		request.setAttribute("pedidos", pedidos);
            request.getRequestDispatcher("/WEB-INF/views/pedidos.jsp").forward(request, response);
    	} else {
    		// realizamos el resumen de un pedido
    		Pedido pedido = buscarPedido(pedidos,idParam);
    		if (pedido == null) {
    			// el id no es un nº, no existe, o es de OTRO usuario
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
    		} else {
                request.setAttribute("pedido", pedido);
                request.getRequestDispatcher("/WEB-INF/views/pedido.jsp").forward(request, response);
    		}
    	}
    	
    	
    	
    }

    /**
     * Busca un pedido por su id dentro de la lista de pedidos del usuario en sesión.
     * Así un usuario no puede ver el pedido de otro cambiando el id de la URL (RF-28).
     *
     * @param pedidos lista de pedidos del usuario, obtenida con PedidoDAO.buscarPorUsuario
     * @param idParam valor del parámetro "id" de la URL, tal como llega (String)
     * @return el pedido con ese id si pertenece al usuario; null si el id no es un
     * número válido o si el pedido no está en la lista (no existe o es de otro usuario)
     */
	private Pedido buscarPedido(List<Pedido> pedidos, String idParam) {
		int id; 
		try {
			// getParameter siempre devuelve String
			id = Integer.parseInt(idParam); 
		} catch (NumberFormatException e) {
			return null;		// ?id=abc
		}
		
		for (Pedido pedido : pedidos) {
			if(pedido.getId()==id) {
				return pedido;
			}
		}
		return null;
	}
	
	// Solo GET: la tabla de controladores dice que /pedidos únicamente admite GET.
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
