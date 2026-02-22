package cursosOnline.cursoMouredvJava.nivel1.teoria;

import java.util.HashMap;

public class Maps {

    static void main(String[] args) {

        // Declaración y creación
        HashMap<String, String> names = new HashMap<>();
        var numbers = new HashMap<Integer, String>();

        // Tamaño
        System.out.println(names.size());

        // Añadir elementos
        names.put("Sevi", "sevi@gmail.com");
        names.put("Borja", "borja@gmail.com");
        System.out.println(names.size());
        System.out.println(names);

        // Acceder a los elementos
        System.out.println(names.get("Sevi")); // Reacciona a la clave y devuelve el otro valor.
        System.out.println(names.get("Seli")); // Como no está devuelve null.

        // Verificar elementos
        System.out.println(names.containsKey("Sevi"));
        System.out.println(names.containsKey("Seli"));
        System.out.println(names.containsValue("sevi@gmail.com"));

        // Eliminar elementos
        names.remove("Sevi"); // Con poner la clave ya borra el resto.
        System.out.println(names);

        // Limpiar el HashMap
        names.clear();
        System.out.println(names);

        // Modificación de elementos
        names.put("Borja", "sevi@gmail.com"); // Actualiza la información completa.
        System.out.println(names);
        names.replace("Borja", "borja@gmail.com"); // No actualiza el elemento key.
        System.out.println(names);

        names.putIfAbsent("Sevi", "sevi@gmail.com"); // Añade si no existe.
        System.out.println(names);

        // Otras funciones
        System.out.println(names.isEmpty());
        var values = names.values();
        System.out.println(values);

        // Hay mas funciones para ver.
    }
}
