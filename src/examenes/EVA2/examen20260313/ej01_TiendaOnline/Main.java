package examenes.EVA2.examen20260313.ej01_TiendaOnline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    static void main(String[] args) {

        List<Pedido> pedidos = new ArrayList<>();

        // Pedidos
        Pedido pedido1 = new Pedido(1, "Borja", "Guantes", 2, 19.90);
        pedidos.add(pedido1);
        Pedido pedido2 = new Pedido(2, "Araceli", "Cámara", 1, 199.90);
        pedidos.add(pedido2);
        Pedido pedido3 = new Pedido(3, "Borja", "Sobres pokemon", 5, 4.95);
        pedidos.add(pedido3);

        System.out.println("========================================\n" +
                "GESTIÓN DE PEDIDOS\n" +
                "TIENDA ONLINE\n" +
                "========================================");
        System.out.println("Pedidos registrados en el sistema:");
        mostrarLista(pedidos);

        HashMap<String, Double> gastos = new HashMap<>();

        for (Pedido pedido : pedidos) {
            if (gastos.containsKey(pedido.cliente)){
                pedido.setPrecioTotal(pedido.getCantidad() * pedido.getPrecioUnitario());
                gastos.put(pedido.cliente, pedido.getPrecioTotal());
                double suma = pedido.getPrecioTotal();
                suma += pedido.getCantidad() * pedido.getPrecioUnitario();
                pedido.setPrecioTotal(suma);
                gastos.replace(pedido.cliente, pedido.getPrecioTotal());
            } else {
                pedido.setPrecioTotal(pedido.getCantidad() * pedido.getPrecioUnitario());
                gastos.put(pedido.cliente, pedido.getPrecioTotal());
            }
        }

        System.out.println("----------------------------------------\n" +
                "GASTO TOTAL POR CLIENTE\n" +
                "----------------------------------------");
        System.out.println(gastos);

        System.out.println("----------------------------------------\n" +
                "CONSULTA DE PEDIDOS POR CLIENTE\n" +
                "----------------------------------------");
        System.out.println("Introduce nombre del cliente: ");
        String solicitud = sc.nextLine();
        System.out.println("Pedidos realizados por " + solicitud);
        for (Pedido pedido : pedidos) {
            if (solicitud.equals(pedido.cliente)) {
                System.out.println(pedido);
            }
        }

        System.out.println("----------------------------------------\n" +
                "Fin del programa");
    }

    public static void mostrarLista (List<Pedido> pedidos){
        for (Pedido pedido : pedidos) {
            System.out.println(pedido);
        }
    }
}
