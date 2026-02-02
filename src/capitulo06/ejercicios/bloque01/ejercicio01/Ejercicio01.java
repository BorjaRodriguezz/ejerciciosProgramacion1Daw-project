package capitulo06.ejercicios.bloque01.ejercicio01;

import java.util.*;

public class Ejercicio01 {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> lista = new ArrayList<>();
        int opcion;

        do {
            Menu();

            opcion = sc.nextInt();
            sc.nextLine(); // Limpia el Scanner

            switch (opcion) {
                case 1:
                    break;
                case 2:
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);

        System.out.println("Saliendo...");
    }

    public static void Menu() {
        System.out.println("---Menú principal---");
        System.out.println("0- Abandonar el programa.");
        System.out.println("1- Crear aleatoriamente la lista de valores.");
        System.out.println("2- Calcular suma, media, mayor y menor.");
        System.out.println("3- Agregar una cantidad de nuevos valores.");
        System.out.println("4- Eliminar elementos cuyo valor este en un intervalo.");
        System.out.println("5- Imprimir la lista.");
    }

    public static void CreacionRandom(List<Integer> lista) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Longitud de lista: ");
        int longitud = sc.nextInt();
        System.out.println("Valor mínimo: ");
        int min = sc.nextInt();
        System.out.println("Valor máximo: ");
        int max = sc.nextInt();

        lista.clear();

    }
}
