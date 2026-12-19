<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.Map"%>

<%
	Map<String, String> errores = (Map<String, String>) request.getAttribute("errores");
	
	String nombre = request.getParameter("nombre") != null ? request.getParameter("nombre") : "";
	String email = request.getParameter("email") != null ? request.getParameter("email") : ""; 
	nombre = nombre.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
	email = email.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Crear cuenta - Casa del Vinilo</title>
</head>

<body>

	<h1>Crear cuenta</h1>
	<p>Regístrate para poder comprar</p>

	<form action="<%= request.getContextPath() %>/registro" method="post">
		<label>Nombre</label><br> <input type="text" name="nombre"
			value="<%= nombre %>" placeholder="Escribe tu nombre"><br>
		<% if (errores != null && errores.get("nombre") != null) { %>
		<span style="color: red"><%= errores.get("nombre") %></span><br>
		<% } %>

		<label>Email</label><br> <input type="email" name="email"
			value="<%= email %>" placeholder="nombre@correo.com"><br>
		<% if (errores != null && errores.get("email") != null) { %>
		<span style="color: red"><%= errores.get("email") %></span><br>
		<% } %>

		<label>Contraseña</label><br> <input type="password"
			name="password"><br> <small>Mínimo 8 caracteres</small><br>
		<% if (errores != null && errores.get("password") != null) { %>
		<span style="color: red"><%= errores.get("password") %></span><br>
		<% } %>

		<label>Confirmar contraseña</label><br> <input type="password"
			name="confirmacion"><br>
		<% if (errores != null && errores.get("confirmacion") != null) { %>
		<span style="color: red"><%= errores.get("confirmacion") %></span><br>
		<% } %>

		<button type="submit">Registrarse</button>
	</form>

	<p> ¿Ya tienes cuenta? 
		<a href="<%= request.getContextPath() %>/login">Inicia sesión</a>
	</p>

</body>

</html>