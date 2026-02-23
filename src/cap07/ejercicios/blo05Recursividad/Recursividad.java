package cap07.ejercicios.blo05Recursividad;

public class Recursividad {

    public static int fibonacci(int n) {
        // 1. Casos Base: evitan que esto siga para siempre hacía números negativos
        if (n <= 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        }

        // 2. Caso Recursivo: sumamos los dos anteriores
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static int calcularPotencia(int base, int exponente) {
        // 1. Caso Base: cuando el exponente llega a 0, devolvemos 1
        if (exponente == 0) {
            return 1;
        }

        // 2. Caso Recursivo: multiplicamos la base y restamos 1 al exponente
        return base * calcularPotencia(base, exponente - 1);
    }

    public static void cuentaRegresiva(int n) {
        // 1. Caso Base: paramos la ejecución si n es menor que 1
        if (n < 1) {
            System.out.println("¡Despegue!");
            return;
        }

        // 2. Imprimimos el número actual
        System.out.println(n);

        // 3. Caso Recursivo: llamamos de nuevo pero con n - 1
        cuentaRegresiva(n - 1);
    }
}
