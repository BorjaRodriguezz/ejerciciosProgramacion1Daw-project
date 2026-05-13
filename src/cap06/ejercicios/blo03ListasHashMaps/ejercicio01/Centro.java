package cap06.ejercicios.blo03ListasHashMaps.ejercicio01;

import java.util.*;

public class Centro {
    static void main(String[] args) {

        // 1. Definir las estructuras
        List<Alumno> listaAlumnos = new ArrayList<>();
        HashMap<String, Alumno> mapaAlumnos = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        // 2. Cargar alumnos en la lista
        listaAlumnos.add(new Alumno("12345678A", "Ana García", 20));
        listaAlumnos.add(new Alumno("87654321B", "Luis Pérez", 22));
        listaAlumnos.add(new Alumno("11223344C", "Marta Ruiz", 19));

        // 3. Pasar de la lista al HashMap
        // Usamos un bucle "for-each" para recorrer la lista
        for (Alumno al : listaAlumnos) {
            mapaAlumnos.put(al.getDni(), al);
        }
        System.out.println("Sincronización completada: Datos cargados en el HashMap.");

        // 4. Buscar un alumno por DNI
        System.out.print("\nIntroduce un DNI para buscar: ");
        String dniBusqueda = sc.nextLine();

        if (mapaAlumnos.containsKey(dniBusqueda)) {
            System.out.println("Alumno encontrado: " + mapaAlumnos.get(dniBusqueda));
        } else {
            System.out.println("No existe ningún alumno con ese DNI.");
        }

        // 5. Eliminar un alumno (Reflejando el cambio en ambos)
        System.out.print("\nIntroduce el DNI del alumno a eliminar: ");
        String dniEliminar = sc.nextLine();

        if (mapaAlumnos.containsKey(dniEliminar)) {
            // Paso A: Obtener la referencia del objeto antes de borrarlo del mapa
            Alumno alumnoABorrar = mapaAlumnos.get(dniEliminar);

            // Paso B: Eliminar del HashMap (por clave)
            mapaAlumnos.remove(dniEliminar);

            // Paso C: Eliminar de la Lista (por objeto)
            listaAlumnos.remove(alumnoABorrar);

            System.out.println("Alumno eliminado correctamente de ambas estructuras.");
        } else {
            System.out.println("No se pudo eliminar: El DNI no existe.");
        }

        // Verificación final
        System.out.println("\nEstado final de la lista (Tamaño: " + listaAlumnos.size() + "):");
        for (Alumno al : listaAlumnos) {
            System.out.println(al);
        }

        sc.close();
    }
}
