package practicasExamen.EVA2.examen2025_01.ejA_ContadorPalabras;

import java.util.*;

public class ContadorPalabras {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce una línea de texto:");
        String texto = scanner.nextLine();

        // 1. Convertimos a minúsculas para ignorar diferencias y separamos por espacios
        String[] palabras = texto.toLowerCase().split("\\s+");

        // 2. Creamos el HashMap para guardar Palabra -> Cantidad
        HashMap<String, Integer> conteo = new HashMap<>();

        for (String palabra : palabras) {
            // Si la palabra ya está, sumamos 1. Si no, la metemos con valor 1.
            conteo.put(palabra, conteo.getOrDefault(palabra, 0) + 1);
        }

        // 3. Para ordenar por valor (cantidad), pasamos los elementos a una Lista
        List<Map.Entry<String, Integer>> listaOrdenada = new ArrayList<>(conteo.entrySet());

        // Usamos un comparador para ordenar de mayor a menor según el valor (Integer)
        listaOrdenada.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        // 4. Mostramos el resultado ordenado
        System.out.println("\n--- Frecuencia de palabras ---");
        for (Map.Entry<String, Integer> entrada : listaOrdenada) {
            System.out.println(entrada.getKey() + ": " + entrada.getValue() + " veces");
        }
        scanner.close();
    }
}
