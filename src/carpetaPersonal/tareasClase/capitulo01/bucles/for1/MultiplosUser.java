package carpetaPersonal.tareasClase.capitulo01.bucles.for1;

import java.util.Scanner;

public class MultiplosUser {
    public static void main(String[] args) {
        /*
        Reforma el ejercicio anterior, para que el límite sea también introducido por el usuario.
         */

        Scanner sc = new Scanner(System.in);

        // Solicitud usuario

        System.out.println("Introduzca número: ");
        int num = sc.nextInt();

        if (num < 1) {
            System.out.println("Solo números positivos.");
            return;
        }

        System.out.println("Introduzca límite: ");
        int lim = sc.nextInt();

        System.out.println("Multiplos de " + num + ":");

        // Bucle para sacar multiplos del número.

        for (int i = num; i <= lim; i += num) {
            System.out.println(i);
        }

        System.out.println("Proceso finalizado...");
        sc.close();
    }
}
