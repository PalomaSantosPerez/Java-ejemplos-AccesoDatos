package ejemplos.tema1_3;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class LecturaDatos {
	
	public static void main (String args[]) {
		
		
		String archivo = "ejemplo.txt";
		String linea = null;

		try {
		    // FileReader lee el texto en el encoding de origen
		    FileReader fileReader = new FileReader(archivo);
		    BufferedReader bufferedReader = new BufferedReader(fileReader);

		    while((linea = bufferedReader.readLine()) != null) {
		        System.out.println(linea);
		    } 
		    // Se debe cerrar el buffer siempre
		    bufferedReader.close();         
		} catch(FileNotFoundException ex) {
		    System.out.println("No se ha podido abrir el fichero '"+ archivo + "'");                
		}catch(IOException ex) {
		    System.out.println("Error con la lectura del fichero '"+ archivo + "'");                  
		}

	}

}
