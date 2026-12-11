package conexionBD;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Ej01 {
	public static void main(String[] args) {
		
		String url = "jdbc:postgresql://localhost:5432/cine";
		String user = "app_cine";
		String password = "admin";
		
		try(Connection conn = DriverManager.getConnection(url,user,password)){
			if(!conn.isClosed()) {
				DatabaseMetaData md = conn.getMetaData();
				System.out.println("Conectado a "+md.getDatabaseProductName()+" "+md.getDatabaseProductVersion());
				System.out.println("Controlador: "+md.getDriverName()+" "+md.getDriverVersion());
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
