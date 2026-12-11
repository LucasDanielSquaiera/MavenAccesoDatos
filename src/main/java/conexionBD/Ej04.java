package conexionBD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Ej04 {
	public static void main(String[] args) throws SQLException{
		String url ="jdbc:postgresql://localhost:5432/cine";
		try {
			Connection conn1 = DriverManager.getConnection(url, "app_cine","admin");
			System.out.println("Conexión 1 sin try coni resources:");
			System.out.println("La conexión está abierta? "+!conn1.isClosed());
			conn1.close();
			System.out.println("La conexión está abierta? "+!conn1.isClosed());
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		Connection c = null;
		try(Connection conn2 = DriverManager.getConnection(url, "app_cine","admin")){
			System.out.println("Conexión 2 dentro de try con resources: ");
			System.out.println("La conexión está abierta? "+!conn2.isClosed());
			c = conn2;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("La conexión está abierta? "+!c.isClosed());
	}
}
