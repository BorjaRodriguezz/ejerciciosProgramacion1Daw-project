package practicasExamen.EVA2.examen2023_01;

import java.util.Scanner;

public class Ejercicio04_Hexadecimal {

    // Función que pide un valor y no te deja salir hasta que sea válido (0-255)
    public static int pedirColorValido(Scanner scanner, String nombreColor) {
        int color = -1;
        while (color < 0 || color > 255) {
            System.out.print("Introduce cantidad de " + nombreColor + " (0-255): ");
            color = scanner.nextInt();
        }
        return color;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Llamamos a la función 3 veces
        int rojo = pedirColorValido(scanner, "Rojo");
        int verde = pedirColorValido(scanner, "Verde");
        int azul = pedirColorValido(scanner, "Azul");

        // Convertimos a hexadecimal. "%02x" significa: Hexadecimal(x), con 2 dígitos(2), rellenando con ceros(0)
        String hexRojo = String.format("%02x", rojo);
        String hexVerde = String.format("%02x", verde);
        String hexAzul = String.format("%02x", azul);

        System.out.println("Color en Hexadecimal: " + hexRojo + hexVerde + hexAzul);
        scanner.close();
    }
}
