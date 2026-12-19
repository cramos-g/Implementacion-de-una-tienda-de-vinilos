<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
String error = (String) request.getAttribute("error");
String email = request.getParameter("email") != null ? request.getParameter("email") : "";
//escapamos los caracteres especiales para evitar XSS
email = email.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Iniciar sesión - Casa del Vinilo</title>
</head>
<body>
	<h1>Iniciar sesión</h1>

	<%
	if (error != null) {
	%>
	<p style="color: red"><%=error%></p>
	<%
	}
	%>

	<form action="<%=request.getContextPath()%>/login" method="post">
		<label>Email</label><br> <input type="email" name="email"
			value="<%=email%>" placeholder="nombre@correo.com"><br>

		<label>Contraseña</label><br> <input type="password"
			name="password"><br>

		<button type="submit">Entrar</button>
	</form>

	<p>
		¿No tienes cuenta? <a href="<%=request.getContextPath()%>/registro">Regístrate</a>
	</p>
</body>
</html>