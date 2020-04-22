package main.java.tema2;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Savepoint;



public class Transacciones {

	static ConnectorBBDD conector = null;
	static Connection conn = null;

	public void ejemploSavePoint() throws SQLException {
		Savepoint savepoint1 = null;
		
		try{
			// Paso 1. Previamente habremos realizado la conexión
			//Paso 2. Creamos un nuevo objeto Statement y estableemos la transacción manual
		conn.setAutoCommit(false);
		Statement stmt = conn.createStatement();
		//Paso 3. Creamos un nuevo Savepoint
		savepoint1 = conn.setSavepoint("punto de backup");

		String consulta = "INSERT INTO Estudiante VALUES (1, ‘20’, 'Julio', 'Luz', '19')";
		// Paso 4. Ejecución
		stmt.executeUpdate(consulta);

		//Paso 5. Prueba de insert mal hecho
		consulta = "INSERTED IN Estudiante VALUES (107, 22, 'Juan', 'ejemplo')";
		stmt.executeUpdate(consulta);
		// Paso 6. Haremos commit siempre que no se produzca error.
		 conn.commit();

		}catch(SQLException se){
		   // Controlamos error y si se produce vuelve al punto de guardado
		   conn.rollback(savepoint1);
		}

	}
	
	public void ejemplotransaccion() throws SQLException {
		//Paso 1. Establecemos conexion
		conn.setAutoCommit(false);
		Statement stmt = conn.createStatement();

		String sql = "INSERT INTO Estudiante VALUES (1, '20', 'Julio', 'Luz', '19')";
		stmt.executeUpdate(sql);  

		//Paso 2. Ejemplo de sentencia erronea que bloqueara la transaccion
		sql = "INSERTED IN Estudiante VALUES (107, 22, 'Juan', 'ejemplo')";
		stmt.executeUpdate(sql);

		//Paso 3. Realizamos commit si no se produce ningun error
		conn.commit();

	}

}
