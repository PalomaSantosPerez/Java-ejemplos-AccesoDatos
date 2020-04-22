package main.java.tema2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;



import main.java.objetos.Estudiante;

public class Insercion {

	static ConnectorBBDD conector = null;

	public void ejercicio1() throws Exception {
		Connection conn = null;
		PreparedStatement stmt = null;
		try {
			// Paso 1: Realizamos la conexión
			conn = conector.conector();
			System.out.println("Nos hemos conectado a la BBDD");
			
			String sql = "INSERT INTO Registration VALUES (100, 'Zara', 'Ali', 18)";
			stmt.executeUpdate(sql);
			
			sql = "INSERT INTO Estudiantes VALUES (?, ?, ?, ?, ?)";
			//Imaginemos que viene con datos
			Estudiante estudiante = new Estudiante();
			
			//Prepararemos la query para que coja los datos de manera dinámica.
			stmt = conn.prepareStatement(sql);
			stmt.setInt(1, estudiante.getId());
			stmt.setString(2, estudiante.getDni());
			stmt.setString(3, estudiante.getNombre());
			stmt.setString(4, estudiante.getApellido());
			stmt.setInt(5, estudiante.getEdad());
			stmt.executeUpdate(sql);


		}catch(SQLException se){
			//Gestionamos los posibles errores que puedan surgir durante la ejecucion de la inserción
			se.printStackTrace();
		}catch(Exception e){
			//Gestionamos los posibles errores
			e.printStackTrace();
		}finally{
			//Cerramos la connexión!
			try{
				if(stmt!=null)
					conn.close();
			}catch(SQLException se){
			}
			try{
				if(conn!=null)
					conn.close();
			}catch(SQLException se){
				se.printStackTrace();
			}
		}
	}

}
