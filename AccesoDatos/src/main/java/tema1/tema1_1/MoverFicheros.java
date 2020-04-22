package main.java.tema1.tema1_1;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;



public class MoverFicheros {

	
	
	public static void main (String args[]) throws IOException {
		
		//Paso 1: primero creamos un directorio para trabajar con los ficheros, no es obligatorio pero sera practico para este ejercicio
		File carpeta = new File("c://ejercicio");
		carpeta.mkdir();
		//Paso2: creamos un fichero que utilizaremos para mover
		File archivo = new File("c://ejercicio//ejemplo.txt");
		archivo.createNewFile();
		
		//Paso 3: Ejemplo practico para mover archivos con la api java.nio
		Path origen = Files.move(Paths.get("c://ejercicio//ejemplo.txt"),  Paths.get("c://ejercicio//destinoEjemplo.txt"), StandardCopyOption.REPLACE_EXISTING); 
		
		//Ejemplo practico para mover archivos con la api java.io
		 File origenArchivo = new File("C:\\ficheroOrigen.txt");
		 
		 //Lo que hace basicamente es renombrar el archivo en un nuevo File
		 if(origenArchivo.renameTo(new File("C:\\dest\\destino.txt"))){ 
			 //y luego borrar el archivo de origen.
			 origenArchivo.delete();
		 } else{ 
		    System.out.println("Se ha producido un error."); 
		 } 


	}
}
