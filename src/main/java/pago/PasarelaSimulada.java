package pago;

import java.util.Map;

import validacion.ValidadorTarjeta;

public class PasarelaSimulada {
	private static final String TARJETA_DENEGADA = "4000000000000002";
	
	public static Map<String, String> procesar(String titular, String numero, String caducidad, String cvv)
	{
		String numeroLimpio;
		
		if (numero != null)
			numeroLimpio = numero.replace(" ", "");
		else
			numeroLimpio = null;
		
		Map<String, String> resultado = ValidadorTarjeta.validar(titular, numeroLimpio, caducidad, cvv);
		if (!resultado.isEmpty()) // Si no está vacío, ya contendrá errores, no es necesario procesarlo.
			return (resultado);
		
		if (TARJETA_DENEGADA.equals(numeroLimpio))
			resultado.put("pago", "El pago ha sido denegado por la entidad emisora.");
		
		return (resultado);
	}
}
