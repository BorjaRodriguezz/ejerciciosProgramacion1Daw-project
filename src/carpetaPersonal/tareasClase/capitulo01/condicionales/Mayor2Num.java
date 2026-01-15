package carpetaPersonal.tareasClase.capitulo01.condicionales;

import java.util.Scanner;

public class Mayor2Num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitamos 2 números al usuario.

        System.out.println("Introduce 2 valores: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        // Comparamos los 2 valores y mostramos el resultado.
        if (num1 > num2) {
            System.out.println("Mayor valor: " + num1);
        } if (num2 > num1) {
            System.out.println("Mayor valor: " + num2);
        } if (num1 == num2) {
            System.out.println("Los valores valen lo mismo.");
        }
    }
}
