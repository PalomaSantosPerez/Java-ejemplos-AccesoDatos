package main.java.tema5.xquery;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.sql.Connection;

import javax.sql.ConnectionEvent;
import javax.xml.xquery.XQConnection;
import javax.xml.xquery.XQDataSource;
import javax.xml.xquery.XQException;
import javax.xml.xquery.XQPreparedExpression;
import javax.xml.xquery.XQResultSequence;

import net.sf.saxon.xqj.SaxonXQDataSource;

public class XqueryPrueba {

	public static void main(String[] args) {
		try {
			//Definimos el fichero de consulta
			InputStream consultaXQuery = new FileInputStream(new File("libro.xqy"));
			//Definimos la conexión
			XQDataSource ds = new SaxonXQDataSource();
			Connection conexion = new Connection(con);
			XQConnection conn = ds.getConnection
			XQPreparedExpression exp = conn.prepareExpression(consultaXQuery);
			XQResultSequence result = exp.executeQuery();

			while (result.next()) {
				System.out.println(result.getItemAsString(null));
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (XQException e) {
			e.printStackTrace();
		}
	}
}
