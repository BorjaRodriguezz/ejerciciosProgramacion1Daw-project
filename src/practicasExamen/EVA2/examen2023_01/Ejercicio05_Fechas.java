package practicasExamen.EVA2.examen2023_01;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class Ejercicio05_Fechas {

    public static void main(String[] args) {
        try {
            // 1. Convertir el texto a java.util.Date
            String fechaTexto = "2023-02-09 10.30.27";
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH.mm.ss");
            Date fechaOriginal = sdf.parse(fechaTexto);

            // 2. Restarle dos semanas con Calendar
            Calendar calendario = Calendar.getInstance();
            calendario.setTime(fechaOriginal);
            calendario.add(Calendar.WEEK_OF_YEAR, -2); // Restamos 2 semanas
            Date fechaMenosDosSemanas = calendario.getTime();

            System.out.println("Fecha original: " + sdf.format(fechaOriginal));
            System.out.println("Fecha menos dos semanas: " + sdf.format(fechaMenosDosSemanas));

            // 3. Crear la misma fecha usando la función set() de Calendar
            Calendar calSet = Calendar.getInstance();
            // OJO: En Calendar, los meses empiezan en 0 (Enero=0, Febrero=1...)
            calSet.set(2023, Calendar.JANUARY, 26, 10, 30, 27);

            // 4. Calcular diferencia de horas entre Galápagos y Lisboa
            TimeZone tzGalapagos = TimeZone.getTimeZone("Pacific/Galapagos");
            TimeZone tzLisboa = TimeZone.getTimeZone("Europe/Lisbon");

            // Obtenemos el desfase de cada zona respecto al meridiano 0 (UTC) en milisegundos
            int offsetGalapagos = tzGalapagos.getRawOffset();
            int offsetLisboa = tzLisboa.getRawOffset();

            // Calculamos la diferencia y la pasamos de milisegundos a horas
            int diferenciaMilisegundos = Math.abs(offsetLisboa - offsetGalapagos);
            int diferenciaHoras = diferenciaMilisegundos / (1000 * 60 * 60);

            System.out.println("\nDiferencia horaria entre Galápagos y Lisboa: " + diferenciaHoras + " horas.");

        } catch (Exception e) {
            System.out.println("Error al procesar las fechas.");
        }
    }
}
