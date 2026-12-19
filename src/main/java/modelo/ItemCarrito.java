package modelo;

import java.io.Serializable;
import java.math.BigDecimal;

// NO ES UNA ENTIDAD JPA
public class ItemCarrito implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private Vinilo vinilo;
	private int cantidad;
	
	public ItemCarrito(Vinilo vinilo, int cantidad)
	{
		this.vinilo = vinilo;
		this.cantidad = cantidad;
	}

	public Vinilo getVinilo() {
		return vinilo;
	}

	public int getCantidad() {
		return cantidad;
	}
	
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	
	// precio x cantidad; lo usa carrito.jsp para no hacer cálculos en la vista
	public BigDecimal getSubtotal() {
		return vinilo.getPrecio().multiply(BigDecimal.valueOf(cantidad));
	}
}
