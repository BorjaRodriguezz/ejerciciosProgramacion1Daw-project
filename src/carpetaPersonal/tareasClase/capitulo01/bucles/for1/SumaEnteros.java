package carpetaPersonal.tareasClase.capitulo01.bucles.for1;

import java.util.Scanner;

public class SumaEnteros {
    public static void main(String[] args) {
        /*
        Realiza un programa que pida al usuario cuatro números enteros, y calcule la suma solo de aquellos números introducidos
        por el usuario, que sean mayores de 10. Es decir, que si el usuario introduce el 5, el 15, el 6 y el 25, el programa
        debe calcular la suma solo de 15 más 25, ya que 5 y 6 son menores de 10.
         */

        Scanner sc = new Scanner(System.in);
        int suma = 0;

        // Bucle para pedir y sumar números.
        for (int i = 1; i <= 4; i++) {
            System.out.println("Introduzca un número entero: ");
            int num = sc.nextInt();

            if (num > 10) suma += num;
        }

        // Resultado.

        System.out.println("El resultado es: " + suma);

        sc.close();
    }
}
