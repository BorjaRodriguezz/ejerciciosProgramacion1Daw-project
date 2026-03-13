package examenes.EVA2.examen20260313.ej03_ContadorDias;

import javax.swing.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Main {

    public static void main(String[] args) {

        String fechaIni = JOptionPane.showInputDialog(null,
                "Introduce una fecha con formato: dd/mm/yyyy\n" +
                        "Ejemplo: 25/12/2023");
        String fechaFin = JOptionPane.showInputDialog(null,
                "Introduce una fecha con formato: dd/mm/yyyy\n" +
                        "Ejemplo: 25/12/2023");

        // Definimos el patrón que debe entender el programa
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        try {
            Date fecha1 = formato.parse(fechaIni);
            Date fecha2 = formato.parse(fechaFin);

            // CREACIÓN DEL CALENDAR (Date -> Calendar)
            Calendar fechaCalendar1 = Calendar.getInstance();
            fechaCalendar1.setTime(fecha1);
            Calendar fechaCalendar2 = Calendar.getInstance();
            fechaCalendar2.setTime(fecha2);
            fechaCalendar2.add(Calendar.DAY_OF_YEAR, 1);

            System.out.println("Fechas comprendidas entre ambas:");
            int contador = 0;
            while (fechaCalendar1.before(fechaCalendar2)) {
                System.out.println(formato.format(fechaCalendar1.getTime()));
                fechaCalendar1.add(Calendar.DAY_OF_MONTH, 1);
                contador++;
            }
            System.out.println("Número total de días mostrados: " + contador);
        } catch (Exception e) {
            // Esto se ejecuta si el usuario escribe mal la fecha
            JOptionPane.showMessageDialog(null, "Error: El formato de fecha no es correcto.");
            System.out.println("Error al procesar la fecha: " + e.getMessage());
        }
    }
}
