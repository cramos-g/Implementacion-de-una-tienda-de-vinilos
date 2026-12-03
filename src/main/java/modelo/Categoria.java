package modelo;

import java.io.Serializable;

import jakarta.persistence.*;

@Entity
@Table(name = "categorias")
public class Categoria implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int	id;
	
	@Column(name = "nombre", nullable = false, unique = true, length = 50)
	private String nombre;
	
	public Categoria() {}
	
	public Categoria(String nombre)
	{
		this.nombre = nombre;
	}

	public int getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}
}
