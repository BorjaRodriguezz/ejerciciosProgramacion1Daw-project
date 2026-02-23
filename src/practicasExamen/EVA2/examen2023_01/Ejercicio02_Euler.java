package practicasExamen.EVA2.examen2023_01;

public class Ejercicio02_Euler {

    // Función auxiliar para calcular el factorial (n!)
    public static double calcularFactorial(int n) {
        if (n == 0 || n == 1) return 1; // El factorial de 0 y 1 es 1
        double factorial = 1;
        for (int i = 2; i <= n; i++) {
            factorial *= i;
        }
        return factorial;
    }

    public static void main(String[] args) {
        double euler = 0.0;
        int iteraciones = 15; // Con 15 términos nos acercamos muchísimo al valor real

        // Bucle que aplica la fórmula: 1 / factorial(i)
        for (int i = 0; i < iteraciones; i++) {
            euler += 1.0 / calcularFactorial(i);
        }

        System.out.println("Número Euler calculado: " + euler);
    }
}
