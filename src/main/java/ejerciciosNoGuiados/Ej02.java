package ejerciciosNoGuiados;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;


public class Ej02 {
	public static void main(String[] args) throws IOException, SQLException {
		Properties config = new Properties();
		
		try(BufferedReader r = Files.newBufferedReader(Path.of("rodadura.properties"))){
			config.load(r);
		}
		
		String url = config.getProperty("bd.url");
		String user = config.getProperty("bd.usuario");
		String clave = config.getProperty("bd.clave");
		
		String sql = "SELECT COUNT(*) FROM producto";
		
	/*	try(Connection conn = DriverManager.getConnection(url, "aitor", "aitor");
			Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)){
			System.out.println("Conectado");
			
			rs.next();
			int productosCantidad = rs.getInt(1);
			System.out.println("Cantidad de productos: " + productosCantidad);
		} 
		*/
		

		try(Connection conn = DriverManager.getConnection(url, user, clave);
			Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)){
			System.out.println("Conectado");
			
			rs.next();
			int productosCantidad = rs.getInt(1);
			System.out.println("Cantidad de productos: " + productosCantidad);
		}
	}
}
