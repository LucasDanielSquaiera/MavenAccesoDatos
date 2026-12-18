package ejerciciosNoGuiados;

public class Producto {
	private String referencia;
	private String nombre;
	private String tipo;
	private double precio;
	private int stock;
	private int stockMinimo;
	private String descripcion;
	
	public Producto(String referencia, String nombre, String tipo, double precio, int stock, int stockMinimo,
			String descripcion) {
		this.referencia = referencia;
		this.nombre = nombre;
		this.tipo = tipo;
		this.precio = precio;
		this.stock = stock;
		this.stockMinimo = stockMinimo;
		this.descripcion = descripcion;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public void setStockMinimo(int stockMinimo) {
		this.stockMinimo = stockMinimo;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
	
}
