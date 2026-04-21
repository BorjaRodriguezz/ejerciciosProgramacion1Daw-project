package examenes.examen20251128;

import java.util.Random;

public class EjE_MatrizSerpiente {

	public static void main(String[] args) {
		Random random = new Random();
		
		// Declaramos matriz.
		int[][] matriz = new int[5][5];
		
		// Inicializamos matriz.
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {
				matriz[i][j] = random.nextInt(25) + 1;
			}
		}
		
		// Aplicamos método para imprimir matriz.
		imprimirMatriz(matriz);
		System.out.println();
		
		int[][] serpiente = snake(matriz);
		
		imprimirMatriz(serpiente);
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
	
	//Método para ordenar en burbuja
	public static void ordBurbujaIzq(int[][] a) {
		int n = a.length;
		boolean intercambio;
		
		//bucle para ordenar el array
		for (int i = 0; i < n - 1; i++) {
			intercambio = false;
			for (int j = 0; j < n - 1; j++) {
				if (a[i][j] > a[i][j + 1]) {
					int temp = a[i][j];
					a[j] = a[j + 1];
					a[i][j + 1] = temp;
					intercambio = true;
				}
			}
			if (!intercambio) {
				break;
			}
		}
	}
	
	//Método para ordenar en burbuja
		public static void ordBurbujaDer(int[][] a) {
			int n = a.length;
			boolean intercambio;
			
			//bucle para ordenar el array
			for (int i = 0; i < n - 1; i++) {
				intercambio = false;
				for (int j = 0; j < n - 1; j++) {
					if (a[i][j] > a[i][j + 1]) {
						int temp = a[i][j];
						a[j] = a[j + 1];
						a[i][j + 1] = temp;
						intercambio = true;
					}
				}
				if (!intercambio) {
					break;
				}
			}
		}
	
	// Método para ordenar las filas
	public static int[][] snake(int[][] m) {
		for (int i = 0; i < 5; i++) {
			if (i % 2 == 0) {
				ordBurbujaIzq(m);
			} else {
				ordBurbujaDer(m);
			}
		}
		return m;
	}
}
