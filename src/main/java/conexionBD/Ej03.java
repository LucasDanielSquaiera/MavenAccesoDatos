package conexionBD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Ej03 {
	
	public static void Intenta(String caso,String url, String user,String clave) {
		try(Connection conn = DriverManager.getConnection(url,user,clave)){
			System.out.println(caso+" << Conectado >>");
		} catch (SQLException e) {
			System.out.println(caso +" ["+e.getSQLState()+"]"+"- "+ e.getMessage());
		}
	}
	
	public static void main(String[] args) {
		String urlBien ="jdbc:postgresql://localhost:5432/cine";
		
		Intenta("Todo Correcto", urlBien,"app_cine","admin");
		Intenta("Puerto Erróneo","jdbc:postgresql://localhost:5433/cine", "app_cine","admin");
		Intenta("BD Inexsistente","jdbc:postgresql://localhost:5432/cines", "app_cine", "admin");
		Intenta("Clave Errónea", urlBien,"app_cine","root");
		Intenta("Usuario Inexistente",urlBien,"lucas","admin");
	}
}
