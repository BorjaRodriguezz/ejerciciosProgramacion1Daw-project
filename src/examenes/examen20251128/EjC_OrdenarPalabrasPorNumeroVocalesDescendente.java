package examenes.examen20251128;

public class EjC_OrdenarPalabrasPorNumeroVocalesDescendente {

	public static void main(String[] args) {
		
		// Declaramos, inicializamos y mostramos el array original.
		String[] names = new String[] {"Rafael", "Mari Carmen", "Juanito", "Pablo", "Pedrito", "Federica"};
		System.out.println("Array original: ");
		imprimeArray(names);
		
		// Aplicamos método de ordenación.
		ordBurbuja(names);
		
		// Resultado.
		imprimeArray(names);
	}
	
	// Método para saber si es vocal
	public static boolean esVocal(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' 
        		|| c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }
	
	// Método para contar vocales
	public static int contarVocales(String s) {
        int contador = 0;
        for (int i = 0; i < s.length(); i++) {
        		char c = s.charAt(i);
            if (esVocal(c)) contador++;
        }
        return contador;
    }
	
	// Método para ordenar el array
	public static void ordBurbuja(String[] a) {
		int n = a.length;
		boolean intercambio;
		
		//bucle para ordenar el array
		for (int i = 0; i < n - 1; i++) {
			intercambio = false;
			for (int j = 0; j < n - 1; j++) {
				if (contarVocales(a[j]) < contarVocales(a[j + 1])) {
					String temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
					intercambio = true;
				}
			}
			if (!intercambio) {
				break;
			}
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
