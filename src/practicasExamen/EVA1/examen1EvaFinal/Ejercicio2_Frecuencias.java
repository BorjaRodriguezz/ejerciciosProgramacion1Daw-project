package practicasExamen.EVA1.examen1EvaFinal;

import java.util.Arrays;
import java.util.Random;

public class Ejercicio2_Frecuencias {

    public static void main(String[] args) {
        int[] numeros = new int[20];
        Random rand = new Random();

        // 1. Generar y mostrar array original
        System.out.println("Array original (20 números):");
        System.out.print("[");
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = rand.nextInt(10) + 1; // 1 a 10
            System.out.print(numeros[i] + (i < numeros.length - 1 ? ", " : ""));
        }
        System.out.println("]");

        // 2. Crear array de frecuencias (tamaño 10 para números del 1 al 10)
        int[] frecuencias = new int[10];
        for (int num : numeros) {
            // Si el numero es 1, va a la pos 0. Si es 10, va a la pos 9.
            frecuencias[num - 1]++;
        }

        System.out.println("Array de frecuencias:");
        System.out.println(Arrays.toString(frecuencias));

        // 3. Top 3 más frecuentes
        System.out.println("Top 3 números más frecuentes:");

        // Hacemos una copia para "tachar" los que vayamos encontrando
        int[] copiaFrec = Arrays.copyOf(frecuencias, frecuencias.length);

        for (int i = 1; i <= 3; i++) {
            int maxApariciones = -1;
            int numeroMasFrecuente = -1;

            // Buscar el máximo actual en la copia
            for (int j = 0; j < copiaFrec.length; j++) {
                if (copiaFrec[j] > maxApariciones) {
                    maxApariciones = copiaFrec[j];
                    numeroMasFrecuente = j + 1; // +1 porque el índice 0 es el número 1
                }
            }

            if (maxApariciones > 0) {
                System.out.println(i + "º - Número " + numeroMasFrecuente + " con " + maxApariciones + " apariciones");
                // "Borramos" esta frecuencia para que en la siguiente vuelta busque el siguiente
                copiaFrec[numeroMasFrecuente - 1] = -1;
            }
        }
    }
}
