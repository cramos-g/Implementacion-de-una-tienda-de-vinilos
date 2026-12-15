package validacion;

import java.util.HashMap;
import java.util.Map;

public class ValidadorTarjeta {
	public static Map<String, String> validar(String titular, String numero, String caducidad, String cvv)
	{
		Map<String, String> errores = new HashMap<>();
		
		if (titular == null || titular.isBlank())
			errores.put("titular", "El titular no puede estar vacío.");
		if (numero.length() < 13 || numero.length() > 19)
			errores.put("numero", "El número de tarjeta debe contener entre 13 y 19 dígitos.");
		if (caducidad == null || caducidad.isBlank())
			errores.put("caducidad",  "La caducidad no puede estar vacía.");
		else if (caducidad.length() > 7)
			errores.put("caducidad", "La caducidad no puede contener más de 7 carácteres.");
		else if (caducidad.charAt(2) != '/')
			errores.put("caducidad", "El formato de la caducidad debe ser: MM/AAAA.");
		else
		{
			String [] caducidadSeparada = caducidad.split("/");
			if (Integer.parseInt(caducidadSeparada[0]) < 1 || Integer.parseInt(caducidadSeparada[0]) > 12)
				errores.put("caducidad", "El mes tiene que ser un número entre 1 y 12.");
			if (Integer.parseInt(caducidadSeparada[1]) < 2026 || Integer.parseInt(caducidadSeparada[1]) > 2099)
				errores.put("caducidad", "El año tiene que ser posterior a 2026 y anterior a 2099.");
		}
		if (cvv == null || cvv.isBlank())
			errores.put("cvv",  "El cvv no puede estar vacío.");
		else if (cvv.length() != 3)
			errores.put("cvv",  "El cvv tiene que contener tres dígitos.");
		
		return (errores);
	}
}
