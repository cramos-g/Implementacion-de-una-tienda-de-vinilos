<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Acceso no permitido - Casa del Vinilo</title>
</head>

<body>

	<h1>Acceso no permitido</h1>
	<p>Esta página solo está disponible para administradores.</p>

	<p>
		<a href="<%= request.getContextPath() %>/">Volver al inicio</a>
	</p>

</body>
</html>
