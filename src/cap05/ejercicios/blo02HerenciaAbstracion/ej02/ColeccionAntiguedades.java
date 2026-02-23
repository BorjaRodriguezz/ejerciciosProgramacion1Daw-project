package cap05.ejercicios.blo02HerenciaAbstracion.ej02;

import java.util.Scanner;

public class ColeccionAntiguedades {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Antiguedad miAntiguedad = null; // Variable para guardar el objeto que creemos

        System.out.println("--- REGISTRO DE ANTIGÜEDADES ---");
        System.out.println("Tipos: 1.Joya | 2.Libro | 3.Mueble | 4.Cuadro");
        System.out.print("Elige el tipo (1-4): ");
        int tipo = scanner.nextInt();
        scanner.nextLine(); // Limpiar el buffer

        // Pedimos primero los datos comunes que todas tienen
        System.out.print("Año de fabricación: ");
        int anio = scanner.nextInt();
        scanner.nextLine(); // Limpiar el buffer

        System.out.print("Origen: ");
        String origen = scanner.nextLine();

        System.out.print("Precio de venta: ");
        double precio = scanner.nextDouble();
        scanner.nextLine(); // Limpiar el buffer

        // Usamos un switch para pedir los datos específicos según el tipo elegido
        switch (tipo) {
            case 1:
                System.out.print("Material de fabricación: ");
                String material = scanner.nextLine();
                miAntiguedad = new Joya(anio, origen, precio, material);
                break;
            case 2:
                System.out.print("Título del libro: ");
                String titulo = scanner.nextLine();
                System.out.print("Autor: ");
                String autor = scanner.nextLine();
                miAntiguedad = new Libro(anio, origen, precio, autor, titulo);
                break;
            // Aquí irían los case 3 y 4 para Mueble y Cuadro
            default:
                System.out.println("Opción no válida.");
        }

        // Si se creó correctamente, la imprimimos
        if (miAntiguedad != null) {
            System.out.println("\n--- ANTIGÜEDAD REGISTRADA ---");
            System.out.println(miAntiguedad.toString());
        }

        scanner.close();
    }
}
