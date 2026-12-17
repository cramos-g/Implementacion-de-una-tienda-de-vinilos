package seguridad;

import java.io.*;
import org.mindrot.jbcrypt.BCrypt;

public class AlmacenPasswords {
	// el fichero tiene que estar fuera de webapp, en la carpeta del usuario
	private static final File FICHERO = new File(System.getProperty("user.home"), "passwords.txt");
	
	 // REGISTRO: añadir una línea "email;hash" al final del fichero
	public static void guardar(String email, String password) throws IOException {
		// cifra la contraseña con BCrypt (con sal aleatoria) para no guardarla en texto plano
		String hash = BCrypt.hashpw(password, BCrypt.gensalt());
		FileWriter fw = new FileWriter(FICHERO, true);	// true = añadir, no borrar
		BufferedWriter bw = new BufferedWriter(fw);
		bw.write(email + ";" + hash);
		bw.newLine();
		bw.close();
	}
	
	// LOGIN: buscar el email y comprueba la contraseña 
	public static boolean comprobar(String email, String password) throws IOException {
		if (!FICHERO.exists()) {
			return false;
		}
		FileReader fr = new FileReader(FICHERO);
		BufferedReader br = new BufferedReader(fr);
		String linea;
		while ((linea = br.readLine()) != null) {
			String[] partes = linea.split(";");
			if (partes[0].equals(email)) {
				br.close();
				return BCrypt.checkpw(password, partes[1]);
			}
		}
		br.close();
		return false; 
	}
	

}
