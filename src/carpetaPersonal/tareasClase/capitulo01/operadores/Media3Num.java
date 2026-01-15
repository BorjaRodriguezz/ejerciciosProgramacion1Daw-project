package carpetaPersonal.tareasClase.capitulo01.operadores;

import java.util.Scanner;

public class Media3Num {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // Solicitamos 3 números.

        System.out.println("Introduzca 3 valores (pulsar intro después de cada valor):");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();

        // Mostramos la media los 3 números.
        System.out.println("Media de los 3 valores: " + ((num1 + num2 + num3) / 3));
    }
}
