package carpetaPersonal.tareasClase.capitulo01.bucles.intermedio;

import java.util.Scanner;

public class SumaDigitos {
    public static void main(String[] args) {
        /*
        Desarrolla un programa que sume los dígitos de un número entero.
         */

        Scanner sc = new Scanner(System.in);
        int suma = 0;

        // Solictud número.
        System.out.println("Introduzca número: ");
        int num = sc.nextInt();

        // Excepción

        if (num < 0){
            System.out.println("Valor invalido...");
        }
        if (num == 0){
            System.out.println("La suma es 0.");
        }

        // Bucle para sumar digitos.

        while (num > 0) {
            suma += num % 10;
            num /= 10;
        }

        // Resultado.

        System.out.println("Suma digitos : " + suma);

        sc.close();
    }
}
