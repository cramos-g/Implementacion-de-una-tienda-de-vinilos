package validacion;
import java.util.HashMap;
import java.util.Map;

import dao.UsuarioDAO;
public class ValidadorUsuario {
	// creamos un método en la que validemos: nombre, email, contraseña y la confirmación
	public static Map<String, String> validar (String nombre, String email, String password, String confirmacion) {
		Map<String, String> errores = new HashMap<>(); 
		
		if (nombre == null || nombre.isBlank()) 
			errores.put("nombre", "El nombre no puede estar vacío");
		else if (nombre.length() > 100)
			errores.put("nombre", "El nombre no puede tener más de 100 caracteres");
		
		if (email == null || email.isBlank()) 
			errores.put("email", "El email no puede estar vacío");
		else if (email.length() > 100)
			errores.put("email", "El email no puede tener más de 100 caracteres");
		else if (!email.contains("@") || !email.contains("."))
			errores.put("email", "El email no tiene un formato válido");
		else if (UsuarioDAO.buscarPorEmail(email) != null) 
			errores.put("email", "Ya existe una cuenta con ese email.");
		
		if (password == null || password.length() < 8) 
			errores.put("password", "La contraseña debe tener al menos 8 caracteres");
		
		if (confirmacion == null || !confirmacion.equals(password))
			errores.put("confirmacion", "Las contraseñas no coinciden");
		
		return (errores);
	}
}
