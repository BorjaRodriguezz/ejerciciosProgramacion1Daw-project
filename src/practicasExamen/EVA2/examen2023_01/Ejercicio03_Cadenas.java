package practicasExamen.EVA2.examen2023_01;

public class Ejercicio03_Cadenas {

    public static void main(String[] args) {
        // Usamos una frase fija por ahora para ahorrar tiempo de pruebas
        String frase = "Esta es una Fr4se! de pru3b@ super secreta 123#Aab";

        // Dividimos por espacios (\\s+ significa "uno o más espacios en blanco")
        String[] palabras = frase.split("\\s+");

        System.out.println("Palabras que cumplen la condición:");

        for (String palabra : palabras) {
            int mayusculas = 0, minusculas = 0, digitos = 0, noAlfanumerico = 0;

            // Recorremos letra a letra la palabra
            for (int i = 0; i < palabra.length(); i++) {
                char c = palabra.charAt(i);

                if (Character.isUpperCase(c)) mayusculas++;
                else if (Character.isLowerCase(c)) minusculas++;
                else if (Character.isDigit(c)) digitos++;
                else noAlfanumerico++; // Si no es letra ni número, es un símbolo
            }

            // La condición del examen: al menos 1 mayúscula, exactamente 2 minúsculas,
            // 1 dígito y 1 carácter no alfanumérico.
            if (mayusculas >= 1 && minusculas == 2 && digitos >= 1 && noAlfanumerico >= 1) {
                System.out.println("- " + palabra);
            }
        }
    }
}
