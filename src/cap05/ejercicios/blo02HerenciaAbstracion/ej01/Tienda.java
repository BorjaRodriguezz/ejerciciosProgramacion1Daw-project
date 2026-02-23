package cap05.ejercicios.blo02HerenciaAbstracion.ej01;

import java.util.Scanner;

public class Tienda {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        // Creamos un array (lista) que puede guardar 4 objetos de tipo Articulo
        Articulo[] inventario = new Articulo[4];

        System.out.println("--- REGISTRO DE ARTÍCULOS ---");

        for (int i = 0; i < 4; i++) {
            System.out.println("\nArtículo " + (i + 1) + ":");
            System.out.print("¿Es perecedero? (s/n): ");
            String respuesta = scanner.nextLine();

            System.out.print("Código: ");
            String codigo = scanner.nextLine();

            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Precio: ");
            double precio = scanner.nextDouble();
            scanner.nextLine(); // ¡IMPORTANTE! Limpiar el buffer después del double

            // Dependiendo de la respuesta, creamos un hijo u otro, pero lo guardamos en el array Padre
            if (respuesta.equalsIgnoreCase("s")) {
                System.out.print("Fecha de caducidad (ej. 12/05/2026): ");
                String fecha = scanner.nextLine();
                inventario[i] = new Perecedero(codigo, nombre, precio, fecha);
            } else {
                inventario[i] = new NoPerecedero(codigo, nombre, precio);
            }
        }

        System.out.println("\n--- INVENTARIO DE LA TIENDA ---");
        // Bucle for-each: "Por cada 'artículo' en el 'inventario', haz lo siguiente"
        for (Articulo articulo : inventario) {
            System.out.println(articulo.toString());
        }

        scanner.close();
    }
}
