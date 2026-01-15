package carpetaPersonal.tareasClase.capitulo01.bucles.for1;

import java.util.Scanner;

public class TablasMult0 {
    public static void main(String[] args) {
        /*
        Realiza un ejercicio que pida números al usuario, hasta que uno de ellos sea 0 (cero). Para cada número introducido
        se debe mostrar en pantalla su tabla de multiplicar, desde el 0 (cero) hasta el 10.
         */

        Scanner sc = new Scanner(System.in);

        // Bucle para pedir números.

        for (int i = 0; true; i++) {
            System.out.println("Introduzca un numero (0 para salir): ");
            int num = sc.nextInt();

            if (num == 0) {
                System.out.println("Saliendo...");
                break;
            }
            if (num < 1) {
            System.out.println("Solo números positivos, saliendo...");
            break;
            }

            // Bucle para la tabla del número.

            System.out.println("Tabla del " + num + ".");
            for (int j = 0; j <= 10; j++) {
                System.out.println(num * j);
            }
        }

        sc.close();
    }
}
