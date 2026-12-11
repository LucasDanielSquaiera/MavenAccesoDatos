package ejerciciosNoGuiados;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import conexionBD.Bd;

public class Ej03 {
	
	
	public static void main(String[] args) {
		
		String url = "jdbc:postgresql://localhost:5432/rodadura";
		String sql = "SELECT * FROM producto WHERE referencia = 'BIC-MTB-04'";
		
		
		try(Connection conn = Bd.conexion();
		PreparedStatement ps = 
		conn.prepareStatement("INSERT INTO producto (referencia,nombre,tipo,precio,stock,stock_minimo,descripcion) "
			+ "VALUES(?,?,?,?,?,?,?)", Statement.RETURN_GENERATED_KEYS)){
			
			ps.setString(1, "BIC-MTB-04");
			ps.setString(2, "Bicicleta montaña Radial 29");
			ps.setString(3, "Talla L");
			ps.setDouble(4, 450.0);
			ps.setInt(5, 5);
			ps.setInt(6, 2);
			ps.setString(7, "sí");
			
			int filas = ps.executeUpdate();
			System.out.println("Productos añadidos: " + filas);
			
			Statement consulta = conn.createStatement();
			ResultSet rs = consulta.executeQuery(sql);
			
			
			while(rs.next()) {
				String referencia = rs.getString("referencia");
				String nombre = rs.getString("nombre");
				String tipo = rs.getString("tipo");
				Double precio = rs.getDouble("precio");
				int	stock = rs.getInt("stock");
				int stockM = rs.getInt("stock_minimo");
				String descripcion = rs.getString("descripcion");
				
				System.out.println("Detalle de inserción: \n"
						+ referencia+"\n"+nombre+"\n"+tipo+"\n"+precio+"\n"
						+stock+"\n"+stockM+"\n"+descripcion);
				
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		/* Escribe un método que inserte un producto nuevo con una sentencia parametrizada y devuelva la 
referencia autogenerada que le ha puesto la base. Pruébalo insertando tres productos y mostrando 
sus referencias. */
		
	}
}
