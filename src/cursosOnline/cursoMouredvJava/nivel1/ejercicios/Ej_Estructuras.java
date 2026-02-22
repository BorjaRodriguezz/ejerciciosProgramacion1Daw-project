package cursosOnline.cursoMouredvJava.nivel1.ejercicios;

import java.util.Arrays;
import java.util.*;

public class Ej_Estructuras {

    static void main(String[] args) {

        // 1. Crea un array con 5 valores e imprime su longitud.
        String[] array = new String[3];
        System.out.println(array.length);

        // 2. Modifica uno de los valores de los array e imprime el valor del índice antes y dsp de modificarlo.
        array[0] = "Java";
        System.out.println("Antes: " + array[0]);
        array[0] = "Python";
        System.out.println("Después: " + array[0]);

        // 3. Crea un ArrayList vacío.
        ArrayList<Integer> numbers = new ArrayList<>();

        // 4. Añade 4 valores al ArrayList y elimina uno a continuación.
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.remove(1); // Borramos el elemento de la lista en la posicion 1.
        System.out.println(numbers);

        // 5. Crea un HashSet con 2 valores diferentes.
        HashSet<String> names = new HashSet<>();
        names.add("Borja");
        names.add("Sevi");

        // 6. Añade un nuevo valor repetido y otro sin repetir al HashSet.
        names.add("Borja");
        names.add("Seli");
        System.out.println(names);

        // 7. Elimina uno de los elementos del HashSet.
        names.remove("Seli");
        System.out.println(names);

        // 8. Crea un HashMap donde la clave sea un nombre y el valor el número de teléfono. Añade 3 contactos.
        HashMap<Integer, String> contactos = new HashMap<>();
        contactos.put(1, "123456789");
        contactos.put(2, "987654321");
        contactos.put(3, "666777888");

        // 9. Modifica uno de los contactos y elimina otro.
        contactos.replace(1, "111222333");
        contactos.remove(2);
        System.out.println(contactos);

        // 10. Dado un Array, transformalo en un ArrayList, a continuación en un HashSet y finalmente en un HashMap con clave y valor iguales.
        ArrayList<String> nombres = new ArrayList<>(Arrays.asList(array));
        HashSet<String> nombres2 = new HashSet<>(Arrays.asList(array));
        //HashMap<String, String> nombres3 = new HashMap<>(Arrays.asList(array));
        System.out.println(nombres);
        System.out.println(nombres2);
/*        System.out.println(nombres3);*/
    }
}
