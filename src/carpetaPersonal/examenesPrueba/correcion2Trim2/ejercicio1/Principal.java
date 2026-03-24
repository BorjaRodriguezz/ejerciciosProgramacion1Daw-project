package carpetaPersonal.examenesPrueba.correcion2Trim2.ejercicio1;

import java.util.*;

public class Principal {

	public static void main(String[] args) {
		
		List<Pedido> listaPedidos = new ArrayList<Pedido>();
		
		listaPedidos.add(new Pedido(1, "Rafa", "Desodorante", 2, 2.5));
		listaPedidos.add(new Pedido(2, "Jesús", "Frutos rojos", 1, 1.8));
		listaPedidos.add(new Pedido(3, "María Jesús", "Smartwatch", 1, 179));
		listaPedidos.add(new Pedido(4, "Jesús", "Avena", 1, 3.2));

		// Cálculo de totales y almacenamiento en hashmap
		HashMap<String, Double> hm = new HashMap<String, Double>();
		for (Pedido pedido : listaPedidos) {
			Double totalActualDelCliente = hm.get(pedido.getCliente());
			if (totalActualDelCliente == null) { // Todavía no hay total para ese cliente
				hm.put(pedido.getCliente(), pedido.getCantidad() * pedido.getPrecioUnitario());
			}
			else { // Ya existe un total para ese cliente en hashmap
				hm.put(pedido.getCliente(), 
						totalActualDelCliente + pedido.getCantidad() * pedido.getPrecioUnitario());
			}
		}
		
		
		// Mostrar el total por cliente
		Iterator<String> keys = hm.keySet().iterator();
		while (keys.hasNext()) {
			String key = keys.next();
			System.out.println("Cliente: " + key + 
					" - Total gastado: " + hm.get(key));
		}
		
		
		// Pedidos de un cliente
		Scanner sc = new Scanner(System.in);
		System.out.println("Dame el nombre de un cliente: ");
		String clienteBuscado = sc.nextLine();
		for (Pedido pedido : listaPedidos) {
			if (clienteBuscado.equals(pedido.getCliente())) {
				System.out.println(pedido.toString());
			}
		}
	}

}










