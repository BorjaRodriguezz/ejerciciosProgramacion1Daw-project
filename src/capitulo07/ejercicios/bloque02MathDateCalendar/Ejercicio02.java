package capitulo07.ejercicios.bloque02MathDateCalendar;

public class Ejercicio02 {

    public static void main(String[] args) {

        // CONFIGURACIÓN INICIAL
        double precision = 0.00001; // La precisión que nos piden
        double suma = 0.0;          // Aquí iremos acumulando (1 - 1/3 + 1/5...)
        double denominador = 1.0;
        boolean restar = false;

        // Variable auxiliar para guardar el valor de Pi que vamos calculando
        double piCalculado = 0.0;

        // Contador visual (opcional, para ver cuántos pasos da)
        int pasos = 0;

        System.out.println("Calculando Pi con serie infinita (Leibniz)...");

        // BUCLE DE CÁLCULO
        // La condición es: Mientras el error (diferencia) sea grande, sigue trabajando.
        // Math.abs es el valor absoluto (distancia positiva).
        while (Math.abs(piCalculado - Math.PI) > precision) {

            // Si 'restar' es verdadero, restamos. Si no, sumamos.
            if (restar) {
                suma = suma - (1.0 / denominador);
            } else {
                suma = suma + (1.0 / denominador);
            }

            // Actualizamos nuestro Pi actual: La fórmula es 4 * la suma
            piCalculado = 4 * suma;

            // PREPARAR SIGUIENTE VUELTA:
            // 1. El interruptor cambia (si era true pasa a false, y viceversa)
            restar = !restar;

            // 2. El denominador aumenta en 2 (de 1 a 3, de 3 a 5, etc.)
            denominador = denominador + 2;

            pasos++;
        }

        // RESULTADO
        System.out.println("--- CÁLCULO TERMINADO ---");
        System.out.println("Pasos necesarios: " + pasos);
        System.out.println("Pi aproximado: " + piCalculado);
        System.out.println("Pi real (Java):" + Math.PI);
        System.out.println("Diferencia:    " + Math.abs(piCalculado - Math.PI));
    }
}
