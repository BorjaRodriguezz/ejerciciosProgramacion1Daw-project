package practicasExamen.EVA2.examen2022_01;

import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Properties;
import java.util.Scanner;

public class Caja {

    // HashMap para guardar los artículos que pasan por la cinta [cite: 31]
    // Integer será el ID del artículo, Articulo será el objeto en sí.
    private HashMap<Integer, Articulo> cinta;

    public Caja() {
        this.cinta = new HashMap<>();
        imprimirNombreSupermercado();
    }

    // f. Leer y mostrar el nombre desde el fichero de properties [cite: 36, 37]
    private void imprimirNombreSupermercado() {
        Properties properties = new Properties();
        try {
            properties.load(new FileInputStream("config.properties"));
            System.out.println("=== Bienvenido a " + properties.getProperty("nombre_supermercado") + " ===");
        } catch (Exception e) {
            System.out.println("=== Bienvenido al Supermercado ===");
        }
    }

    // d. Extraer artículos del cliente y pasarlos al HashMap de la caja
    public void pasarArticulos(Cliente cliente) {
        for (Articulo art : cliente.getListaCompra()) {
            cinta.put(art.getIdentificador(), art);
        }
        cliente.vaciarCarrito(); // El cliente ya no los tiene, están en la cinta
        System.out.println("\nArtículos pasados por la cinta registradora.");
    }

    // d. Calcular total a pagar (unidades * precio) [cite: 33]
    public double calcularTotal() {
        double total = 0;
        for (Articulo art : cinta.values()) {
            total += (art.getPrecio() * art.getUnidades());
        }
        return total;
    }

    // e. Mostrar elementos del HashMap y permitir eliminar uno [cite: 34, 35]
    public void revisarCompra(Scanner scanner) {
        System.out.println("\n--- TICKET ACTUAL ---");
        for (Articulo art : cinta.values()) {
            System.out.println("ID: " + art.getIdentificador() + " | " + art.getDescripcion());
        }

        System.out.print("\n¿Desea eliminar algún artículo antes de pagar? Introduzca su ID (o 0 para continuar): ");
        int idEliminar = scanner.nextInt();

        if (idEliminar != 0 && cinta.containsKey(idEliminar)) {
            cinta.remove(idEliminar);
            System.out.println("Artículo con ID " + idEliminar + " eliminado de la compra.");
        }
    }

    // g. Cobrar y comprobar el dinero lanzando excepción si no llega [cite: 38, 39, 42]
    public void cobrar(Scanner scanner) throws CashInsuficienteException {
        double total = calcularTotal();
        System.out.println("\nEl total a pagar es: " + String.format("%.2f", total) + " €");
        System.out.print("Introduzca la cantidad con la que va a pagar: ");
        double dineroEntregado = scanner.nextDouble(); // [cite: 40]

        if (dineroEntregado < total) {
            // Disparamos la excepción si falta dinero [cite: 42]
            throw new CashInsuficienteException("Faltan " + String.format("%.2f", (total - dineroEntregado)) + " € para completar el pago.");
        } else {
            System.out.println("Pago aceptado. Su cambio es: " + String.format("%.2f", (dineroEntregado - total)) + " €");
            System.out.println("¡Gracias por su compra!");
            cinta.clear(); // Limpiamos la cinta para el siguiente cliente
        }
    }
}
