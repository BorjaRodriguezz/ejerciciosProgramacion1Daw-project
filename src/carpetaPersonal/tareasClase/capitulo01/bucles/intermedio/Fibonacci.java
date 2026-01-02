package carpetaPersonal.tareasClase.capitulo01.bucles.intermedio;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        /*
        Escribe un programa que imprima los primeros n términos de la secuencia de Fibonacci.
         */

        Scanner sc = new Scanner(System.in);

        // Variables.

        int i = 1;
        int j = 1;
        int suma = 0;

        // Información.

        System.out.println("---SECUENCIA DE FIBONACCI---");
        System.out.println("Introduzca número de terminos para fibonacci:");
        int num  = sc.nextInt();

        // Bucle para secuencia de fibonacci.
        for (int k = 1; k <= num; k++) {
            suma = i + j;
            i = j;
            j = suma;
            System.out.println(k + ". " + suma);
        }

        sc.close();
    }
}
