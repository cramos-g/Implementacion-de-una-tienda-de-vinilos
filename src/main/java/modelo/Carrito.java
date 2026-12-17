package modelo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Carrito implements Serializable {
	private static final long serialVersionUID = 1L;
	private List<ItemCarrito> items = new ArrayList<>();
	
	public void agregar(Vinilo v, int cantidad)
	{
		for (ItemCarrito item: items) // Si ya existe un vinilo en el carrito, simplemente suma la cantidad
		{
			if (item.getVinilo().getId() == v.getId())
			{
				item.setCantidad(item.getCantidad() + cantidad);
				return ;
			}
		}
		
		items.add(new ItemCarrito(v, cantidad));
	}
	
	public void modificarCantidad(int idVinilo, int cantidad)
	{
		for (ItemCarrito item: items)
		{
			if (item.getVinilo().getId() == idVinilo)
				item.setCantidad(cantidad);
		}
	}
	
	public void eliminar(int idVinilo)
	{
		items.removeIf(item -> item.getVinilo().getId() == idVinilo);
	}
	
	public BigDecimal getTotal() 
	{
		BigDecimal total = BigDecimal.ZERO;
		BigDecimal cantidad;
		BigDecimal subtotal;
		
		for (ItemCarrito item: items)
		{
			cantidad = BigDecimal.valueOf(item.getCantidad());
			subtotal = item.getVinilo().getPrecio().multiply(cantidad);
			total = total.add(subtotal);
		}
		
		return (total);
	}
	
	public boolean estaVacio()
	{
		return (items.isEmpty());
	}
	
	public List<ItemCarrito> getItems() 
	{
		return (Collections.unmodifiableList(items));
	}
	
	public void vaciar() 
	{
		items.clear();
	}
}
