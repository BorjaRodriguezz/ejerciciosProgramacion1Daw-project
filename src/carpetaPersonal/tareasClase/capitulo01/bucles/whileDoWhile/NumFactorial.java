package carpetaPersonal.tareasClase.capitulo01.bucles.whileDoWhile;

import java.util.Scanner;

public class NumFactorial {
    public static void main(String[] args) {
        /*
        Calcula el factorial de un número dado por el usuario. Debes usar sólo el bucle while.
         */

        Scanner sc = new Scanner(System.in);

        // Solicitud al usuario.

        System.out.println("Introduzca número: ");
        int num = sc.nextInt();
        int save = num;

        // Excepciones.

        if (num < 0) {
            System.out.println("Valor invalido");
            return;
        }
        if (num == 0) {
            System.out.println("Factorial de 0: 1");
            return;
        }
        if (num == 1) {
            System.out.println("Factorial de 1: 1");
            return;
        }

        // Bucle para calcular el factorial.

        int i = num - 1;
        while (i > 1) {
            num *= i;
            i--;
        }

        // Resultado

        System.out.println("Factorial de " + save + " : " + num);

        sc.close();
    }
}
