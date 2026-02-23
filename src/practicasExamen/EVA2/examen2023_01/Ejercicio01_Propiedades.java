package practicasExamen.EVA2.examen2023_01;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class Ejercicio01_Propiedades {

    public static void main(String[] args) {
        Properties properties = new Properties();
        // 1. Cargamos el mapa que pide el enunciado
        HashMap<String, Object> mapa = new HashMap<>();
        // 2. Cargamos la lista para los números
        List<Integer> listaNumeros = new ArrayList<>();

        try {
            properties.load(new FileInputStream("datos.properties"));

            // 3. Pasamos las propiedades al HashMap
            for (String key : properties.stringPropertyNames()) {
                mapa.put(key, properties.getProperty(key));
            }

            // 4. Extraemos y filtramos solo los valores numéricos
            for (Object valor : mapa.values()) {
                String texto = (String) valor; // Properties se lee como String
                try {
                    // Intentamos convertir el texto a número
                    int numero = Integer.parseInt(texto);
                    listaNumeros.add(numero); // Si funciona, va a la lista
                } catch (NumberFormatException e) {
                    // Si salta esta excepción, significa que era texto (ej: "hola"), lo ignoramos
                }
            }

            System.out.println("Lista de números extraídos: " + listaNumeros);

        } catch (Exception e) {
            System.out.println("Error al leer el archivo properties.");
        }
    }
}
