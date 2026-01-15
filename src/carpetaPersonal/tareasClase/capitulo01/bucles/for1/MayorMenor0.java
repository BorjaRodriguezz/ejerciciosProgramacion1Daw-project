package carpetaPersonal.tareasClase.capitulo01.bucles.for1;

import java.util.Scanner;

public class MayorMenor0 {
    public static void main(String[] args) {
        /*
        Realiza un ejercicio que pida números al usuario hasta que este introduzca el 0 (cero). Al finalizar el ejercicio
        se debe imprimir en pantalla el valor mayor y el menor introducido. El valor 0 (cero) no debe tenerse en cuenta.
         */

        Scanner sc = new Scanner(System.in);

        int mayor = 0;
        int menor = 0;
        int contador = 0;

        // Introducción

        System.out.println("---Suma y media de números---");

        // Bucle para sumar los números.

        for (int i = 0;true; i++) {
            System.out.println("Introduzca un número (0 para salir): ");
            int num = sc.nextInt();

            if (num == 0) {
                System.out.println("Saliendo...");
                break;
            }
            contador++;
            if (i == 0) {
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

        // Resultado
        if (contador == 0){
            System.out.println("Ningún valor introducido, prueba otra vez.");
            return;
        } else {
            System.out.println("Mayor: " + mayor);
            System.out.println("Menor: " + menor);
        }

        sc.close();

    }
}
