package conexionBD;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Ej02 {
	public static void main(String[] args) {
		String url = "jdbc:postgresql://localhost:5432/cine";
		
		System.out.println("Controladores Registrados: ");
		DriverManager.drivers().forEach(d -> System.out.println(d.getClass().getName()));
		
		try(Connection conn = DriverManager.getConnection(url,"app_cine","admin")){
			DatabaseMetaData md = conn.getMetaData();
			System.out.println("Controlador de la conexión actual: ");
			System.out.println(md.getDriverName());
			
			
		} catch (SQLException e) {
			System.out.println("["+e.getSQLState()+"] "+ e.getMessage());
		}
	}
}
