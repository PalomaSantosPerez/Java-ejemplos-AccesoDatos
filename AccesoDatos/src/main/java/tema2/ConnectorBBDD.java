package main.java.tema2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConnectorBBDD {

	//Declaramos los diferentes objetos que nos permitiran realizar la conexión
	
	private Connection connect = null;
	private Statement statement = null;
	private PreparedStatement preparedStatement = null;
	private ResultSet resultSet = null;
	// JDBC driver name and database URL
	static final String JDBC_DRIVER = "com.mysql.jdbc.Driver";
	static final String DB_URL = "jdbc:mysql://localhost/ilerna";
	static final String USUARIO = "usuario";
	static final String CONTA = "password";
	
	public Connection conector() throws Exception {
		try {
			// Esto se encarga de cargar el driver de MySQL
			Class.forName("com.mysql.jdbc.Driver");
			// Establecemos la conexión
			connect = DriverManager.getConnection(DB_URL + "user=" + USUARIO + " &password=" + CONTA);

		} catch (Exception e) {
			throw e;
		} finally {
			connect.close();
		}
		return connect;
	}

}
