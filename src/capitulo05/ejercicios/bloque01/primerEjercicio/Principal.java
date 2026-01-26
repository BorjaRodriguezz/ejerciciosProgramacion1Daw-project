package capitulo05.ejercicios.bloque01.primerEjercicio;

import java.util.Arrays;
import java.util.Scanner;

public class Principal {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Persona[] personas = new Persona[3];
        int opcion;

        do {
            System.out.println("---Menú principal---");
            System.out.println("0- Salir.");
            System.out.println("1- Introducir persona.");
            System.out.println("2- Ver perosnas introducidas, con todos sus datos.");
            System.out.println("Elige una opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // Limpia el Scanner

            switch (opcion) {
                case 0:
                    System.out.println("Saliendo...");
                    break;
                case 1:
                    introducirPersona(personas, sc);
                    break;
                case 2:
                    mostrarPersonas(personas);
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }

    public static void introducirPersona(Persona[] personas, Scanner sc) {
        int indice = -1;

        // Buscamos el primer hueco que sea null
        for (int i = 0; i < personas.length; i++) {
            if (personas[i] == null) {
                indice = i;
                break;
            }
        }

        if (indice != -1) {
            System.out.println("Nombre: ");
            String nombre = sc.nextLine();
            System.out.println("Apellido: ");
            String apellido = sc.nextLine();
            System.out.println("DNI: ");
            String dni = sc.nextLine();
            System.out.println("Direccion: ");
            String direccion = sc.nextLine();
            System.out.println("Telefono: ");
            String telefono = sc.nextLine();

            personas[indice] = new Persona(nombre, apellido, dni, direccion, telefono);
            System.out.println("Persona guardada correctamente.");
        } else  {
            System.out.println("Error: Array lleno.");
        }
    }

    public  static void mostrarPersonas(Persona[] personas) {
        System.out.println("---Lista de personas---");
        boolean existe = false;
        for (Persona p : personas) {
            if (p != null) {
                System.out.println(p.toString());
                existe = true;
            }
        }
        if (!existe) {
            System.out.println("No hay personas registradas.");
        }
    }
}
