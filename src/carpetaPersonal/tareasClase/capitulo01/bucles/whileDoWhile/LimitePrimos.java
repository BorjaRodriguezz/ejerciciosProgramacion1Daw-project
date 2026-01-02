package carpetaPersonal.tareasClase.capitulo01.bucles.whileDoWhile;

import java.util.Scanner;

public class LimitePrimos {
    public static void main(String[] args) {
        /*
        Crea un programa que compruebe si son primos o compuestos todos los números entre un límite inferior y uno superior
        que debes pedir al usuario. Tienes prohibido el uso del bucle "for".
         */

        Scanner sc = new Scanner(System.in);

        // Solicitamos los límites.

        System.out.println("Introduzca límite inferior: ");
        int limI = sc.nextInt();
        System.out.println("Introduzca límite superior: ");
        int limS = sc.nextInt();

        // Excepciones.

        if (limI > limS) {
            System.out.println("Valores sin sentido...");
            return;
        }

        if (limI <= 1){
            System.out.println("Valor no valido...");
            return;
        }

        // Bucle para comprobar los números.
        while (limI <= limS){
            int i = limI / 2;
            boolean esPrimo = true;
            while (i > 1){
                if (limI % i == 0){
                    esPrimo = false;
                    break;
                }
                i--;
            }
            if (esPrimo){
                System.out.println(limI + " es un número primo.");
            } else System.out.println(limI + " es un número compuesto.");
            limI++;
        }

        sc.close();
    }
}
