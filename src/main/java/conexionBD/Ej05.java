package conexionBD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Ej05 {
	
	static final String URL = "jdbc:postgresql://localhost:5432/cine";
	
	static int ConexionesAbiertas(Connection c) throws SQLException {
		String sql = "SELECT count(*) FROM pg_stat_activity " 
                + "WHERE usename = 'app_cine'"; 
		try(Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)){
				rs.next();
				return	rs.getInt(1);	
		} 
	}
	
	public static void main(String[] args) throws SQLException {
		
		Connection testigo = DriverManager.getConnection(URL, "app_cine", "admin");
		System.out.println("Al empezar: "+ ConexionesAbiertas(testigo)+" conexión(es)");
		
		List<Connection> olvidadas = new ArrayList<>();
		
		for(int i = 1; i<=5;i++) {
			//se crean 5 conexiones sin cerrar
			olvidadas.add(DriverManager.getConnection(URL, "app_cine", "admin"));
		}
		
		System.out.println("Tras abrir 5 sin cerrar: "+ConexionesAbiertas(testigo));
		
		//cerramos las conexiones Olvidadas
		for(Connection c : olvidadas) c.close();
		System.out.println("Tras cerrarlas: "+ConexionesAbiertas(testigo));
		
		
	}
}
