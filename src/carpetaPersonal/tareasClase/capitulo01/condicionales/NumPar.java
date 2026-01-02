package carpetaPersonal.tareasClase.capitulo01.condicionales;

import java.util.Scanner;

public class NumPar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitamos un número.

        System.out.println("Introduce un número: ");
        int num = sc.nextInt();

        // Condicional para saber si un número es par.

        if (num % 2 == 0){
            System.out.println("Es un número par.");
        } else {
            System.out.println("Es un número impar.");
        }
    }
}
