package controlador;
import java.io.IOException;

import dao.ViniloDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import modelo.Carrito;
import modelo.ItemCarrito;
import modelo.Vinilo;

/*
 * Controlador del carrito:
 * 
 * GET 	/carrito										-> muestra carrito.jsp
 * POST /carrito accion=anadir		idVinilo, cantidad  -> añade
 * POST	/carrito accion=modificar 	idVinilo, cantidad	-> cambia la cantidad
 * POST /carrito accion=eliminar	idVinilo			-> quita el artículo
 * 
 * Lo que hacemos es que el carrito vive en la sesión con el nombre "carrito"
 * CompraServlet lo lee con ese mismo nombre.
 * Acceso: solo con la sesión iniciada comprobada por FiltroAutenticacion
 */

@WebServlet("/carrito")
public class CarritoServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	// GET: mostrar carrito
	protected void doGet (HttpServletRequest request, HttpServletResponse response) 
	throws IOException, ServletException {
		HttpSession session = request.getSession();
		Carrito carrito = obtenerCarrito(session);
		
		// el mensaje se ha guardado en la sesión antes del redirect: lo pasamos al request y lo borramos
		request.setAttribute("error", session.getAttribute("errorCarrito"));
		session.removeAttribute("errorCarrito");
		
		request.setAttribute("carrito", carrito);
		String webINF = "/WEB-INF/views/carrito.jsp";
		request.getRequestDispatcher(webINF).forward(request, response);
	}
	
	// POST: sirve para añadir, modificar o eliminar
	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
	throws IOException, ServletException {
		request.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession();
		Carrito carrito = obtenerCarrito(session);
		
		String accion = request.getParameter("accion");
		int idVinilo, cantidad;
		
		try {
			idVinilo = Integer.parseInt(request.getParameter("idVinilo"));
			// para eliminar no es necesario que haya cantidad
			cantidad = "eliminar".equals(accion) ? 0 : Integer.parseInt(request.getParameter("cantidad"));
		} catch (NumberFormatException e) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);  // ?idVinilo=abc o sin parámetro
			return;
		}
		
		String error = null;
		if ("anadir".equals(accion)) {
			error = anadir(carrito, idVinilo, cantidad);
		} else if ("modificar".equals(accion)) {
			error = modificar(carrito, idVinilo, cantidad);
		} else if ("eliminar".equals(accion)) {
			carrito.eliminar(idVinilo);
		} else {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
			return;
		}
		
		if (error != null) {
			session.setAttribute("errorCarrito", error);
		}
		
		// redirect después del POST: al recargar la página no se repite la operación
		response.sendRedirect(request.getContextPath() + "/carrito");
	}

	/**
	 * Cambia la cantidad de un artículo. Si supera el stock, no se cambia
	 * y se muestra el máximo disponible. Con cantidad 0 se elimina el artículo.
	 * @param carrito
	 * @param idVinilo
	 * @param cantidad
	 * @return mensaje de error, o null si todo ha ido bien
	 */
	private String modificar(Carrito carrito, int idVinilo, int cantidad) {
		// TODO Auto-generated method stub
		if (cantidad < 0) {
			return "La cantidad no puede ser negativa.";
		}
		if (cantidad == 0) {
			carrito.eliminar(idVinilo);
			return null;
		}

		Vinilo vinilo = ViniloDAO.buscarPorId(idVinilo);
		if (vinilo == null) {
			carrito.eliminar(idVinilo);
			return "Ese vinilo ya no existe y se ha quitado del carrito.";
		}
		if (cantidad > vinilo.getStock()) {
			return "No hay stock suficiente de \"" + vinilo.getNombre() + "\". Máximo disponible: "
					+ vinilo.getStock() + ".";
		}

		carrito.modificarCantidad(idVinilo, cantidad);
		return null;
	}


	/**
	 * Añade un vinilo comprobando el stock real
	 * @param carrito
	 * @param idVinilo
	 * @param cantidad
	 * @return mensaje de error, o null si todo ha ido bien
	 */
	private String anadir(Carrito carrito, int idVinilo, int cantidad) {
		// TODO Auto-generated method stub
		if (cantidad < 1) {
			return "La cantidad debe ser al menos 1";
		}
		
		Vinilo vinilo = ViniloDAO.buscarPorId(idVinilo);
		if (vinilo == null) {
			return "Ese vinilo ya no existe.";
		}
		if (vinilo.getStock() == 0) {
			return "\"" + vinilo.getNombre() + "\" está agotado.";
		}
		
		int enCarrito = cantidadEnCarrito(carrito, idVinilo);
		if (enCarrito + cantidad > vinilo.getStock()) {
			int puedesAnadir = vinilo.getStock() - enCarrito;
			return "No hay stock suficiente de \"" + vinilo.getNombre() + "\". Máximo disponible: "
					+ vinilo.getStock() + " (ya tienes " + enCarrito + " en el carrito, puedes añadir " 
					+ puedesAnadir + ").";
		}
		
		carrito.agregar(vinilo, cantidad);
		return null;
	}

	// cuántas unidades de ese vinilo hay ya en el carrito
	private int cantidadEnCarrito(Carrito carrito, int idVinilo) {
		// TODO Auto-generated method stub
		for (ItemCarrito item : carrito.getItems()) {
			if (item.getVinilo().getId() == idVinilo) {
				return item.getCantidad();
			}
		}
		return 0;
	}

	// devuelve el carrito de la sesión; si no existe, lo crea 
	private Carrito obtenerCarrito(HttpSession session) {
		// TODO Auto-generated method stub
		Carrito carrito = (Carrito) session.getAttribute("carrito");
		if (carrito == null) {
			carrito = new Carrito();
			session.setAttribute("carrito", carrito);
		}
		return carrito;
	}
}
