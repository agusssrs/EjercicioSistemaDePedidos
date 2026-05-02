package Modules;

import java.util.Arrays;

public class Negocio {
	private String nombre;
	private Pedido[] pedidos;
	private int cantidadActual;
	
	public Negocio(String nombre) {
		this.nombre = nombre;
		pedidos = new Pedido[15];
		cantidadActual = 0;
	}
	
	public boolean agregarPedido(String cliente, Producto producto, int cantidad) {
		boolean agregado = false;
		int idNuevo = 0;
		
		if(cantidadActual < pedidos.length) {
			if(cantidadActual > 0) {
				idNuevo = pedidos[cantidadActual - 1].getIdPedido()+1;
			}
			
			pedidos [cantidadActual] = new Pedido(idNuevo, cliente, producto, cantidad);
			
			cantidadActual++;
			agregado = true;
		}
		
		return agregado;
	}
	
	public Pedido traerPedido(int idPedido) {
		Pedido aux = null;
		int i = 0;
		
		while (i < cantidadActual && aux == null) {
			if(pedidos[i].getIdPedido() == idPedido) {
				aux = pedidos[i];
			}
			
			i++;
		}
		
		return aux;
	}
	
	public double totalFacturado() {
		double total = 0;
		
		for (int i = 0; i < cantidadActual; i++) {
			total += pedidos[i].calcularTotal();
		}
		
		return total;
	}
	
	public String pedidosDeCliente(String cliente) {
		String salida = "";
		
		for (int i = 0; i < cantidadActual; i++) {
			if(pedidos[i].getCliente().equalsIgnoreCase(cliente)) {
				salida += pedidos[i].toString() + "\n";
			}
		}
		
		return salida;
	}

	@Override
	public String toString() {
		return "Negocio [nombre=" + nombre + ", pedidos=" + Arrays.toString(pedidos) + " cantidadActual="
				+ cantidadActual + "]";
	}	
}
