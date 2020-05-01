package main.java.tema2;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;



public class DescripcionDatos {

	static ConnectorBBDD conector = null;
	Connection conn = null;

	public void modificarBaseDatos() throws Exception {

		conn = conector.conector();
		System.out.println("Nos hemos conectado a la BBDD");

		Statement stmt = null;
		stmt = conn.createStatement();
		String sql = " ALTER DATABASE tema2 CHARACTER SET utf8 COLLATE utf8_unicode_ci";
		stmt.executeUpdate(sql);
		stmt.close();
		conn.close();

	}

	public void modificarTabla() throws Exception {
		conn = conector.conector();
		System.out.println("Nos hemos conectado a la BBDD");

		// Previamente habremos realizado la conexion
		Statement stmt = null;
		stmt = conn.createStatement();
		// Modificacion de la base de datos, borrar 2 columnas
		String sql = " ALTER TABLE estudiante DROP COLUMN dni, DROP COLUMN edad;";
		stmt.executeUpdate(sql);
		stmt.close();
		conn.close();

	}

	public void crearBaseDeDatos() throws Exception {
		try {
			conn = conector.conector();
			System.out.println("Nos hemos conectado a la BBDD");
			Statement stmt = null;
			stmt = conn.createStatement();
			String sql = " CREATE DATABASE ilerna";
			stmt.executeUpdate(sql);
			stmt.close();
			conn.close();
		} catch (SQLException se) {
			// Controlamos os posibles errores

		}
	}
	
	public void crearTabla() throws Exception {
		conn = conector.conector();
		System.out.println("Nos hemos conectado a la BBDD");
		
		//Previamente habremos realizado la conexi�n
		Statement stmt = null;
		stmt = conn.createStatement();
		String sql = "CREATE TABLE estudiante (" + 
				"  id INT PRIMARY KEY AUTO_INCREMENT;" + 
				"  dni VARCHAR(50) NOT NULL," + 
				"  nombre VARCHAR(50) NOT NULL," + 
				"  apellido VARCHAR(100)," + 
				"  edad INT DEFAULT 18;" + 
				");";
		stmt.executeUpdate(sql);
		stmt.close();
		conn.close();
	}
}
