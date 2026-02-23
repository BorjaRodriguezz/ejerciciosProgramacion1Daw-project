package practicasExamen.EVA2.examen2023_02;

public class EjercicioC_Cadenas {

    public static void main(String[] args) {
        // Frase de prueba establecida directamente
        String frase = "    ¡¡Hola!! 2023 es el año de Java... ¿verdad?  ";

        // 1. Eliminamos los espacios del principio (y del final) con trim()
        String fraseLimpia = frase.trim();

        // 2. Dividimos la frase en palabras (usamos \\s+ por si hay varios espacios entre ellas)
        String[] palabras = fraseLimpia.split("\\s+");

        System.out.println("--- ANÁLISIS DE PALABRAS ---");

        for (String palabra : palabras) {
            int mayus = 0, minus = 0, digitos = 0, raros = 0;

            for (int i = 0; i < palabra.length(); i++) {
                char c = palabra.charAt(i);
                if (Character.isUpperCase(c)) mayus++;
                else if (Character.isLowerCase(c)) minus++;
                else if (Character.isDigit(c)) digitos++;
                else raros++; // Ni letra ni número
            }

            System.out.println("\nPalabra: '" + palabra + "'");
            System.out.println(" - Letras totales: " + palabra.length() + " (" + mayus + " Mayús, " + minus + " Minús)");
            System.out.println(" - Dígitos: " + digitos);

            // Condición especial: mostrar si tiene al menos 3 caracteres no alfanuméricos [cite: 106]
            if (raros >= 3) {
                System.out.println("¡TIENE AL MENOS 3 CARACTERES NO ALFANUMÉRICOS!");
            }
        }
    }
}
