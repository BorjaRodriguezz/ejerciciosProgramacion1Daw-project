package capitulo06.ejercicios.bloque01.ejercicio01;

import java.util.*;

public class Ejercicio02 {
    static Scanner sc = new Scanner(System.in);

    static void main(String[] args) {
        List<String> lista = new ArrayList<>();
        int opcion;

        do {
            Menu();

            opcion = sc.nextInt();
            sc.nextLine(); // Limpia el scanner

            switch (opcion) {
                case 1:
                    AgregarLinea(lista);
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    System.out.println(lista);
                    break;
                default:
                    System.out.println("Opción invalida.");
            }

        } while (opcion != 0);
        System.out.println("Saliendo...");
    }

    public static void Menu(){
        System.out.println("--- MENÚ PRINCIPAL ---" +
                "\n0- Abandonar el programa." +
                "\n1- Agregar una línea de texto." +
                "\n2- Insertar una línea en cualquier posición del texto." +
                "\n3- Editar una línea." +
                "\n4- Borrar una línea." +
                "\n5- Cortar un conjunto de líneas." +
                "\n6- Pegar un conjunto de líneas cortadas en una determinada posición." +
                "\n7- Imprimir fichero."
                );
    }

    public static void AgregarLinea(List<String> lista){
        System.out.println("Introduce texto: ");
        String texto = sc.nextLine();
        lista.add(texto);
    }
}
