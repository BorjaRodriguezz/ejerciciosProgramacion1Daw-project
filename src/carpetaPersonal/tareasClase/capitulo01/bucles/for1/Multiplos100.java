package carpetaPersonal.tareasClase.capitulo01.bucles.for1;

import java.util.Scanner;

public class Multiplos100 {
    public static void main(String[] args) {
        /*
        Ejercicio que obtenga todos los múltiplos de un número introducido por el usuario. Se imprimirán todos los múltiplos
        menores de 100, este será el límite.
         */

        Scanner sc = new Scanner(System.in);

        // Solicitud usuario

        System.out.println("Introduzca número: ");
        int num = sc.nextInt();

        if (num < 1) {
            System.out.println("Solo números positivos.");
            return;
        }

        System.out.println("Multiplos de " + num + ":");

        // Bucle para sacar multiplos del número.

        for (int i = num; i <= 100; i += num) {
            System.out.println(i);
        }

        System.out.println("Proceso finalizado...");
        sc.close();
    }
}
