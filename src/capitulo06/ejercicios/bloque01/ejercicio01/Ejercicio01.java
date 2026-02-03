package capitulo06.ejercicios.bloque01.ejercicio01;

import java.util.*;

public class Ejercicio01 {
    static Scanner sc = new Scanner(System.in);

    static void main(String[] args) {
        List<Integer> lista = new ArrayList<>();
        int opcion;

        do {
            Menu();

            opcion = sc.nextInt();
            sc.nextLine(); // Limpia el Scanner

            switch (opcion) {
                case 1:
                    CreacionRandom(lista);
                    break;
                case 2:
                    CalculoEstadistica(lista);
                    break;
                case 3:
                    AgregaValores(lista);
                    break;
                case 4:
                    ELiminarValores(lista);
                    break;
                case 5:
                    System.out.println("Lista: " + lista);
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);

        System.out.println("Saliendo...");
    }

    public static void Menu() {
        System.out.println("---Menú principal---"
                + "\n0- Abandonar el programa."
                + "\n1- Crear aleatoriamente la lista de valores."
                + "\n2- Calcular suma, media, mayor y menor."
                + "\n3- Agregar una cantidad de nuevos valores."
                + "\n4- Eliminar elementos cuyo valor este en un intervalo."
                + "\n5- Imprimir la lista.");
    }

    public static void CreacionRandom(List<Integer> lista) {
        System.out.println("Longitud de lista: ");
        int longitud = sc.nextInt();
        System.out.println("Valor mínimo: ");
        int min = sc.nextInt();
        System.out.println("Valor máximo: ");
        int max = sc.nextInt();

        lista.clear();

        for (int i = 0; i < longitud; i++) {
            lista.add(GenerarAleatorio(min, max));
        }
    }

    public static int GenerarAleatorio(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min;
    }

    public static void CalculoEstadistica(List<Integer> lista) {
        if (lista.isEmpty()) {
            System.out.println("Lista vacía.");
            return;
        }

        int suma = 0;
        int mayor = Collections.max(lista); // Extrae el número mayor de la lista.
        int menor = Collections.min(lista); // Extrae el número menor de la lista.

        for (Integer integer : lista) {
            suma += integer;
        }
        double media = (double) suma / lista.size();

        System.out.println("Valor media: " + media
                + "\nValor mayor: " + mayor
                + "\nValor menor: " + menor);
    }

    public static void AgregaValores(List<Integer> lista) {
        System.out.println("Cantidad: ");
        int cantidad = sc.nextInt();
        System.out.println("Posición: ");
        int pos = sc.nextInt();
        System.out.println("Valor máximo: ");
        int max = sc.nextInt();
        System.out.println("Valor mínimo: ");
        int min = sc.nextInt();

        for (int i = 0; i < cantidad; i++) {
            int num = (GenerarAleatorio(min, max));
            if (pos >= 0 && pos <= lista.size()) {
                lista.add(pos++, num);
            } else  {
                lista.add(num);
            }
        }
    }

    public static void ELiminarValores(List<Integer> lista) {
        System.out.println("Intervalo (min max): ");
        System.out.println("Mínimo: ");
        int min = sc.nextInt();
        System.out.println("Máximo: ");
        int max = sc.nextInt();
        int cantidad = lista.size();

        lista.removeIf(n -> n >= min && n <= max);

        System.out.println("Elementos borrados: " + (cantidad - lista.size()));
    }
}
