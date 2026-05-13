package cursosOnline.cursoMouredvJava.nivel1.teoria;

import java.util.ArrayList;

public class List {

    public static void main(String[] args) {

        // Declaración y creación
        ArrayList<String> names = new ArrayList<>();
        var numbers = new ArrayList<Integer>();

        // Tamaño
        System.out.println(names.size());

        // Añadir elementos
        names.add("Borja");
        names.add("Rubén");
        names.add("Seli");
        System.out.println(names.size());

        // Acceder a los elementos
        System.out.println(names.get(0)); // getFirst muestra el primero
        System.out.println(names.get(1)); // getLast muestra el último

        // Modificar elementos
        names.set(0, "Sevi");
        System.out.println(names.get(0));

        // Eliminar elementos
        names.remove(2);
        //System.out.println(names.get(2)); Error porque ya no hay elemento

        // Buscar elementos
        System.out.println(names.contains("Sevi"));
        System.out.println(names.contains("Seli"));

        // Limpiar ArrayList
        System.out.println(names);
        names.clear();
        System.out.println(names.size());

        // Más funciones que puedes ver haciendo names.
    }
}
