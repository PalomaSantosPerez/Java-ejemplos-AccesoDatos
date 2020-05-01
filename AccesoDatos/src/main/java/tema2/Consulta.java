package main.java.tema2;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class Consulta {

	static ConnectorBBDD conector = null;

	public void consultaSencilla() {

		// Consulta a base de datos sencilla
		Connection conn = null;
		Statement stmt = null;
		try {
			// Paso 1: Realizamos la conexi�n
			conn = conector.conector();
			System.out.println("Nos hemos conectado a la BBDD");

			// STEP 2: Ejecutamos la query
			String sql = "SELECT * FROM Estudiante";
			ResultSet rs = stmt.executeQuery(sql);

			// STEP 3: Imprimimos el resultado por pantalla
			while (rs.next()) {
				// Obtenemos los datos de cada columna
				int id = rs.getInt("id");
				int age = rs.getInt("age");
				String first = rs.getString("first");
				String last = rs.getString("last");

				// Display values
				System.out.print("ID: " + id);
				System.out.print(", Age: " + age);
				System.out.print(", First: " + first);
				System.out.println(", Last: " + last);
			}
			rs.close();
		} catch (SQLException se) {
			se.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// Bloque para cerrar las conexiones
			try {
				if (stmt != null)
					conn.close();
			} catch (SQLException se) {
			}
			try {
				if (conn != null)
					conn.close();
			} catch (SQLException se) {
				se.printStackTrace();
			}
		}
	}
	
	
	public void consultaDinamica() {
		
	}
}
