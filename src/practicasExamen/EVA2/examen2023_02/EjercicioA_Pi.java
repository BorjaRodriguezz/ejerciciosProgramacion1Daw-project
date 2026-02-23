package practicasExamen.EVA2.examen2023_02;

public class EjercicioA_Pi {

    public static void main(String[] args) {
        double pi = 3.0; // El primer término es 3
        int signo = 1;   // Usaremos esto para alternar entre suma (+1) y resta (-1)

        // Calculamos 8 términos de la serie
        for (int i = 1; i <= 8; i++) {
            // Calculamos el inicio del denominador (2, 4, 6, 8...)
            double d = i * 2;

            // Calculamos la fracción entera: 4 / (d * (d+1) * (d+2))
            double termino = 4.0 / (d * (d + 1) * (d + 2));

            // Sumamos o restamos dependiendo del signo actual
            pi += (signo * termino);

            // Cambiamos el signo para la siguiente vuelta (si era 1 pasa a -1, y viceversa)
            signo *= -1;

            System.out.println("Término " + i + ": Pi aproximado = " + pi);
        }

        System.out.println("Resultado final de Pi: " + pi);
    }
}
