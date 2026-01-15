package carpetaPersonal.tareasClase.capitulo01.condicionales;

import java.util.Scanner;

public class CalculadoraAvanzada {
    public static void main(String[] args) {
        /*
        Realiza una calculadora avanzada, pero con la particularidad de que las operaciones deben ser raices, potencias
        y el módulo de la división.
         */

        Scanner sc = new Scanner(System.in);

        // Introducción.

        System.out.println("---Calculadora avanzada---");

        // Solicitud en menú

        System.out.println("1. Raíz cuadradada.");
        System.out.println("2. Potencia.");
        System.out.println("3. Módulo de la división.");
        System.out.println("0. Salir.");
        int opcion = sc.nextInt();

        // Switch con calculadora.

        switch (opcion) {
            case 0:
                System.out.println("Saliendo...");
                break;

            case 1:
                System.out.println("---Raíz cuadradada---");
                System.out.println("Introduzca número: ");
                double numRaiz = sc.nextDouble();
                if (numRaiz < 0) {
                    System.out.println("El valor no puede ser negativo.");
                }else System.out.println("Resultado: " + Math.sqrt(numRaiz));
                break;

            case 2:
                System.out.println("---Potencia---");
                System.out.println("Introduzca número: ");
                double numPotencia = sc.nextDouble();
                System.out.println("Introduzca exponente: ");
                double exponente = sc.nextDouble();
                System.out.println("Resultado: " + Math.pow(numPotencia, exponente));
                break;

            case 3:
                System.out.println("---Módulo de división---");
                System.out.println("Introduce dividendo: ");
                double numDividendo = sc.nextDouble();
                System.out.println("Introduce divisor: ");
                double numDivisor = sc.nextDouble();
                System.out.println("Resultado: " + (numDividendo % numDivisor));
                break;

            default:
                System.out.println("Valor no válido.");
                break;
        }
    }
}
