package carpetaPersonal.tareasClase.capitulo01.operadores;

import java.util.Scanner;

public class Solicitud3Num2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitamos y mostramos los números.

        System.out.println("Introduzca un valor entero:");
        int entero = sc.nextInt();
        System.out.println("Entero: " + entero);

        System.out.println("Introduzca un valor flotante:");
        float flotante = sc.nextFloat();
        System.out.println("Flotante: " + flotante);

        System.out.println("Introduzca un valor double:");
        double doble = sc.nextDouble();
        System.out.println("Double: " + doble);
    }
}
