package modelo;

import java.io.Serializable;
import java.math.BigDecimal;

import org.hibernate.annotations.Check;

import jakarta.persistence.*;

@Entity
@Table(name = "lineas_pedido")
public class LineaPedido implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name = "cantidad", nullable = false)
	@Check(constraints = "cantidad > 0")
	private int cantidad;
	
	@Column(name = "precio_unitario", nullable = false)
	@Check(constraints = "precio_unitario > 0")
	private BigDecimal precioUnitario;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_pedido", nullable = false)
	private Pedido pedido;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_vinilo", nullable = false)
	private Vinilo vinilo;
	
	public LineaPedido() {}
	
	public LineaPedido(int cantidad, BigDecimal precioUnitario, Pedido pedido, Vinilo vinilo)
	{
		this.cantidad = cantidad;
		this.precioUnitario = precioUnitario;
		this.pedido = pedido;
		this.vinilo = vinilo;
	}

	public int getId() {
		return id;
	}

	public int getCantidad() {
		return cantidad;
	}

	public BigDecimal getPrecioUnitario() {
		return precioUnitario;
	}

	public Pedido getPedido() {
		return pedido;
	}

	public Vinilo getVinilo() {
		return vinilo;
	}
	
	public void setPedido(Pedido p)
	{
		this.pedido = p;
	}
}
