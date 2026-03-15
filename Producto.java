package EXAMEN2TRIMESTRE;

public class Producto {
	private int id;
	private String nombre;
	private Double precio;
	private int stock;
	
	public Producto(int id, String nombre, Double precio, int stock) {
		this.id = id;
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
	}

	public int getId() {
		return this.id;
	}
	
	public String getNombre() {
		return this.nombre;
	}
	
	public Double getPrecio() {
		return this.precio;
	}
	
	public int getStock() {
		return this.stock;
	}
	
	public void sumarStock(int stock) {
		this.stock = this.stock + stock;
	}
	
	public void restarStock(int stock) {
		this.stock = this.stock - stock;
	}
	
	@Override
	public String toString() {
	    return "[ID: " + this.id + "] " + this.nombre + " - " + this.precio + "€ (Stock: " + this.stock + ")";
	}
}


