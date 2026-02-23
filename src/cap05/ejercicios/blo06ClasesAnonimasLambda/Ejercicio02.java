package cap05.ejercicios.blo06ClasesAnonimasLambda;

public class Ejercicio02 {

    interface Operacion {
        int ejecutar(int a, int b);
    }

    public static class Multiplicacion implements Operacion {
        @Override
        public int ejecutar(int a, int b) {
            return a * b;
        }
    }

    public static void main(String[] args) {
        Operacion mult = new Multiplicacion();
        System.out.println("Multiplicación: " + mult.ejecutar(5,4));

        Operacion div = (a, b) -> a/b;
        System.out.println("División: " + div.ejecutar(20,4));
    }
}
