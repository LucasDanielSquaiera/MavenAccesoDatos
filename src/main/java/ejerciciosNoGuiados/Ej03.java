package ejerciciosNoGuiados;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import conexionBD.Bd;

public class Ej03 {
	
	record Producto(String referencia, String nombre, String tipo, Double precio,
			int stock, int StockMinimo, String descripcion) {}
	
	public static void main(String[] args) throws SQLException {
	
		ArrayList<Producto> listaProductos = new ArrayList<>();
		
		//Generación de productos
		for(int i = 1; i<= 3; i++) {
			listaProductos.add(new Producto(
				"P-00"+i,"Producto "+i,"De prueba",
					20.50, 4, 1,"Inserciones de prueba")); 
		}
			
		for(Producto p : listaProductos) {
			insertarProducto(p);
		}
	}
	
	
	public static void insertarProducto(Producto p) throws SQLException {
		
		String sql = "INSERT INTO producto (referencia, nombre, tipo, precio, stock, stock_minimo, descripcion)"
				+ " VALUES (?,?,?,?,?,?,?)";
		
		try (Connection con = Bd.conexion();
			PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
			
			ps.setString(1, p.referencia);
			ps.setString(2, p.nombre);
			ps.setString(3, p.tipo);
			ps.setDouble(4, p.precio);
			ps.setInt(5, p.stock);
			ps.setInt(6, p.StockMinimo);
			ps.setString(7, p.descripcion);
			
			System.out.println("Líneas insertadas: "+ps.executeUpdate());
			
			try(ResultSet rs = ps.getGeneratedKeys()){
				rs.next();
				int id = rs.getInt("id"); // se le puede colocar el índice de consulta pero comienza en 1
				System.out.println("ID generado: "+ id);
			}		
		}
	}
	
	
}
