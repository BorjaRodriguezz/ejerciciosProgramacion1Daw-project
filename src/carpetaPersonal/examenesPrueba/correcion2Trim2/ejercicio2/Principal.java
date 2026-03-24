package carpetaPersonal.examenesPrueba.correcion2Trim2.ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class Principal {

	private static int contLetras = 0, contDigitos = 0, contOtros = 0;
	
	private static List<AnalizadorListener> listeners = new ArrayList<AnalizadorListener>();
	
	public static void addAnalizadorListener (AnalizadorListener l) {
		listeners.add(l);
	}
	
	public static void removeAnalizadorListener (AnalizadorListener l) {
		listeners.remove(l);
	}
	
	private static void fireEncontradoDigito(char digito) {
		AnalizadorEvent e = new AnalizadorEvent(digito);
		for (AnalizadorListener l : listeners) {
			l.detectadoDigito(e);
		}
	}
	
	private static void fireEncontradoLetra(char digito) {
		AnalizadorEvent e = new AnalizadorEvent(digito);
		for (AnalizadorListener l : listeners) {
			l.detectadaLetra(e);
		}
	}
	
	
	
	public static void main(String[] args) {
		String frase = "Hola123! Java17";

		new InteresadoEnCaracteres();
		
		recorreStringRecursivo(frase, 0);
		
		System.out.println("Letras: " + contLetras + " - Dígitos: " + contDigitos + 
				" - Otros: " + contOtros);
	}
	
	
	private static void recorreStringRecursivo (String str, int index) {
		if (index >= str.length()) {
			return;
		}
		
		System.out.println("Carácter: " + str.charAt(index));
		
		if (Character.isLetter(str.charAt(index))) {
			contLetras++;
			fireEncontradoLetra(str.charAt(index));
		}
		else {
			if (Character.isDigit(str.charAt(index))) {
				contDigitos++;
				fireEncontradoDigito(str.charAt(index));
			}
			else {
				// No es letra ni dígito
				contOtros++;
			}
		}
		
		
		recorreStringRecursivo(str, index + 1);
	}

}













