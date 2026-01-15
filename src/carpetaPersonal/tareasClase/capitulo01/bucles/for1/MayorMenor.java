package carpetaPersonal.tareasClase.capitulo01.bucles.for1;

import java.util.Scanner;

public class MayorMenor {
    public static void main(String[] args) {
        /*
        Mayor y menor de una cantidad de números dada por el usuario. El usuario introducirá una cantidad de números, tras
        lo cual se le deben pedir tantos como este haya indicado. Al final se debe imprimir el mayor y el menor de todos
        los introducidos.
         */

        Scanner sc = new Scanner(System.in);
        int mayor = 0;
        int menor = 0;

        // Solicitud al usuario

        System.out.println("Cantidad de numeros para contar: ");
        int solicitud = sc.nextInt();

        if (solicitud == 0) {
            System.out.println("No se han solicitado números.");
            return;
        }

        // Bucle para pedir y sumar números.
        for (int i = 1; i <= solicitud; i++) {
            System.out.println(i + ". Introduzca un número entero: ");
            int num = sc.nextInt();

            if (i == 1) {
                mayor = num;
                menor = num;
            } else {
                if (num > mayor) {
                    mayor = num;
                }
                if (num < menor) {
                    menor = num;
                }
            }

        }

        // Resultado.

        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);

        sc.close();
    }
}