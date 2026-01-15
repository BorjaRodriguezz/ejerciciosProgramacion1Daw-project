package carpetaPersonal.tareasClase.capitulo01.bucles.whileDoWhile;

import java.util.Scanner;

public class numPrimo {
    public  static void main(String[] args) {
        /*
        Crea un programa que compruebe si un número es primo o no. Debes pedir al usuario un número y después informar de
        si se trata de un número primo o compuesto. Tienes prohibido el uso del bucle "for".
         */

        Scanner sc = new Scanner(System.in);

        // Solicitamos el número.

        System.out.println("Introduzca un número: ");
        int num = sc.nextInt();

        // Si es menor que uno no puede ser primo.

        if (num <= 1){
            System.out.println("Valor no valido...");
            return;
        }

        // Bucle para saber si es primo o compuesto.

        int i = num / 2;
        boolean esPrimo = true;
        while (i > 1){
            if (num % i == 0){
                esPrimo = false;
                break;
            }
            i--;
        }

        // Resultado

        if (esPrimo) {
            System.out.println("El número es primo.");
        } else {
            System.out.println("El número es compuesto.");
        }

        sc.close();
    }
}
