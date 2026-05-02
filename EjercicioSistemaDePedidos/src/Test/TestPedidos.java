package Test;

import Modules.Negocio;
import Modules.Producto;

public class TestPedidos {
	public static void main(String[] args) {
		Negocio n = new Negocio("Mi Local");

		Producto p1 = new Producto(1, "Hamburguesa", 5000);
		Producto p2 = new Producto(2, "Pizza", 8000);
		Producto p3 = new Producto(3, "Gaseosa", 2500);

		n.agregarPedido("Agustin", p1, 2);
		n.agregarPedido("Lucas", p2, 1);
		n.agregarPedido("Agustin", p3, 3);
		n.agregarPedido("Maria", p2, 2);

		System.out.println(n);

		System.out.println("Buscar pedido 2:");
		System.out.println(n.traerPedido(2));

		System.out.println();

		System.out.println("Pedidos de Agustin:");
		System.out.println(n.pedidosDeCliente("Agustin"));

		System.out.println("Total facturado: $" + n.totalFacturado());
	}
}
