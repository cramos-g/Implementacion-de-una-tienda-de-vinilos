package seguridad;
import java.io.IOException;

//Se ejecuta UNA sola vez (botón derecho > Run As > Java Application).
//Mete en passwords.txt las contraseñas de los usuarios que crea script.sql,
//porque esos usuarios están en la BD pero no tienen contraseña en el fichero.
public class CrearUsuariosPrueba {
	public static void main(String[] args) throws IOException {
		AlmacenPasswords.guardar("admin@ejemplo.com", "admin1234");
		AlmacenPasswords.guardar("cliente@ejemplo.com", "cliente1234");

		System.out.println("Contraseñas guardadas en " + System.getProperty("user.home") + "/passwords.txt");
	}

}
