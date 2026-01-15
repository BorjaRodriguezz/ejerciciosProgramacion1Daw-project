package carpetaPersonal.tareasClase.capitulo01.bucles.whileDoWhile;

import java.util.Scanner;

public class NumBinario {
    public static void main(String[] args) {
        /*
         Crea un programa que pida al usuario un número e imprima ese número en binario. Tienes prohibido el uso del bucle
         "for".
         */

        Scanner sc = new Scanner(System.in);

        // Solicitud al usuario.

        System.out.println("Introduzca número:");
        int num = sc.nextInt();

        // Excepción.

        if (num < 1) System.out.println("Valor no valido...");

        // Bucle para sacar binario.

        System.out.println("El numero introducido en binario es:");

        while (num > 0) {
            if (num % 2 == 0) {
                System.out.print(0);
            } else System.out.print(1);
            num /= 2;
        }
    }
}
