package capitulo05.ejercicios.bloque06;

public class Ejercicio08 {

    interface Calculadora {
        int operar(int a, int b);
    }

    static void main(String[] args) {

        Calculadora sumar = (a, b) -> a + b;
        Calculadora restar = (a, b) -> a - b;
        Calculadora multiplicar = (a, b) -> a * b;

        System.out.println(sumar.operar(1, 2));
        System.out.println(restar.operar(1, 2));
        System.out.println(multiplicar.operar(4, 2));
    }
}
