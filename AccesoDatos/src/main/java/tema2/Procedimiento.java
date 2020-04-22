package main.java.tema2;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.mysql.cj.jdbc.CallableStatement;

import main.java.objetos.Estudiante;

public class Procedimiento {

	static ConnectorBBDD conector = null;

	public void procedimiento() throws Exception {
		Connection conn = null;
		PreparedStatement stmt = null;
		BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
		int id = -1;
		Connection cn = null;
		Estudiante estudiante = new Estudiante();

		try {
			// Paso 1: Realizamos la conexión
			conn = conector.conector();
			System.out.println("Nos hemos conectado a la BBDD");
			
			// Paso 2: Llamada al procedimiento almacenado, tiene que existir en la BBDD
			CallableStatement llamadaProcedure = cn.prepareCall("{call ObtenerDatosEstudiante (?,?,?)}");

			//Paso 3: añadimos el parametro 
			llamadaProcedure.setInt(1, estudiante.getId());
			llamadaProcedure.setString(2, estudiante.getNombre());
			llamadaProcedure.setInt(3, estudiante.getEdad());

			//Paso 4:  Ejecuta el procedimiento almacenado
			llamadaProcedure.execute();
		} catch (SQLException ex) {
			System.out.println("Se ha producido un error en la ejecución de la SQL: " + ex.getMessage());
		} finally {
//			Paso5: Cerramos las conexiones y los objetos
			try {
				cn.close();
			} catch (SQLException ex) {
				System.out.println("Se ha producido un error al cerrar la conexión: " + ex.getMessage());
			}
		}
	}
}