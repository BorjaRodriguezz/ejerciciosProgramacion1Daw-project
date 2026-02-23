package practicasExamen.EVA2.examen2023_02;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class EjercicioD_Ficheros {

    public static void main(String[] args) {
        Properties config = new Properties();
        // Usamos una lista de tipo Object porque vamos a guardar tipos mezclados (String, Float, Integer)
        List<Object> listaValores = new ArrayList<>();

        try {
            config.load(new FileInputStream("tipos.properties"));
            System.out.println("--- LEYENDO FICHERO ---");

            // Leemos todas las claves del fichero
            for (String clave : config.stringPropertyNames()) {
                String textoValor = config.getProperty(clave);
                System.out.println("Propiedad leída: " + clave + " = " + textoValor);

                // Lo guardamos en la lista tal cual lo leemos
                listaValores.add(textoValor);
            }

            // Pasamos la lista a un Array normal
            // La función .toArray() crea y devuelve un array de objetos con el contenido de la lista
            Object[] arrayValores = listaValores.toArray();

            System.out.println("\n--- COMPROBACIÓN DEL ARRAY ---");
            for (int i = 0; i < arrayValores.length; i++) {
                System.out.println("Posición " + i + " del array: " + arrayValores[i]);
            }

        } catch (Exception e) {
            System.out.println("Error: No se ha encontrado el archivo tipos.properties");
        }
    }
}
