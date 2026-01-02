package carpetaPersonal.tareasClase.capitulo01.bucles.for1;

import java.util.Scanner;

public class MediaUser {
    public static void main(String[] args) {
        /*
        Media de una cantidad de números introducidos por el usuario. El usuario especificará una cantidad de números, tras
        lo cual se le deben pedir tantos como este haya indicado. Al final se debe imprimir la media.
         */

        Scanner sc = new Scanner(System.in);
        int suma = 0;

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

            suma += num;
        }

        double media = (double) suma / solicitud;

        // Resultado.

        System.out.println("Media: " + media);

        sc.close();
    }
}
