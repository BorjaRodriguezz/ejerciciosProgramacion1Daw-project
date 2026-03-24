package examenes.EVA2.examen20260320.ejercicio02;

import java.util.Scanner;

public class Main {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AnalizadorNumero analizadorNumero = new AnalizadorNumero();

        int suma = 0;
        int digito;
        int contadorPri = 0;
        int contadorPar = 0;

        System.out.println("\nIntroduce un número: ");
        int numero = sc.nextInt();
        int numOriginal = numero;

        while (numero > 0) {
            digito = numero % 10;
            suma = suma + digito;
            if (digito % 2 == 0) {
                System.out.println("Dígito: " + digito + " -> Par");
                contadorPar++;
            }
            if (digito % 2 != 0) {
                System.out.println("Dígito: " + digito + " -> Impar");
            }
            if (digito == 2 || digito == 3 || digito == 7 || digito == 5) {
                System.out.println("Dígito: " + digito + " -> Primo");
                contadorPri++;
            }
            numero = numero / 10;
        }

        System.out.println("\nLa suma de dígitos del número " + numOriginal + " es: " + suma);
        System.out.println("Número de dígitos primos es: " + contadorPri);
        System.out.println("Número de dígitos pares es: " + contadorPar);

        sc.close();
    }

}
