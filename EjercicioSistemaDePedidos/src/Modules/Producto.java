package Modules;

public class Producto {
	private int idProducto;
	private String detalle;
	private double precio;
	
	public Producto (int idProducto, String detalle, double precio) {
		this.idProducto = idProducto;
		this.detalle = detalle;
		this.precio = precio;
	}

	public int getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}

	public String getDetalle() {
		return detalle;
	}

	public void setDetalle(String detalle) {
		this.detalle = detalle;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
	public boolean equals (Producto p) {
		return idProducto == p.getIdProducto();
	}

	@Override
	public String toString() {
		return "Producto [idProducto=" + idProducto + ", detalle=" + detalle + ", precio=" + precio + "]";
	}
}
