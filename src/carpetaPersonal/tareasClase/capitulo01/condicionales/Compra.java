package carpetaPersonal.tareasClase.capitulo01.condicionales;

import java.util.Scanner;

public class Compra {
    /*
    Escribe un programa que lea el importe de una compra y la cantidad recibida y calcule el cambio a devolver, teniendo
    en cuenta que el número de monedas que se devuelven debe ser mínimo. Suponer que el sistema monetario utilizado consta
    de monedas de 100, 50, 20, 5, y 1 unidad. El precio viene dado en unidades monetarias enteras.
    Ejemplo: Pagamos con 2000 unidades monetarias un articulo que nos cuesta 375 unidades monetarias, la vuelta (1625 u)
    debería de ser de la siguiente forma:
    - 16 monedas de 100 = 1600
    - 1 moneda de 25 = 25
     */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Introducción.

        System.out.println("---Simulación de compra");

        // Solicitud de datos.

        System.out.println("Ingresa el valor del producto: ");
        int valor = sc.nextInt();
        System.out.println("Ingresa el valor del pago: ");
        int pago = sc.nextInt();

        int cambio = pago - valor;

        int mon100 = 0;
        int mon50 = 0;
        int mon20 = 0;
        int mon5 = 0;
        int mon1 = 0;

        if (pago < valor) {
            System.out.println("Cantidad insuficiente.");
            return;
        }  else if (pago > valor) {
            mon100 = cambio / 100;
            cambio = cambio % 100;
            mon50 = cambio / 50;
            cambio = cambio % 50;
            mon20 = cambio / 20;
            cambio = cambio % 20;
            mon5 = cambio / 5;
            cambio = cambio % 5;
            mon1 = cambio;
        } else  {
            System.out.println("Sin cambio, pago justo.");
            return;
        }

        // Resultado

        System.out.println("\nCambio de la compra: ");
        System.out.println("Monedas de 100: " + mon100);
        System.out.println("Monedas de 50: " + mon50);
        System.out.println("Monedas de 20: " + mon20);
        System.out.println("Monedas de 5: " + mon5);
        System.out.println("Monedas de 1: " + mon1);

        sc.close();
    }
}
