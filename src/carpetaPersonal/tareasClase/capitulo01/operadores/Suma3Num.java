package carpetaPersonal.tareasClase.capitulo01.operadores;

import java.util.Scanner;

public class Suma3Num {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // Solicitamos 3 números.

        System.out.println("Introduzca 3 valores (pulsar intro después de cada valor):");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();

        // Sumamos y mostramos el resultado
        System.out.println("Suma de los valores: " + (num1 + num2 + num3));
    }
}
