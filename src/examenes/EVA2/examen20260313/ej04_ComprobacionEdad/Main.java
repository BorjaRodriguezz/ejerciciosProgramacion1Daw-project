package examenes.EVA2.examen20260313.ej04_ComprobacionEdad;

import javax.swing.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;
import java.util.TimeZone;

public class Main {

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String fechaNac = JOptionPane.showInputDialog(null,
                "Introduce una fecha con formato: dd/mm/yyyy\n" +
                        "Ejemplo: 25/12/2023");

        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        try{
            Date fecha = formato.parse(fechaNac);

            Calendar fechaCalendar = Calendar.getInstance();
            fechaCalendar.setTime(fecha);

            TimeZone tz = TimeZone.getTimeZone("Europe/Madrid");
            Calendar calMadrid = Calendar.getInstance(tz);
            long fechaNacActual = fechaCalendar.getTimeInMillis();
            long milisMadrid = calMadrid.getTimeInMillis();
            long diferencia = milisMadrid-fechaNacActual;


        } catch (Exception e) {
            // Esto se ejecuta si el usuario escribe mal la fecha
            JOptionPane.showMessageDialog(null, "Error: El formato de fecha no es correcto.");
            System.out.println("Error al procesar la fecha: " + e.getMessage());
        }
    }
}
