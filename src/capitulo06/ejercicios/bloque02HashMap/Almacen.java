package capitulo06.ejercicios.bloque02HashMap;

import java.util.HashMap;
import java.util.Scanner;

public class Almacen {
    static HashMap<String, Articulo> almacen = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    static void main(String[] args) {

        int opcion;
        do {
            MenuAlmacen();
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    MostrarAlmacen();
                    break;
                case 2:
                    CrearArticulo();
                    break;
                case 3:
                    EliminarArticulo();
                    break;
                case 4:
                    ActualizarArticulo();
                    break;
                default:
                    System.out.println("Valor inválido.");
            }
        } while (opcion != 0);
        System.out.println("Saliendo...");
    }

    public static void MenuAlmacen(){
        System.out.println("""
                ***MENU ALMACEN***\
                
                1. Lista de artículos\
                
                2. Crear nuevo artículo\
                
                3. Eliminar artículo\
                
                4. Actualizarr artículo\
                
                0. Salir\
                
                Seleccione una opción:\s""");
    }

    public static void MostrarAlmacen(){
        // Recorremos el HashMap.
        if (almacen.isEmpty()){
            System.out.println("El almacen está vacío.");
        } else {
            for (Articulo a : almacen.values()){
                System.out.println(a);
            }
        }
    }

    public static void CrearArticulo(){
        System.out.println("Introduce código de barras: ");
        String codigoBarras = sc.nextLine();
        System.out.println("Introduce estante: ");
        int estante = sc.nextInt();
        System.out.println("Introduce stock: ");
        int stock = sc.nextInt();

        // .put añade o sobreescribe si la llave ya existe.
        almacen.put(codigoBarras, new Articulo(codigoBarras, estante, stock));
        System.out.println("Artículo creado.");
    }

    public static void EliminarArticulo(){
        System.out.println("Código del artículo para borrar: ");
        String codigoBarras = sc.nextLine();
        if (almacen.containsKey(codigoBarras)){
            almacen.remove(codigoBarras);
        } else {
            System.out.println("El código no existe.");
        }
    }

    public static void ActualizarArticulo(){
        System.out.println("Código del artículo para actualizar: ");
        String codigoBarras = sc.nextLine();
        if (almacen.containsKey(codigoBarras)){
            System.out.println("Nuevo estante: ");
            int estante = sc.nextInt();
            System.out.println("Nuevo stock: ");
            int stock = sc.nextInt();

            // Obtenemos el objeto y modificamos sus atributos.
            Articulo a = almacen.get(codigoBarras);
            a.setEstante(estante);
            a.setStock(stock);
            almacen.put(codigoBarras, a);
            System.out.println("Artículo actualizado.");
        } else {
            System.out.println("Artículo no encontrado.");
        }
    }
}
