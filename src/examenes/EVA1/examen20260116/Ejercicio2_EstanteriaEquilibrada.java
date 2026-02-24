package examenes.EVA1.examen20260116;

import practicasExamen.utils;

public class Ejercicio2_EstanteriaEquilibrada {
    public static void main(String[] args) {

        //Inicializamos matriz y mostramos

        int[][] matriz = new int[6][6];

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                matriz[i][j] = utils.obtenerNumeroAzar(1, 9);
            }
        }
        System.out.println("Matriz de estantería:");
        imprimirMatriz(matriz);

        // Bucle para sumar filas
        int suma = 0;
        int mayor = 0;
        boolean menor = true;
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                suma += matriz[i][j];
            }
            System.out.println("Suma fila " + i + ": " + suma);
            if (suma >= mayor) {
                mayor = suma;
            } if (suma < mayor) {
                menor = false;
            }
            suma = 0;
        }

        // Resultado
        if (menor) {
            System.out.println("La estantería está equilibrada");
        } else {
            System.out.println("La estantería no está equilibrada");
        }
    }

    // Imprimir matriz
    public static void imprimirMatriz(int[][] m) {
        for (int[] fila : m) {
            for (int n : fila) {
                System.out.printf("%4d ", n);
            }
            System.out.println();
        }
    }
}
