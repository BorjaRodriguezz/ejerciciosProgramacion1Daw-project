package practicasExamen.EVA2.examen2023_02.ejBHashMapCromos;

import java.util.HashMap;
import java.util.Scanner;

public class MenuCromos {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Creamos el HashMap parametrizado con la ID (Integer) y el objeto Cromo
        HashMap<Integer, CromoBaloncesto> album = new HashMap<>();

        // Introducimos 3 cromos iniciales
        album.put(1, new CromoBaloncesto(1, "Michael Jordan", 30, 6));
        album.put(2, new CromoBaloncesto(2, "LeBron James", 27, 7));
        album.put(3, new CromoBaloncesto(3, "Magic Johnson", 19, 7));

        int opcion;
        do {
            System.out.println("\n--- MENÚ CROMOS NBA ---");
            System.out.println("1.- Ver todos los cromos");
            System.out.println("2.- Introducir nuevo cromo");
            System.out.println("3.- Eliminar un cromo");
            System.out.println("4.- Jugador con MÁS puntos");
            System.out.println("5.- Modificar cromo");
            System.out.println("6.- Jugador con MENOS rebotes");
            System.out.println("0.- Salir");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar salto de línea

            switch (opcion) {
                case 1: // Ver todos
                    for (CromoBaloncesto cromo : album.values()) {
                        System.out.println(cromo.toString());
                    }
                    break;

                case 2: // Nuevo cromo
                    System.out.print("ID: "); int id = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Nombre: "); String nombre = scanner.nextLine();
                    System.out.print("Puntos: "); int pts = scanner.nextInt();
                    System.out.print("Rebotes: "); int reb = scanner.nextInt();
                    album.put(id, new CromoBaloncesto(id, nombre, pts, reb));
                    System.out.println("Cromo añadido.");
                    break;

                case 3: // Eliminar cromo por ID
                    System.out.print("ID a eliminar: "); int idEliminar = scanner.nextInt();
                    if (album.remove(idEliminar) != null) {
                        System.out.println("Cromo eliminado.");
                    } else {
                        System.out.println("No existe ese ID.");
                    }
                    break;

                case 4: // Máximo de puntos
                    CromoBaloncesto maxPuntos = null;
                    for (CromoBaloncesto c : album.values()) {
                        if (maxPuntos == null || c.getPuntos() > maxPuntos.getPuntos()) {
                            maxPuntos = c;
                        }
                    }
                    if (maxPuntos != null) System.out.println("Máximo anotador: " + maxPuntos.toString());
                    break;

                case 5: // Modificar
                    System.out.print("ID del jugador a modificar: "); int idMod = scanner.nextInt();
                    if (album.containsKey(idMod)) {
                        CromoBaloncesto c = album.get(idMod);
                        System.out.print("Nuevos puntos: "); c.setPuntos(scanner.nextInt());
                        System.out.print("Nuevos rebotes: "); c.setRebotes(scanner.nextInt());
                        System.out.println("Valores actualizados.");
                    } else {
                        System.out.println("No existe ese ID.");
                    }
                    break;

                case 6: // Mínimo de rebotes
                    CromoBaloncesto minRebotes = null;
                    for (CromoBaloncesto c : album.values()) {
                        if (minRebotes == null || c.getRebotes() < minRebotes.getRebotes()) {
                            minRebotes = c;
                        }
                    }
                    if (minRebotes != null) System.out.println("Menos reboteador: " + minRebotes.toString());
                    break;
            }
        } while (opcion != 0);

        scanner.close();
    }
}
