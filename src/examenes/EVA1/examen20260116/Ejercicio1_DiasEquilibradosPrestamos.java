package examenes.EVA1.examen20260116;

import java.util.Random;

public class Ejercicio1_DiasEquilibradosPrestamos {

    public static void main(String[] args) {

        // Inicializamos array y mostramos.
        int[] array = inicializarArrayAleatorio(25,1,15);
        System.out.println("Préstamos diarios: ");
        mostrarArray(array);

        // Bucle para obtener media de préstamos.

        int suma = 0;

        for (int i = 0; i < array.length; i++) {
            suma += array[i];
        }

        float media = (float) suma / 25;
        System.out.println("Media de prestamos: " + media);

        // Bucle para mostrar los días que difiere +-1 respecto a la media.

        for (int i = 0; i < array.length; i++) {
            if ((array[i] - media <= 1) && (array[i] - media >= 0)) {
                System.out.println("Día " + i + ": " + array[i] + " préstamos.");
            }
            if ((media - array[i] <= 1) && (media - array[i] >= 0)) {
                System.out.println("Día " + i + ": " + array[i] + " préstamos.");
            }
        }

    }

    // Muestra el contenido de un array
    public static void mostrarArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    // Inicializa un array con números aleatorios entre un mínimo y un máximo
    public static int[] inicializarArrayAleatorio(int tamano, int minimo, int maximo) {
        Random random = new Random();
        int[] array = new int[tamano];
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(maximo - minimo + 1) + minimo;
        }
        return array;
    }
}
