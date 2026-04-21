package examenes.examen20251212;

import java.util.Random;

public class Ej02_FrecuenciaNumeros {

	public static void main(String[] args) {
		// Inicializamos y mostramos array
		int[] array1 = inicializarArrayAleatorio(20, 1, 10);
		mostrarArray(array1);
		
		int[] arrayFre = new int[10];
		
	}
	
	// Inicializa un array con números aleatorios entre un mínimo y un máximo
    public static int[] inicializarArrayAleatorio(int tamaño, int minimo, int maximo) {
    	Random random = new Random();
        int[] array = new int[tamaño];
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(maximo - minimo + 1) + minimo;
        }
        return array;
    }

    // Muestra el contenido de un array
    public static void mostrarArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
    
    // Método para contar las veces que sale un número
    public static int contador(int[] a) {
    		int contador = 0;
		
		for (int i = 0; i < a.length; i++) {
			int valor = i + 1;
			if (valor > 10) break;
			if (valor == a[i]) {
				contador++;
			}
		}
		
		return contador;
    }
    
    // Metodo para obtener el array con la frecuencia
    public static int[] frecuencia (int[] a) {
    		int[] array = new int[10];
    		
    		
    		return array;
    }

}
