package carpetaPersonal.tareasClase.capitulo01.condicionales;

import java.util.Scanner;

public class SumCatNum2 {
    public static void main(String[] args) {
        /*
        Realiza un ejercicio igual al anterior, pero al acabar, el programa no debe mostrar la suma de los números,
        sino cuantos han entrado en cada categoría. A esto se llema contadores, a diferencia del ejercicio anterior,
        que reciben el nombre de acumuladores.
         */

        Scanner sc = new Scanner(System.in);

        // Variables

        int sumNeg = 0;
        int sumPeq = 0;
        int sumMed = 0;
        int sumGra = 0;

        // Solicitamos 5 números.

        System.out.println("Introduce 5 números enteros: ");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int num3 = sc.nextInt();
        int num4 = sc.nextInt();
        int num5 = sc.nextInt();

        // Condicionales

        if (num1 < 0) sumNeg++;
        if (num2 < 0) sumNeg++;
        if (num3 < 0) sumNeg++;
        if (num4 < 0) sumNeg++;
        if (num5 < 0) sumNeg++;

        if (num1 >= 0 && num1 < 26) sumPeq++;
        if (num2 >= 0 && num2 < 26) sumPeq++;
        if (num3 >= 0 && num3 < 26) sumPeq++;
        if (num4 >= 0 && num4 < 26) sumPeq++;
        if (num5 >= 0 && num5 < 26) sumPeq++;

        if (num1 >= 26 && num1 < 251) sumMed++;
        if (num2 >= 26 && num2 < 251) sumMed++;
        if (num3 >= 26 && num3 < 251) sumMed++;
        if (num4 >= 26 && num4 < 251) sumMed++;
        if (num5 >= 26 && num5 < 251) sumMed++;

        if (num1 > 250) sumGra++;
        if (num2 > 250) sumGra++;
        if (num3 > 250) sumGra++;
        if (num4 > 250) sumGra++;
        if (num5 > 250) sumGra++;

        // Resultado

        System.out.println("\n---Suma de categorías---");
        System.out.println("Suma de negativos: " + sumNeg);
        System.out.println("Suma de pequeños: " + sumPeq);
        System.out.println("Suma de medidanos: " + sumMed);
        System.out.println("Suma de grandes: " + sumGra);
    }
}
