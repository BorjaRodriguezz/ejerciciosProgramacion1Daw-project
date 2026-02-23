package practicasExamen.EVA2.examen2022_01;

import java.util.Scanner;

public class ProgramaSupermercado {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Creamos al cliente y sus artículos
        Cliente cliente = new Cliente();
        cliente.meterEnCarrito(new Tomate(101, "Tomate Pera", 4, 0.50, "Almería"));
        cliente.meterEnCarrito(new Pila(102, "Pila Alcalina", 2, 2.50, "9V"));
        // (Imaginamos que añadimos el pan y la leche también)

        // 2. Creamos la caja (imprimirá el nombre del súper automáticamente)
        Caja registradora = new Caja();

        // 3. Pasamos los artículos del cliente a la caja
        registradora.pasarArticulos(cliente);

        // 4. Mostramos la compra y permitimos eliminar
        registradora.revisarCompra(scanner);

        // 5. Procedemos al cobro con un try-catch para atrapar nuestra excepción
        try {
            registradora.cobrar(scanner);
        } catch (CashInsuficienteException e) {
            System.out.println("\nERROR EN EL PAGO: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\nERROR: Entrada no válida.");
        } finally {
            scanner.close();
        }
    }
}
