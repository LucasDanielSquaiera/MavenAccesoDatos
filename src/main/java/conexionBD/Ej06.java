package conexionBD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class Ej06 {
	static final String URL = "jdbc:postgresql://localhost:5432/cine";
	
	public static void main(String[] args) {
		String sql = "SELECT COUNT(*) FROM sesion"; 
		try(Connection conn = DriverManager.getConnection(URL, "app_cine", "admin");
			Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)){
			System.out.println("<<Conexión abierta>>");
			rs.next();
			int sesionesCartelera = rs.getInt(1);
			System.out.println("Cantidad de sesiones en cartelera: "+sesionesCartelera);
			
		} catch (SQLException e) {
			System.out.println("["+e.getSQLState()+"] "+e.getMessage());
		}
		
	}
}
