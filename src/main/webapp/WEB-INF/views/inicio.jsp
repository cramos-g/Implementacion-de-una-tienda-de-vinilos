<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List, modelo.Vinilo, modelo.Usuario"%>

<%
	List<Vinilo> vinilos = (List<Vinilo>) request.getAttribute("vinilos");
	Usuario usuario = (Usuario) session.getAttribute("usuario");

	// el nombre lo escribe el usuario al registrarse: lo escapamos (XSS)
	String nombre = "";
	if (usuario != null) {
		nombre = usuario.getNombre().replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
	}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Casa del Vinilo</title>
</head>

<body>

	<h1>Casa del Vinilo</h1>
	<p>Tu tienda de discos de vinilo: clásicos del rock, jazz, pop y lo último de la música urbana.</p>

	<p>
		<a href="<%= request.getContextPath() %>/catalogo">Ver catálogo</a>
		<% if (usuario == null) { %>
		<a href="<%= request.getContextPath() %>/registro">Crear cuenta</a>
		<% } else { %>
		Hola, <%= nombre %>
		<% } %>
	</p>

	<h2>Destacados</h2>

	<% for (Vinilo v : vinilos) { %>
	<div>
		<a href="<%= request.getContextPath() %>/detalle?id=<%= v.getId() %>">
			<img src="<%= request.getContextPath() %>/img/vinilos/<%= v.getImagen() %>" width="150"><br>
			<b><%= v.getNombre() %></b>
		</a><br>
		<%= v.getArtista() %><br>
		<%= v.getPrecio() %> €
	</div>
	<% } %>

	<h2>¿Buscas algo en concreto?</h2>
	<p>Busca por artista o álbum y filtra por género en el catálogo.</p>
	<p>
		<a href="<%= request.getContextPath() %>/catalogo">Ver catálogo</a>
	</p>

</body>
</html>
