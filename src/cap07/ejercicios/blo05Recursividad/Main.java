package cap07.ejercicios.blo05Recursividad;

public class Main {

    public static void main(String[] args) {
        System.out.println("--- PRUEBA FIBONACCI ---");
        // Debería imprimir 8 (la secuencia es: 0, 1, 1, 2, 3, 5, 8)
        System.out.println("El Fibonacci en la posición 6 es: " + Recursividad.fibonacci(6));

        System.out.println("\n--- PRUEBA POTENCIA ---");
        // Debería imprimir 8 (2 * 2 * 2)
        System.out.println("2 elevado a 3 es: " + Recursividad.calcularPotencia(2, 3));

        System.out.println("\n--- PRUEBA CUENTA REGRESIVA ---");
        Recursividad.cuentaRegresiva(5);
    }
}
