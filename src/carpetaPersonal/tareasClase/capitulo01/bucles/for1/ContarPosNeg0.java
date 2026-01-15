package carpetaPersonal.tareasClase.capitulo01.bucles.for1;

import java.util.Scanner;

public class ContarPosNeg0 {
    public static void main(String[] args) {
        /*
        Realiza un ejercicio que pida números al usuario, hasta que uno de ellos sea 0 (cero). Al finalizar se debe imprimir
        en pantalla cuantos son positivos y cuantos negativos. No debes tener en cuenta el 0 (cero).
         */

        Scanner sc = new Scanner(System.in);
        int pos = 0;
        int neg = 0;

        // Bucle para contar números

        for (int i = 0; true; i++) {
            System.out.println("Introduzca un número (0 para salir): ");
            int num = sc.nextInt();

            if (num == 0) {
                System.out.println("Saliendo...");
                break;
            }
            if (num < 0) {
                neg++;
            }
            if (num > 0) {
                pos++;
            }
        }

        // Resultado

        System.out.println("Positivos: " + pos);
        System.out.println("Negativos: " + neg);

        sc.close();
    }
}
