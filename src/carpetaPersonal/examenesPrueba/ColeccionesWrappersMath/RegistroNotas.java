package carpetaPersonal.examenesPrueba.ColeccionesWrappersMath;

import java.util.*;

public class RegistroNotas {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Lectura de datos
        System.out.println("Introduce las notas (Nombre:Nota, Nombre:Nota):");
        String entrada = sc.nextLine();

        // HashMap para almacenar Nombre (String) y Nota (Double)
        HashMap<String, Double> notas = new HashMap<>();

        // 2. Procesamiento de la cadena
        String[] registros  = entrada.split(","); // Separamos por comas
        for (String registro : registros) {
            String[] partes = registro.trim().split(":"); // Separamos por ":" y quitamos espacios.
            if (partes.length == 2) {
                String nombre = partes[0];
                Double nota = Double.parseDouble(partes[1]);
                notas.put(nombre, nota);
            }
        }

        // 3. Redondeo y almacenamiento en una lista para ordenar
        // Usamos una lista de Map.Entry para poder ordenar por valor fácilmente
        List<Map.Entry<String, Integer>> listadoNotasRedondeadas = new ArrayList<>();

        for (Map.Entry<String, Double> nota : notas.entrySet()) {
            // Usamos Math.round y convertimos el resultado a Integer (Wrapper)
            int notasRedondeadas = (int) Math.round(nota.getValue());

            //Creamos una entrada simple para nuestra lista final
            listadoNotasRedondeadas.add(new AbstractMap.SimpleEntry<>(nota.getKey(), notasRedondeadas));
        }

        // 4. Ordenación de mayor a menor
        listadoNotasRedondeadas.sort((a, b) -> a.getValue().compareTo(b.getValue()));
        for (Map.Entry<String, Integer> estudiante : listadoNotasRedondeadas) {
            System.out.println(estudiante.getKey() + ": " + estudiante.getValue());
        }

        sc.close();
    }
}
