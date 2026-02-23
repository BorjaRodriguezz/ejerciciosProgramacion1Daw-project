package practicasExamen.EVA1.examen1EvaFinal;

import java.util.Random;

public class Ejercicio1_Matriz {

    public static void main(String[] args) {
        int[][] matriz = new int[6][6];
        generarMatriz(matriz);
        mostrarMatriz(matriz);

        int sumaTotal = calcularSumaTotal(matriz); // Auxiliar para el porcentaje
        int sumaBorde = calcularSumaBorde(matriz);

        System.out.println("Suma del borde: " + sumaBorde);
        System.out.println("Suma del centro: " + calcularSumaInterior(matriz));
        calcularDiagonales(matriz); // Imprime ambas diagonales

        System.out.println("Total de la matriz = " + sumaTotal);

        // Cuidado con la división entera. Multiplicamos por 100.0 para forzar decimales
        double porcentaje = ((double) sumaBorde / sumaTotal) * 100;
        System.out.printf("Porcentaje del borde respecto al total = (%d / %d) * 100 = %.2f%%\n",
                sumaBorde, sumaTotal, porcentaje);
    }

    public static void generarMatriz(int[][] m) {
        Random rand = new Random();
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                m[i][j] = rand.nextInt(9) + 1; // Entre 1 y 9
            }
        }
    }

    public static void mostrarMatriz(int[][] m) {
        System.out.println("Matriz generada:");
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int calcularSumaBorde(int[][] m) {
        int suma = 0;
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                // Si es primera o última fila, O primera o última columna
                if (i == 0 || i == m.length - 1 || j == 0 || j == m[i].length - 1) {
                    suma += m[i][j];
                }
            }
        }
        return suma;
    }

    public static int calcularSumaInterior(int[][] m) {
        int suma = 0;
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                // Lo contrario del borde: NO estar en los extremos
                if (i > 0 && i < m.length - 1 && j > 0 && j < m[i].length - 1) {
                    suma += m[i][j];
                }
            }
        }
        return suma;
    }

    public static void calcularDiagonales(int[][] m) {
        int principal = 0;
        int secundaria = 0;
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                if (i == j) {
                    principal += m[i][j];
                }
                // La diagonal secundaria en una matriz 6x6 cumple que i+j = 5
                if (i + j == m.length - 1) {
                    secundaria += m[i][j];
                }
            }
        }
        System.out.println("Suma de diagonal principal: " + principal);
        System.out.println("Suma de diagonal secundaria: " + secundaria);
    }

    // Método extra para facilitar el cálculo del porcentaje
    public static int calcularSumaTotal(int[][] m) {
        int suma = 0;
        for (int[] fila : m) {
            for (int valor : fila) {
                suma += valor;
            }
        }
        return suma;
    }
}
