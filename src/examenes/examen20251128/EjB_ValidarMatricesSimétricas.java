package examenes.examen20251128;

public class EjB_ValidarMatricesSimétricas {

	public static void main(String[] args) {
		
		// Declaramos e iniciamos matrices.
		int[][] m1 = new int[][] {{1, 2, 3},{4, 5, 6},{7, 8, 9}};
		int[][] m2 = new int[][] {{1, 4, 7},{2, 5, 8},{3, 6, 9}};
		
		// Mostramos matrices.
		imprimirMatriz(m1);
		System.out.println();
		imprimirMatriz(m2);
		
		
		
		if (sonSimetricas(m1, m2)) {
			System.out.println("Son simétricas.");
		} else System.out.println("No son simétricas.");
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
	
	// Método para saber si son simétricas.
	public static boolean sonSimetricas(int[][] m1, int[][] m2) {
		for (int i = 0; i < m1.length; i++) {
			for (int j = 0; j < m2.length; j++) {
				if (m1[i][j] == m2 [j][i]) {
					return true;
				}
			}
		}
		return false;
	}

}
