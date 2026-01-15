package carpetaPersonal.tareasClase.capitulo01.bucles.for1;

import java.util.Scanner;

public class SumaUser {
    public  static void main(String args[]) {
        /*
        Modifica el ejercicio anterior de manera que, en lugar de que el programa siempre pida cuatro números, sea el usuario
        el que decida cuantos números se van a pedir.
         */

        Scanner sc = new Scanner(System.in);
        int suma = 0;

        // Solicitud al usuario

        System.out.println("Cantidad de numeros para sumar: ");
        int solicitud = sc.nextInt();

        // Bucle para pedir y sumar números.
        for (int i = 1; i <= solicitud; i++) {
            System.out.println("Introduzca un número entero: ");
            int num = sc.nextInt();

            if (num > 10) suma += num;
        }

        // Resultado.

        System.out.println("El resultado es: " + suma);

        sc.close();

    }
}
