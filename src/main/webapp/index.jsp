<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="modelo.Usuario"%>
<%
    Usuario usuario = (Usuario) session.getAttribute("usuario");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Pruebas</title>
</head>
<body>
    <h1>Página de pruebas</h1>

    <p>
        Usuario en sesión:
        <% if (usuario == null) { %>
            <b>ninguno</b>
        <% } else { %>
            <b><%= usuario.getNombre() %></b> (<%= usuario.getRol() %>)
        <% } %>
    </p>

    <h2>Públicas</h2>
    <ul>
        <li><a href="catalogo">Catálogo</a></li>
        <li><a href="vinilo?id=1">Detalle del vinilo 1</a></li>
        <li><a href="registro">Registro</a></li>
        <li><a href="login">Login</a></li>
    </ul>

    <h2>Con sesión</h2>
    <ul>
        <li><a href="carrito">Carrito</a></li>
        <li><a href="compra">Compra</a></li>
        <li><a href="pedidos">Mis pedidos</a></li>
        <li><a href="pedidos?id=1">Pedido 1</a></li>
        <li><a href="pedidos?id=abc">Pedido con id inválido (debe dar 404)</a></li>
    </ul>

    <h2>Administrador</h2>
    <ul>
        <li><a href="admin/vinilos">Gestión de vinilos</a></li>
    </ul>

    <form action="logout" method="post">
        <button type="submit">Cerrar sesión</button>
    </form>
</body>
</html>