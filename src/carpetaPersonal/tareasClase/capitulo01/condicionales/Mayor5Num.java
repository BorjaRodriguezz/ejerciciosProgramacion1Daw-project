package carpetaPersonal.tareasClase.capitulo01.condicionales;

import java.util.Scanner;

public class Mayor5Num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitamos 5 números al usuario.

        System.out.println("Introduce 5 valores: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();
        int num4 = sc.nextInt();
        int num5 = sc.nextInt();

        // Comparamos los 5 valores introduciendo la variable mayor.
        int mayor = num1;

        if (mayor < num2) mayor = num2;
        if (mayor < num3) mayor = num3;
        if (mayor < num4) mayor = num4;
        if (mayor < num5) mayor = num5;

        // Resultado.

        System.out.println("Mayor: " + mayor);
    }
}
