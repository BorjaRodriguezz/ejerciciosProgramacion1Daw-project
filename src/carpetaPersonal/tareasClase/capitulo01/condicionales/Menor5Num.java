package carpetaPersonal.tareasClase.capitulo01.condicionales;

import java.util.Scanner;

public class Menor5Num {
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
        int menor = num1;

        if (menor > num2) menor = num2;
        if (menor > num3) menor = num3;
        if (menor > num4) menor = num4;
        if (menor > num5) menor = num5;

        // Resultado.

        System.out.println("Menor: " + menor);
    }
}
