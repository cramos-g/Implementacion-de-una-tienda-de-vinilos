package validacion;

import java.time.YearMonth;
import java.util.HashMap;
import java.util.Map;

public class ValidadorTarjeta {
	public static Map<String, String> validar(String titular, String numero, String caducidad, String cvv)
	{
		Map<String, String> errores = new HashMap<>();
		
		if (titular == null || titular.isBlank())
			errores.put("titular", "El titular no puede estar vacío.");
		
		if (numero == null || numero.isBlank())
			errores.put("numero", "El número de tarjeta no puede estar vacío.");
		else if (!numero.matches("\\d{13,19}"))
			errores.put("numero", "El número de tarjeta debe contener entre 13 y 19 dígitos.");
		
		if (caducidad == null || caducidad.isBlank())
			errores.put("caducidad", "La caducidad no puede estar vacía.");
		else if (!caducidad.matches("(0[1-9]|1[0-2])/\\d{4}"))
			errores.put("caducidad", "El formato de la caducidad debe ser MM/AAAA.");
		else {
			int mes = Integer.parseInt(caducidad.substring(0, 2));
			int anio = Integer.parseInt(caducidad.substring(3));
			if(YearMonth.of(anio, mes).isBefore(YearMonth.now()))
				errores.put("caducidad", "La tarjeta está caducada.");
		}
		
		if (cvv == null || cvv.isBlank())
			errores.put("cvv",  "El CVV no puede estar vacío.");
		else if (!cvv.matches("\\d{3}"))
			errores.put("cvv",  "El CVV debe contener tres dígitos.");
		
		return (errores);
	}
}
