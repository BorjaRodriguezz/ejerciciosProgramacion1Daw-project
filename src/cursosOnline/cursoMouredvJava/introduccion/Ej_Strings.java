package cursosOnline.cursoMouredvJava.introduccion;

public class Ej_Strings {

    // BLOQUE DE EJERCICIOS STRINGS

    static void main(String[] args) {

        // 1. Concatena dos cadens de texto.
        String pal1 = "Sevilla";
        String pal2 = "FC";
        String pal3 = pal1 + " " + pal2;
        System.out.println(pal3);

        // 2. Muestra la longitud de una cadena de texto.
        System.out.println(pal1.length());

        // 3. Muestra el primer y último caracter de un String.
        System.out.print(pal1.charAt(0));
        System.out.println(pal1.charAt(pal1.length()-1));

        // 4. Convierte a mayúscula y minúsculas un String.
        System.out.print(pal1.toUpperCase());
        System.out.println(pal1.toLowerCase());

        // 5. Comprueba si una cadena de texto contiene una palabra.
        String txt = "Hola que tal";
        System.out.println(txt.contains("que"));

        // 6. Formatea un String con un entero

    }

}
