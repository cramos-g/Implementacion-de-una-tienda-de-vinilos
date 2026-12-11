package modelo;

import java.io.Serializable;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name = "nombre", nullable = false, length = 100)
	private String nombre;
	
	@Column(name = "email", nullable = false, unique = true, length = 100)
	private String email;
	
	@Column(name = "rol", nullable = false)
	@Enumerated(EnumType.STRING)
	private Rol rol = Rol.CLIENTE;
	
	public Usuario () {}
	
	public Usuario(String nombre, String email, Rol rol)
	{
		this.nombre = nombre;
		this.email = email;
		this.rol = rol;
	}

	public int getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public String getEmail() {
		return email;
	}

	public Rol getRol() {
		return rol;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setRol(Rol rol) {
		this.rol = rol;
	}
}
