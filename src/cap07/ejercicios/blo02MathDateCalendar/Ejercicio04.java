package cap07.ejercicios.blo02MathDateCalendar;

import javax.swing.JOptionPane;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Calendar;
import java.text.ParseException;

public class Ejercicio04 {

    @SuppressWarnings("deprecation")
    public static void main(String[] args) {

        // SOLICITUD DE DATOS
        String fechaTexto = JOptionPane.showInputDialog(null,
                "Introduce una fecha con formato: dd/mm/yyyy hh:mm:ss\n" +
                        "Ejemplo: 25/12/2023 18:30:00");

        // Definimos el patrón que debe entender el programa
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        try {
            // CONVERSIÓN (String -> Date)
            Date fechaDate = formato.parse(fechaTexto);

            // CREACIÓN DEL CALENDAR (Date -> Calendar)
            Calendar fechaCalendar = Calendar.getInstance();
            fechaCalendar.setTime(fechaDate); // "Volcamos" la información del Date al Calendar

            // IMPRIMIR CAMPOS (Comparativa Date vs Calendar)
            System.out.println("--- COMPARATIVA DE CAMPOS ---");

            // AÑO
            // Nota: Date.getYear() devuelve el año actual MENOS 1900. Por eso sumamos 1900.
            System.out.println("Año (Date):     " + (fechaDate.getYear() + 1900));
            System.out.println("Año (Calendar): " + fechaCalendar.get(Calendar.YEAR));
            System.out.println("-----------------");

            // MES
            System.out.println("Mes (Date):     " + (fechaDate.getMonth() + 1)); // Se suma 1 porque enero lo detecta
                                                                                 // como 0.
            System.out.println("Mes (Calendar): " + (fechaCalendar.get(Calendar.MONTH) + 1));
            System.out.println("-----------------");

            // DÍA
            System.out.println("Día (Date):     " + fechaDate.getDate());
            System.out.println("Día (Calendar): " + fechaCalendar.get(Calendar.DAY_OF_MONTH));
            System.out.println("-----------------");

            // HORA
            System.out.println("Hora (Date):     " + fechaDate.getHours());
            System.out.println("Hora (Calendar): " + fechaCalendar.get(Calendar.HOUR_OF_DAY)); // Usamos HOUR_OF_DAY
                                                                                               // para formato 24h
            System.out.println("-----------------");

            // MINUTO
            System.out.println("Minuto (Date):     " + fechaDate.getMinutes());
            System.out.println("Minuto (Calendar): " + fechaCalendar.get(Calendar.MINUTE));
            System.out.println("-----------------");

            // SEGUNDO
            System.out.println("Segundo (Date):     " + fechaDate.getSeconds());
            System.out.println("Segundo (Calendar): " + fechaCalendar.get(Calendar.SECOND));
            System.out.println("-----------------");

            // OPERACIONES CON CALENDAR (Suma y Resta)
            // El objeto Calendar se va modificando en cada paso. Es acumulativo.

            System.out.println("\n--- OPERACIONES MATEMÁTICAS CON LA FECHA ---");
            System.out.println("Fecha Original: " + formato.format(fechaCalendar.getTime()));

            // Sumar 3 días
            fechaCalendar.add(Calendar.DAY_OF_YEAR, 3);
            System.out.println("+ 3 días:    " + formato.format(fechaCalendar.getTime()));

            // Restar 2 semana
            fechaCalendar.add(Calendar.WEEK_OF_YEAR, -2);
            System.out.println("- 2 semanas: " + formato.format(fechaCalendar.getTime()));

            // Sumar 300 días
            fechaCalendar.add(Calendar.DAY_OF_YEAR, 300);
            System.out.println("+ 300 días:  " + formato.format(fechaCalendar.getTime()));

            // Sumar 4 años
            fechaCalendar.add(Calendar.YEAR, 4);
            System.out.println("+ 4 años:    " + formato.format(fechaCalendar.getTime()));

        } catch (ParseException e) {
            // Esto se ejecuta si el usuario escribe mal la fecha
            JOptionPane.showMessageDialog(null, "Error: El formato de fecha no es correcto.");
            System.out.println("Error al procesar la fecha: " + e.getMessage());
        }
    }
}
