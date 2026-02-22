package cursosOnline.cursoMouredvJava.introduccion.teoria;

public class Strings {

	public static void main(String[] args) {
		
		// Cadenas de texto
		
		String name = "Borja";
		String surname = "Rodriguez";
		
		// Operaciones básicas
		
		// Concatenación
		System.out.println(name + " " + surname);
		
		// Longitud de la variable
		System.out.println(name.length());
		
		// Obtener caracter
		System.out.println(name.charAt(2));
		System.out.println(name.charAt(name.length() - 1));
		
		// Subcadena
		System.out.println(name.substring(2));
		
		// Mayúsculas y minúsculas
		System.out.println(name.toUpperCase());
		System.out.println(name.toLowerCase());
		
		// Contains
		System.out.println("Hola, Java".contains("Borja")); // false
		System.out.println("Hola, Java".toLowerCase().contains("java")); // Se puede escribir de esta manera tmb

		// Equals
		System.out.println(name.equals("Borja")); // true
		System.out.println(name.equals("borja")); // false
		System.out.println(surname.equalsIgnoreCase("rodriguez")); // No funciona con tildes!!! (true)

		var a = "Borja";
		var b = "Borja";
		var c = new String("Borja");
		System.out.println(a == b); // true compara variables
		System.out.println(a == c); // false
		System.out.println(a.equals(c)); // true compara contenido

		// Trim
		System.out.println(" Hola, me llamo Borja ".trim()); // Para quitar espacios del principio y el final.

		// Replace
		System.out.println(" Hola, me llamo Borja ".replace(" ", "-")); // Remplaza texto.

		// Format
		var age = 22;
		System.out.println(String.format("Hola, %s. Tengo %d años.", name, age)); // %s = String, %d = int, %f = float.
	}

}
