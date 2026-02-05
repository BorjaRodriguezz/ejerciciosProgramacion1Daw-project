package capitulo06.ejercicios.bloque01.ejercicio01;

import java.util.*;

public class Ejercicio02 {
    static Scanner sc = new Scanner(System.in);
    static List<String> lista = new ArrayList<>();
    static List<String> portapapeles = new ArrayList<>();

    static void main(String[] args) {
        int opcion;

        do {
            Menu();

            opcion = sc.nextInt();
            sc.nextLine(); // Limpia el scanner

            switch (opcion) {
                case 1:
                    AgregarLinea();
                    break;
                case 2:
                    InsertarLinea();
                    break;
                case 3:
                    editarLinea();
                    break;
                case 4:
                    borrarLinea();
                    break;
                case 5:
                    cortarLineas();
                    break;
                case 6:
                    pegarLineas();
                    break;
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
        // Este menú ha sido realizado igual que el del ejercicio 1 pero he probado la recomendación que me da la IDE para que esté mejor.
        System.out.println("""
                        --- MENÚ PRINCIPAL ---\
                        
                        0- Abandonar el programa.\
                        
                        1- Agregar una línea de texto.\
                        
                        2- Insertar una línea en cualquier posición del texto.\
                        
                        3- Editar una línea.\
                        
                        4- Borrar una línea.\
                        
                        5- Cortar un conjunto de líneas.\
                        
                        6- Pegar un conjunto de líneas cortadas en una determinada posición.\
                        
                        7- Imprimir fichero."""
                );
    }

    public static void AgregarLinea(){
        System.out.println("Introduce texto: ");
        String texto = sc.nextLine();
        Ejercicio02.lista.add(texto);
    }

    public static void InsertarLinea(){
        System.out.println("Número de línea para insertar texto nuevo: ");
        int num = Integer.parseInt(sc.nextLine());
        System.out.println("Introduce texto: ");
        String texto = sc.nextLine();
        Ejercicio02.lista.add(num, texto);
    }

    public static void editarLinea() {
        System.out.print("Número de línea a editar: ");
        int indice = Integer.parseInt(sc.nextLine());

        if (indice >= 0 && indice < lista.size()) {
            System.out.println("Contenido actual: " + lista.get(indice));
            System.out.print("Nuevo contenido: ");
            String nuevoTexto = sc.nextLine();
            lista.set(indice, nuevoTexto); // set reemplaza el valor
        } else {
            System.out.println("Línea no encontrada.");
        }
    }

    public static void borrarLinea() {
        System.out.print("Número de línea a borrar: ");
        int indice = Integer.parseInt(sc.nextLine());
        if (indice >= 0 && indice < lista.size()) {
            lista.remove(indice);
            System.out.println("Línea eliminada.");
        } else {
            System.out.println("Índice inválido.");
        }
    }

    public static void cortarLineas() {
        System.out.print("Línea inicial: ");
        int inicio = Integer.parseInt(sc.nextLine());
        System.out.print("Línea final: ");
        int fin = Integer.parseInt(sc.nextLine());

        if (inicio >= 0 && fin < lista.size() && inicio <= fin) {
            portapapeles.clear(); // Limpiamos lo que había de antes

            // Extraemos a una sublista y la pasamos al portapapeles
            for (int i = inicio; i <= fin; i++) {
                portapapeles.add(lista.get(inicio)); // Siempre inicio porque al borrar se desplazan
                lista.remove(inicio);
            }
            System.out.println("Líneas cortadas al portapapeles.");
        } else {
            System.out.println("Rango de líneas incorrecto.");
        }
    }

    public static void pegarLineas() {
        if (portapapeles.isEmpty()) {
            System.out.println("El portapapeles está vacío.");
            return;
        }
        System.out.print("Posición donde pegar: ");
        int pos = Integer.parseInt(sc.nextLine());

        if (pos >= 0 && pos <= lista.size()) {
            lista.addAll(pos, portapapeles);
            System.out.println("Líneas pegadas correctamente.");
        } else {
            System.out.println("Posición inválida.");
        }
    }
}
