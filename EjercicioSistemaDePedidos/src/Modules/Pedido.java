package Modules;

public class Pedido {
	private int idPedido;
	private String cliente;
	private Producto producto;
	private int cantidad;
	
	public Pedido(int idPedido, String cliente, Producto producto, int cantidad) {
		this.idPedido = idPedido;
		this.cliente = cliente;
		this.producto = producto;
		this.cantidad = cantidad;
	}
	
	public double calcularTotal() {
		return producto.getPrecio() * cantidad;
	}

	public int getIdPedido() {
		return idPedido;
	}

	public void setIdPedido(int idPedido) {
		this.idPedido = idPedido;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	@Override
	public String toString() {
		return "Pedido [idPedido=" + idPedido + ", cliente=" + cliente + ", producto=" + producto + ", cantidad="
				+ cantidad + "]\n";
	}
}
