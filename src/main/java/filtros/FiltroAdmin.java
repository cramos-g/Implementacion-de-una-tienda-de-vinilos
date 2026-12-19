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
import modelo.Rol;
import modelo.Usuario;

@WebFilter(urlPatterns = {"/admin/*"})
public class FiltroAdmin implements Filter {

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse resp = (HttpServletResponse) response;
		HttpSession session = req.getSession();

		Usuario usuario = (Usuario) session.getAttribute("usuario");

		if (usuario == null) {
			// sin sesión: igual que FiltroAutenticacion, guardamos la página y vamos al login
			// (con @WebFilter no se sabe qué filtro se ejecuta antes, así que lo comprobamos aquí también)
			String destino = req.getRequestURI();
			if (req.getQueryString() != null) {
				destino = destino + "?" + req.getQueryString();
			}
			session.setAttribute("destino", destino);
			resp.sendRedirect(req.getContextPath() + "/login");
			return;
		}

		if (usuario.getRol() != Rol.ADMIN) {
			// cliente sin permiso: página de acceso no permitido (mockup 10)
			resp.setStatus(HttpServletResponse.SC_FORBIDDEN);
			req.getRequestDispatcher("/WEB-INF/views/acceso-no-permitido.jsp").forward(request, response);
			return;
		}

		chain.doFilter(request, response);
	}
}
