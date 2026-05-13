package cap07.ejercicios.blo03Excepciones.ej01;

import java.util.Scanner;

public class PeticionNumeros {

    // Avisamos con "throws" que esta función es peligrosa y puede lanzar esta
    // excepción
    public static void pideNumeroPar() throws NumeroImparException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduce un número par: ");
        int numero = scanner.nextInt();
        scanner.close(); // Lo cerramos aquí porque ya no necesitamos leer más

        // Lógica de validación: si el resto de dividir entre 2 no es 0, es impar
        if (numero % 2 != 0) {
            // "throw" dispara la alarma de la excepción
            throw new NumeroImparException("Error: El número " + numero + " no es par.");
        }

        System.out.println("¡Perfecto! El número " + numero + " es par.");
    }
}
