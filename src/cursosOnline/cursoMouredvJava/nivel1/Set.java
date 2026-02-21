package cursosOnline.cursoMouredvJava.nivel1;

import java.util.ArrayList;
import java.util.HashSet;

public class Set {

    static void main(String[] args) {

        // Declaración y creación
        HashSet<String> names = new HashSet<>();
        var numbers = new HashSet<Integer>();

        // Tamaño
        System.out.println(names.size());

        // Añadir elementos
        names.add("Borja");
        names.add("Rubén");
        names.add("Seli");
        names.add("borja@sevi.com");
        System.out.println(names.size());
        System.out.println(names);

        // Eliminar elementos
        names.remove("Rubén");
        System.out.println(names.size());

        // Buscar elementos
        System.out.println(names.contains("Seli")); // No diferencia mayúsculas así
        System.out.println(names.contains("sevi"));

        names.add("Sevi");
        names.add("Sevi"); // Solo deja uno si son iguales
        names.add("Sevi");
        System.out.println(names);

        // names.addAll(numbers); Error compatibilidad de datos

        var countries = new HashSet<String>();
        countries.add("España");
        countries.add("Mexico");
        countries.add("Argentina");
        countries.add("Borja");

        names.addAll(countries);

        System.out.println(names); // Sigue sin mostrar valores repetidos

        names.removeAll(countries); // Borra los paises añadidos a la lista.
        System.out.println(names);

        names.retainAll(countries); // Deja solo los elementos que son iguales.
        System.out.println(names);
    }
}
