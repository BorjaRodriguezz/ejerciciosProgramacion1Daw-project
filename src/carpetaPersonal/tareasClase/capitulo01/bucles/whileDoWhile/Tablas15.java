package carpetaPersonal.tareasClase.capitulo01.bucles.whileDoWhile;

public class Tablas15 {
    public static void main(String[] args) {
        /*
        Crea un ejercicio que imprima en pantalla todas las tablas de multiplicar desde el 1 hasta el 15. Debes utilizar
        únicamente bucles de tipo "do...while".
         */

        // Bucle para mostrar tablas.
        int tabla = 1;
        do {
            int i = 0;
            System.out.println("Tabla del " + tabla);
            do {
                System.out.println(i * tabla);
                i++;
            } while (i <= 10);
            tabla++;
        } while (tabla <= 15);
    }
}
