package examenes.examen20251128;

import java.util.Random;

public class EjA_FrecuenciaValoresMatriz {

	public static void main(String[] args) {
		Random random = new Random();
		
		// Declaramos matriz.
		int[][] matriz = new int[4][4];
		
		// Inicializamos matriz.
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				matriz[i][j] = random.nextInt(5 - 1 + 1) + 1;
			}
		}
		
		// Aplicamos método para imprimir matriz.
		imprimirMatriz(matriz);
		
		// Aplicamos método y mostramos resultado
		frecuencia(matriz);
		
		
	}
	
	// Método para imprimir una matriz.
	public static void imprimirMatriz(int[][] m) {
        for (int[] fila : m) {
            for (int n : fila) {
                System.out.print(n + " ");
            }
            System.out.println();
        }
    }
	
	// Método para contar los números de la matriz
	public static int contar(int[][] m, int valor) {
        int contador = 0;
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                if (m[i][j] == valor) {
                    contador++;
                }
            }
        }
        return contador;
    }
	
	// Método que devuelve la frecuencia del conteo
	public static void frecuencia(int[][] m) {
        	for (int j = 1; j <= 5; j++) {
        			System.out.println("Número " + j + ": " + contar(m, j));
        	}
    }
	
	// Imprime arrays
		public static void imprimeArray(String[] array) {
			for (int i = 0; i < array.length; i++) {
				System.out.print(array[i] + " ");
			}
			System.out.println();
		}
	
}
