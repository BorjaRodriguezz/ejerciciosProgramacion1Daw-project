package cap07.ejercicios.blo04ListenerResultados;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Instanciar el controlador (Calculadora)
        Calculadora miCalculadora = new Calculadora();

        // 2. Instanciar el listener (MonitorAlarmas) y suscribirlo
        MonitorAlarmas vigilante = new MonitorAlarmas();
        miCalculadora.addCalculadoraListener(vigilante);

        int opcion = 0;

        // 3. Bucle del menú
        do {
            System.out.println("\n--- MENÚ DE OPERACIONES MATEMÁTICAS ---");
            System.out.println("1- Suma");
            System.out.println("2- Resta");
            System.out.println("3- Multiplicación");
            System.out.println("4- División");
            System.out.println("5- Raíz cuadrada");
            System.out.println("0- Salir");
            System.out.print("Elige una opción: ");

            opcion = scanner.nextInt();

            if (opcion >= 1 && opcion <= 4) {
                System.out.print("Introduce el primer número: ");
                double num1 = scanner.nextDouble();
                System.out.print("Introduce el segundo número: ");
                double num2 = scanner.nextDouble();

                switch (opcion) {
                    case 1:
                        System.out.println("Resultado: " + miCalculadora.sumar(num1, num2));
                        break;
                    case 2:
                        System.out.println("Resultado: " + miCalculadora.restar(num1, num2));
                        break;
                    case 3:
                        System.out.println("Resultado: " + miCalculadora.multiplicar(num1, num2));
                        break;
                    case 4:
                        System.out.println("Resultado: " + miCalculadora.dividir(num1, num2));
                        break;
                }
            } else if (opcion == 5) {
                System.out.print("Introduce el número para la raíz cuadrada: ");
                double num = scanner.nextDouble();
                System.out.println("Resultado: " + miCalculadora.raizCuadrada(num));
            } else if (opcion != 0) {
                System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        System.out.println("Saliendo de la calculadora...");
        scanner.close();
    }
}
