package cap05.ejercicios.blo04InstanciasVsStatic.ej01;

public class Main {

    public static void main(String[] args) {
        // 1. Verificamos que empieza en 0
        System.out.println("Inicio: " + Producto.obtenerContador());

        // 2. Creamos instancias
        Producto p1 = new Producto("Leche");
        Producto p2 = new Producto("Pan");
        Producto p3 = new Producto("Huevos");

        // 3. Verificamos el contador. Debería ser 3.
        // Fíjate que accedemos usando el nombre de la CLASE, no del objeto (p1.obtener...)
        System.out.println("Total productos creados: " + Producto.obtenerContador());
    }
}
