package validacion;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import modelo.Categoria;

public class ValidadorVinilo {
	public static Map<String, String> validar(int id, String nombre, String artista, BigDecimal precio, int stock, String imagen, Categoria categoria)
	{
		Map<String, String> errores = new HashMap<>();
		
		if (id <= 0)
			errores.put("id", "El id debe ser mayor que cero.");
		
		if (nombre == null || nombre.isBlank())
			errores.put("nombre", "El nombre del vinilo no puede estar vacío.");
		else if (nombre.length() > 150)
			errores.put("nombre", "El nombre no puede contener más de 150 caracteres.");
		
		if (artista == null || artista.isBlank())
			errores.put("artista", "El nombre del artista no puede estar vacío.");
		else if (artista.length() > 150)
			errores.put("artista", "El artista no puede contener más de 150 caracteres.");
		
		if (precio == null || precio.compareTo(BigDecimal.ZERO) <= 0)
			errores.put("precio", "El precio debe ser mayor que cero.");
		
		if (stock < 0)
			errores.put("stock", "El stock no puede ser negativo.");
		
		if (imagen != null && imagen.length() > 255)
			errores.put("imagen", "La imagen no puede contener más de 255 caracteres.");
		
		if (categoria == null)
			errores.put("categoria", "Debes seleccionar una categoría.");
		
		return (errores);
	}
}
