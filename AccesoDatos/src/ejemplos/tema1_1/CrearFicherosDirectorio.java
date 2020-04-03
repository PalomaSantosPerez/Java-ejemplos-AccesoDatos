package ejemplos.tema1_1;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CrearFicherosDirectorio {

	public static void main (String args[]) throws IOException {
		
//		//Paquete file de java.io
//		//Al crear el fichero file se le passa por parametro un String donde s ele indica el nombre
//		//y extensión del fichero. Tambien se puede indicar ruta y nombre
//		
//		//Fichero con nombre y extension
//		File fichero = new File("ejemplo1.txt");
//		fichero.createNewFile();
//		
//		//Fichero con ruta, nombre y extensión
		File archivo = new File("fichero.txt");
		archivo.createNewFile();
		System.out.println("Creado el fichero "+ archivo);
//		
//		//Cuando queramos crear un directorio solo necesitaremos llamar a este metodo
		archivo = new File("c:directorio/hola");
		archivo.mkdir();
		System.out.println("Creado el directorio "+ archivo);
		
//		//Como vemos el metodo es distinto y el nombre del fichero no tiene extension
//		
//		
//		//Crear un fichero con paquete java.nio.file.Files
//		
		Path ruta = Paths.get("D:file.txt");
		Path ejemploArchivo = Files.createFile(ruta);
		System.out.println("Hemos creado un fichero "+ ejemploArchivo);
//
//		//Crear un directorio con paquete java.nio.file.Files
//		
		String nombre = "c:carpetaEjemplo";
		Path nombreRuta = Paths.get(nombre); 
		Files.createDirectories(nombreRuta);
		
		System.out.println("Hemos creado una carpeta "+ nombre);

	}
}
