package modelo;

import java.io.Serializable;
import java.math.BigDecimal;

import org.hibernate.annotations.Check;

import jakarta.persistence.*;

@Entity
@Table(name = "vinilos")
public class Vinilo implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	private int id;
	
	@Column(name = "nombre", nullable = false, length = 150)
	private String nombre;
	
	@Column(name = "artista", nullable = false, length = 150)
	private String artista;
	
	@Column(name = "descripcion", columnDefinition = "TEXT")
	private String descripcion;
	
	@Column(name = "stock", nullable = false)
	@Check(constraints = "stock >= 0")
	private int stock = 0;
	
	@Column(name = "precio", nullable = false, precision = 10, scale = 2)
	@Check(constraints="precio > 0")
	private BigDecimal precio;
	
	@Column(name = "imagen", length = 255)
	private String imagen;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="id_categoria", nullable = false)
	private Categoria categoria;
	
	public Vinilo() {}
	
	public Vinilo(int id, String nombre, String artista, String descripcion, int stock, BigDecimal precio, String imagen, Categoria categoria)
	{
		this.id = id;
		this.nombre = nombre;
		this.artista = artista;
		this.descripcion = descripcion;
		this.stock = stock;
		this.precio = precio;
		this.imagen = imagen;
		this.categoria = categoria;
	}

	public int getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public String getArtista() {
		return artista;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public int getStock() {
		return stock;
	}

	public BigDecimal getPrecio() {
		return precio;
	}

	public String getImagen() {
		return imagen;
	}

	public Categoria getCategoria() {
		return categoria;
	}
}
