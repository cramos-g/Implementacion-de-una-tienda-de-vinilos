<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="modelo.Carrito, modelo.ItemCarrito, modelo.Vinilo"%>

<%
	Carrito carrito = (Carrito) request.getAttribute("carrito");
	String error = (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Carrito - Casa del Vinilo</title>
</head>

<body>

	<h1>Tu carrito</h1>

	<% if (error != null) { %>
	<p style="color: red"><%= error %></p>
	<% } %>

	<% if (carrito == null || carrito.estaVacio()) { %>

	<p>Tu carrito está vacío.</p>
	<p>
		<a href="<%= request.getContextPath() %>/catalogo">Ir al catálogo</a>
	</p>

	<% } else { %>

	<table>
		<tr>
			<th>Vinilo</th>
			<th>Precio</th>
			<th>Cantidad</th>
			<th>Subtotal</th>
			<th></th>
		</tr>

		<% for (ItemCarrito item : carrito.getItems()) {
			Vinilo v = item.getVinilo();
		%>
		<tr>
			<td>
				<img src="<%= request.getContextPath() %>/img/vinilos/<%= v.getImagen() %>" width="60"><br>
				<a href="<%= request.getContextPath() %>/detalle?id=<%= v.getId() %>"><%= v.getNombre() %></a><br>
				<small><%= v.getArtista() %></small>
			</td>
			<td><%= v.getPrecio() %> €</td>
			<td>
				<form action="<%= request.getContextPath() %>/carrito" method="post">
					<input type="hidden" name="accion" value="modificar">
					<input type="hidden" name="idVinilo" value="<%= v.getId() %>">
					<input type="number" name="cantidad" value="<%= item.getCantidad() %>" min="0">
					<button type="submit">Actualizar</button>
				</form>
			</td>
			<td><%= item.getSubtotal() %> €</td>
			<td>
				<form action="<%= request.getContextPath() %>/carrito" method="post">
					<input type="hidden" name="accion" value="eliminar">
					<input type="hidden" name="idVinilo" value="<%= v.getId() %>">
					<button type="submit">Eliminar</button>
				</form>
			</td>
		</tr>
		<% } %>
	</table>

	<p>
		<b>Total: <%= carrito.getTotal() %> €</b>
	</p>

	<p>
		<a href="<%= request.getContextPath() %>/catalogo">Seguir comprando</a>
		<a href="<%= request.getContextPath() %>/compra">Tramitar pedido</a>
	</p>

	<% } %>

</body>
</html>
