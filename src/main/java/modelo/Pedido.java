package modelo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Check;

import jakarta.persistence.*;

@Entity
@Table(name = "pedidos")
public class Pedido implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name = "numero", nullable = false, unique = true, length = 20)
	private String numero;
	
	@Column(name = "fecha", nullable = false)
	private LocalDateTime fecha;
	
	@Column(name = "total", nullable = false, precision = 10, scale = 2)
	@Check(constraints = "total >= 0")
	private BigDecimal total;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_usuario", nullable = false)
	private Usuario usuario;
	
	@OneToMany(mappedBy="pedido", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<LineaPedido> lineas = new ArrayList<>();
	
	public Pedido() {}
	
	public Pedido(String numero, LocalDateTime fecha, BigDecimal total, Usuario usuario)
	{
		this.numero = numero;
		this.fecha = fecha;
		this.total = total;
		this.usuario = usuario;
	}

	public int getId() {
		return id;
	}

	public String getNumero() {
		return numero;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public BigDecimal getTotal() {
		return total;
	}

	public Usuario getUsuario() {
		return usuario;
	}
	
	public List<LineaPedido> getLineas() {
		return lineas;
	}
	
	public void addLinea(LineaPedido linea)
	{
		lineas.add(linea);
		linea.setPedido(this);
	}
}
