package conexionBD;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class Ej07 {
	public static void main(String[] args) throws IOException, SQLException {
		Properties config = new Properties();
		
		try(BufferedReader r = Files.newBufferedReader(Path.of("rodadura.properties"),StandardCharsets.UTF_8)){
			config.load(r);
		}
		
		String url = config.getProperty("bd.url");
		String usuario = config.getProperty("bd.usuario");
		String clave = config.getProperty("bd.clave");
		
		System.out.println("URL: "+url);
		System.out.println("User: "+usuario);
		//nunca se imprime
		System.out.println("Clave: "+ "*".repeat(clave.length()));
		
		String sql = "SELECT nombre, apellidos, alta FROM cliente";
		
		try(Connection conn = DriverManager.getConnection(url, usuario, clave); Statement ps = conn.createStatement();
			ResultSet rs = ps.executeQuery(sql)){
			System.out.println("Conectado");
			
			while(rs.next()) {
				String nombre = rs.getString("nombre");
				String apellidos = rs.getString("apellidos");
				Date alta = rs.getDate("alta"); 
				System.out.println("Nombre de cliente: "+ nombre +"| "+apellidos);
				System.out.println("Fecha de alta: "+alta);
			}	
		}
		
	}
}
