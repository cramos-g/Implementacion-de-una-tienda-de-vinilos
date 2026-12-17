package filtros;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter(urlPatterns = {"/carrito", "/compra", "/pedidos", "/admin/*"})
public class FiltroAutenticacion implements Filter {

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		// TODO Auto-generated method stub
		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse resp = (HttpServletResponse) response; 
		HttpSession session = req.getSession();
		
		if (session.getAttribute("usuario") == null) {
			// no ha iniciado sesión: guardamos la página que quería ver y lo mandamos al login
			String destino = req.getRequestURI();
			if (req.getQueryString() != null) {
				destino = destino + "?" + req.getQueryString();
			}
			
			session.setAttribute("destino", destino);
			resp.sendRedirect(req.getContextPath() + "/login");
			return;
		}
		
		// tiene sesion: dejamos pasar la petición
		chain.doFilter(request, response);
	}
	
	

}
