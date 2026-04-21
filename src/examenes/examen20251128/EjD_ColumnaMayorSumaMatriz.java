package examenes.examen20251128;

import java.util.Random;

public class EjD_ColumnaMayorSumaMatriz {

	public static void main(String[] args) {
		Random random = new Random();
		
		// Declaramos matriz.
		int[][] matriz = new int[6][6];
		
		// Inicializamos matriz.
		for (int i = 0; i < 6; i++) {
			for (int j = 0; j < 6; j++) {
				matriz[i][j] = random.nextInt(50) + 1;
			}
		}
		
		// Imprimimos matriz
		imprimirMatriz(matriz);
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

}
