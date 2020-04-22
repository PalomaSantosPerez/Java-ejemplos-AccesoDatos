package main.java.tema2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

import main.java.objetos.Estudiante;

public class Borrado {

	static ConnectorBBDD conector = null;
	Connection conn = null;
	Statement stmt = null;

	public void ejercicio1() throws Exception {
		// Paso 1: Realizamos la conexión
		conn = conector.conector();
		System.out.println("Nos hemos conectado a la BBDD");
		//Paso 2. Crear objeto y llamar a la conexión
		stmt = conn.createStatement();
		//Paso 3. Crear estructura de la sentencia
		String sql = "DELETE FROM estudiante  WHERE dni = '00000000T'";
		//Paso 4. Ejecución 
		stmt.executeUpdate(sql);
		//Paso 5. Cerrar objetos abiertos
		stmt.close();
		stmt.close();

	}
	
	public void borradoDinamico() throws Exception {
		// Paso 1. Previamente habremos realizado la conexión
		conn = conector.conector();
		System.out.println("Nos hemos conectado a la BBDD");
		//Paso 2. Crear estructura de la sentencia, ponemos interrogantes a los datos
		//que serán dinamicos
		String consulta = "DELETE FROM estudiante  WHERE dni =?";
		//Paso 3. Pasamos la consulta al objeto PreparedStatement
		PreparedStatement sentencia= conn.prepareStatement(consulta);
		// Paso 4. Asignamos los valores del objeto que queramos guardar 
		//Imaginiemos que el objeto estudiante esta ya declarado y con datos.
		Estudiante estudiante = new Estudiante();
		sentencia.setString(1, estudiante.getDni());
		//Paso 5. Ejecución 
		sentencia.execute();
		// Paso 6. cerramos la conexión y el objeto en uso
		sentencia.close();
		conn.close();

	}
}
