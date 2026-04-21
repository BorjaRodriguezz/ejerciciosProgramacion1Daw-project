package examenes.examen20251212;

import practicasExamen.utils;

public class Ej01_MatrizBordeCentro {
	
	public static void main(String[] args) {
		// Generamos e imprimimos la matriz
		int [][] matriz = generaMatriz();
		imprimirMatriz(matriz);
		
		//Declaramos los métodos generados
		int sumaBordes = sumaBordes(matriz);
		System.out.println("La suma de los bordes es: " + sumaBordes);
		
		int sumaInterior = sumaInterior(matriz);
		System.out.println("La suma del interior es: " + sumaInterior);
		
		int sumaTotal = sumaBordes + sumaInterior;
		
		System.out.println("Suma total: " + sumaTotal);
		
		float porcentaje = (sumaBordes / (float)sumaTotal) * 100;
		
		System.out.println("Porcentaje del borde respecto al total: " + porcentaje);
	} 
	
	// Método para rellenar matriz con num aleatorios
    public static int[][] generaMatriz() {
        int[][] m = new int[6][6];

        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
            		m[i][j] = utils.obtenerNumeroAzar(1, 9);
            }
        }
        return m;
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
    
    // Suma de bordes matriz
    public static int sumaBordes (int[][] m) {
    		int suma = 0;
    		
		for (int fila = 0; fila < 6; fila++) {
			suma += m[fila][0];
			suma += m[fila][5];
		}
		
		for (int col = 0; col < 6; col++) {
			suma += m[0][col];
			suma += m[5][col];
		}
		return suma;
    }
    
    // Método para sumar el interior de la matriz
    public static int sumaInterior (int[][] m) {
    		int suma = 0;
    		
    		for (int fila = 1; fila < 5; fila++) {
    			suma += m[fila][1];
    			suma += m[fila][2];
    			suma += m[fila][3];
    			suma += m[fila][4];
    		}
    		
    		for (int col = 1; col < 5; col++) {
    			suma += m[1][col];
    			suma += m[2][col];
    			suma += m[3][col];
    			suma += m[4][col];
    		}
    		
    		return suma;
    }
}
