package carpetaPersonal.tareasClase.capitulo01.bucles.for1;

import java.util.Scanner;

public class SumaMedia0 {
    public static void main(String[] args) {
        /*
        Realiza un ejercicio que pida números al usuario. El programa debe detenerse cuando el usuario introduzca el número 
        0 (cero), que no debe tenerse en cuenta para ninguna operación aritmética, simplemente para salir 
        de la aplicación. Cuando el programa haya terminado, se debe sacar en pantalla el valor de la suma  y de la media 
        de todos los números.
         */
        
        Scanner sc = new Scanner(System.in);
        int suma = 0;
        int contador = 0;
        
        // Introducción

        System.out.println("---Suma y media de números---");
        
        // Bucle para sumar los números.

        for (;true;) {
            System.out.println("Introduzca número (0 para salir): ");
            int num = sc.nextInt();

            if (num == 0) {
                System.out.println("Saliendo...");
                break;
            } else  {
                suma += num;
                contador++;
            }
        }

        // Resultado
        if (contador == 0){
            System.out.println("Ningún valor introducido, prueba otra vez.");
            return;
        }

        double media = (double)suma / contador;

        System.out.println("Suma de números: " + suma);
        System.out.println("Media: " + (media));

        sc.close();
    }
}
