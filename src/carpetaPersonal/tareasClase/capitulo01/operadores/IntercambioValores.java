package carpetaPersonal.tareasClase.capitulo01.operadores;

import java.util.Scanner;

public class IntercambioValores {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedimos 2 valores y los mostramos

        System.out.println("Introduce 2 valores: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        System.out.println("\nAntes");
        System.out.println("Número1: " + num1);
        System.out.println("Número2: " + num2);

        // Creamos una tercera variable para intercambiar los valores.

        int num3 = num1;

        // Intercambiamos los valores.

        num1 = num2;
        num2 = num3;

        // Mostramos el estado actual de los valores.

        System.out.println("\nDespués");
        System.out.println("Numero1: " + num1);
        System.out.println("Numero2: " + num2);

    }
}
