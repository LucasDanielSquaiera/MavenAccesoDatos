package ejerciciosNoGuiados;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import conexionBD.Bd;

public class Ej04 {
	public static void main(String[] args)  {
		
		try(Connection cn = Bd.conexion()){
			System.out.println((eliminarProducto(cn,"PROD-004") ? "Borrado": "No existe la referencia introducida."));
	
		} catch (SQLException e) {
			System.out.println("[ERROR] Fallo de conexión.");
		}
		
		
	}
	
	public static boolean eliminarProducto(Connection bd,String referencia) throws SQLException  {
		String sql = "DELETE FROM producto WHERE referencia = ?";
		
		try(PreparedStatement ps = bd.prepareStatement(sql)){
			
			ps.setString(1, referencia);
			return (ps.executeUpdate() == 1) ? true : false;
		} 
		
	}
}


/* Escribe un método que dé de baja un producto por su referencia y devuelva un booleano según si 
lo ha encontrado o no. Pruébalo con una referencia que exista y con una que no, y explica en un 
comentario por qué el segundo caso no lanza ninguna excepción. */