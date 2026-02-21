package capitulo07.ejercicios.bloque02MathDateCalendar;

public class Ejercicio01 {

    public static void main(String[] args) {

        // Definición de variables iniciales

        double x = 0.5;           // Punto de partida (estimación inicial)
        double precision = 0.001; // El margen de error permitido

        // Bucle: Se repite mientras la diferencia entre las funciones sea mayor a 0.001

        while (Math.abs(Math.sqrt(x) + Math.log(x)) > precision) {

            // Calcular el valor de la función f(x) en el punto actual
            // f(x) = sqrt(x) + ln(x)
            double fx = Math.sqrt(x) + Math.log(x);

            // Calcular la derivada f'(x) en el punto actual
            // f'(x) = 1/(2*sqrt(x)) + 1/x
            double derivada = (1.0 / (2.0 * Math.sqrt(x))) + (1.0 / x);

            // Mejorar la x
            // x_nuevo = x_actual - (f(x) / f'(x))
            x = x - (fx / derivada);
        }

        // Una vez tenemos la x precisa, calculamos la y
        // y = sqrt(x)
        double y = Math.sqrt(x);

        // Mostrar resultado
        System.out.println("El punto de corte (x, y) es:");
        System.out.println("(" + x + " , " + y + ")");
    }
}
