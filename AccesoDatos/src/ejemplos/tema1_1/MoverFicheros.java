package ejemplos.tema1_1;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class MoverFicheros {

	
	
	public static void main (String args[]) throws IOException {
		
		//Ejemplo practico para mover archivos con la api java.nio
		Path origen = Files.move(Paths.get("C:\\ejemplo\\ejemplo.txt"),  Paths.get("C:\\ejemplo\\destinoEjemplo.txt"), StandardCopyOption.REPLACE_EXISTING); 
		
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
