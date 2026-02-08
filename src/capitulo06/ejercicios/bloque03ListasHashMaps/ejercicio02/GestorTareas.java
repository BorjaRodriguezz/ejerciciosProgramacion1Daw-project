package capitulo06.ejercicios.bloque03ListasHashMaps.ejercicio02;

import java.util.*;

public class GestorTareas {

    static void main(String[] args) {

        // 1. Inicializar estructuras
        List<Tarea> tareas = new ArrayList<>();
        HashMap<Integer, Tarea> tareasCompletadas = new HashMap<>();

        // 2. Cargar tareas en la lista (algunas completadas, otras no)
        tareas.add(new Tarea(1, "Comprar pan", true));
        tareas.add(new Tarea(2, "Estudiar Java", false));
        tareas.add(new Tarea(3, "Ir al gimnasio", true));

        // 3. Transferir y Eliminar
        // Usamos un Iterator para poder borrar de la lista mientras la recorremos
        Iterator<Tarea> it = tareas.iterator();

        while (it.hasNext()) {
            Tarea t = it.next();

            if (t.getesCompletada()) {
                // Añadimos al HashMap usando el ID como clave
                tareasCompletadas.put(t.getId(), t);
                // Eliminamos de la lista original de forma segura
                it.remove();
            }
        }

        // 4. Mostrar resultados
        System.out.println("=== TAREAS PENDIENTES (En la Lista) ===");
        for (Tarea pendiente : tareas) {
            System.out.println(pendiente);
        }

        System.out.println("\n=== TAREAS COMPLETADAS (En el HashMap) ===");
        // Recorremos los valores del HashMap
        for (Tarea completada : tareasCompletadas.values()) {
            System.out.println(completada);
        }
    }
}
