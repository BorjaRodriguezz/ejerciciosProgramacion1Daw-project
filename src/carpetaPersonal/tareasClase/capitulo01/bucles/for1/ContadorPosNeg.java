package carpetaPersonal.tareasClase.capitulo01.bucles.for1;

import java.util.Scanner;

public class ContadorPosNeg {
    public static void main(String[] args) {
        /*
        Realiza un ejercicio que pida números al usuario, tantos como indique el usuario. al final debe aparecer cuantos
        números positivos y negativos se han introducido.
         */

        Scanner sc = new Scanner(System.in);
        int positivos = 0;
        int negativos = 0;

        // Solicitud al usuario

        System.out.println("Cantidad de numeros para contar: ");
        int solicitud = sc.nextInt();

        // Bucle para pedir y contar números.
        for (int i = 1; i <= solicitud; i++) {
            System.out.println(i + ". Introduzca un número entero: ");
            int num = sc.nextInt();

            if (num >= 0) {
                positivos++;
            } else  {
                negativos++;
            }
        }

        // Resultado.

        System.out.println("Números positivos: " + positivos);
        System.out.println("Números negativos: " + negativos);

        sc.close();
    }
}
