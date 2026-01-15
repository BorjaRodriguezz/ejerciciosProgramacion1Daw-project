package carpetaPersonal.tareasClase.capitulo01.operadores;

import java.util.Scanner;

public class Solicitud3Num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitamos los números.

        System.out.println("Introduzca un valor entero:");
        int entero = sc.nextInt();

        System.out.println("Introduzca un valor flotante:");
        float flotante = sc.nextFloat();

        System.out.println("Introduzca un valor double:");
        double doble = sc.nextDouble();

        // Mostramos los números.

        System.out.println("Entero: " + entero + " Flotante: " +  flotante + " Double: " + doble);
    }
}
