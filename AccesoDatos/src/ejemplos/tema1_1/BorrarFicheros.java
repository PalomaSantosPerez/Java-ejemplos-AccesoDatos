package ejemplos.tema1_1;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class BorrarFicheros {

	public static void main (String args[]) throws IOException {
		
		//Paquete file de java.io
		//Al crear el fichero file se le passa por parametro un String donde s ele indica el nombre
		//y extensión del fichero. Tambien se puede indicar ruta y nombre
		
		//Fichero con nombre y extension
		File fichero = new File("ejemplo1.txt");
		fichero.delete();
		System.out.println("Hemos borrado un fichero" + fichero);
				
		//Fichero con ruta, nombre y extensión
		String nombrePath = "c:carpeta/fichero.txt";
		File ficheroCarpeta = new File(nombrePath);
		//Cogemos la ruta y lo borramos. Si no existe dara error
		Path path = Paths.get(nombrePath); 
		try {
			Files.delete(path);
		}catch (IOException e) {
			System.out.println("No existe la carpeta" + ficheroCarpeta);
		}
		
		
		System.out.println("Hemos borrado un fichero con ruta" + ficheroCarpeta);
	}
	
}
