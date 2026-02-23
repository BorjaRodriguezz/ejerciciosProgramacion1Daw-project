package cap05.ejercicios.blo06ClasesAnonimasLambda;

public class Ejercicio09 {
    public interface Calculadora {
        int operar(int a, int b);
    }

    public static void procesar(int a, int b, Calculadora calc) {
        int resultado = calc.operar(a, b);
        System.out.println("Resultado: " + resultado);
    }

    static void main(String[] args) {
        procesar(1, 2, (a, b) -> a + b);
        procesar(3, 4, (a, b) -> a - b);
        procesar(2, 3, (a, b) -> a * b);

        Calculadora sumar = (a, b) -> a + b;
        Calculadora restar = (a, b) -> a - b;
        Calculadora multiplicar = (a, b) -> a * b;

        procesar(3, 4, sumar);
        procesar(2, 3, restar);
        procesar(2, 3, multiplicar);
    }
}
