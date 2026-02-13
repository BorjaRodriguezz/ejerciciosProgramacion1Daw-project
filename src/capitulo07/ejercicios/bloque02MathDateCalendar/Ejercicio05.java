package capitulo07.ejercicios.bloque02MathDateCalendar;

import java.util.Calendar;
import java.util.TimeZone;

public class Ejercicio05 {
    public static void main(String[] args) {

        // Configurar las zonas horarias antiguas
        TimeZone timeZoneRoma = TimeZone.getTimeZone("Europe/Rome");
        TimeZone timeZoneDC = TimeZone.getTimeZone("America/New_York");

        // Crear instancias de Calendar para cada zona
        Calendar calRoma = Calendar.getInstance(timeZoneRoma);
        Calendar calDC = Calendar.getInstance(timeZoneDC);

        // Imprimir horas (Hay que sacar campo a campo)
        System.out.println("--- RELOJ MUNDIAL (Calendar) ---");

        System.out.printf("Hora en Roma:       %02d:%02d\n",
                calRoma.get(Calendar.HOUR_OF_DAY), calRoma.get(Calendar.MINUTE));

        System.out.printf("Hora en Washington: %02d:%02d\n",
                calDC.get(Calendar.HOUR_OF_DAY), calDC.get(Calendar.MINUTE));

        // 4. Calcular la diferencia
        // La forma más fiable en Calendar es convertir todo a milisegundos y restar
        long milisRoma = calRoma.getTimeInMillis();

        // OJO: Calendar.getTimeInMillis() devuelve el tiempo UTC (universal).
        // Para sacar la diferencia "visual" de horas locales (offset), necesitamos
        // obtener el "Offset" (desplazamiento) de cada zona respecto a UTC.

        int offsetRoma = timeZoneRoma.getOffset(calRoma.getTimeInMillis());
        int offsetDC = timeZoneDC.getOffset(calDC.getTimeInMillis());

        // La diferencia es la resta de sus desplazamientos (offsets)
        long diferenciaMilis = offsetRoma - offsetDC;

        // Convertimos milisegundos a horas: (ms / 1000 segs / 60 mins / 60 horas)
        long diferenciaHoras = diferenciaMilis / (1000 * 60 * 60);

        System.out.println("\nDiferencia horaria: " + diferenciaHoras + " horas.");
    }
}
