package examenes.EVA2.examen20260224.ejercicio4;

import javax.swing.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Main {

    static void main(String[] args) {

        System.out.println("===== SISTEMA DE RESERVAS DE HOTEL =====\n");
        System.out.println("Introduce la fecha de entrada (dd/MM/yyyy HH:mm)");
        String fecha1 = "15/03/2026 14:00";
        System.out.println("Introduce la fecha de salida (dd/MM/yyyy HH:mm)");
        String fecha2 = "18/03/2026 11:30";

        // Definimos el patrón que debe entender el programa
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm");


        try {
            // a) Convierte ambas fechas a Date usando SimpleDateFormat.
            Date f1 = formato.parse(fecha1);
            Date f2 = formato.parse(fecha2);

            Calendar fechaCalendar = Calendar.getInstance();
            fechaCalendar.setTime(f1);
            fechaCalendar.setTime(f2);

            System.out.println("""
                    Fecha de entrada convertida correctamente.
                    Fecha de salida convertida correctamente.
                    """);

            // b. Valida que la fecha de salida sea posterior a la de entrada. Si no lo es, lanzar una excepción
            //personalizada FechaReservaInvalidaException.
            validaFechas(f1, f2);

            // c) Calcula:
            //• Número total de días completos de estancia.
            System.out.println("CÁLCULO DE ESTANCIA");
            long d1 = Math.abs(f2.getTime() - f1.getTime());
            long d2 = d1 / (1000 * 60 * 60 * 24);
            System.out.println("Días completos de estancia: " + d2 + " días");
            //• Número total de horas totales de estancia.
            calculaHoras(f1, f2);

            // d) Crea una función:
            //public static Date calcularCheckOut(Date fechaEntrada, int dias)
            //Que use Calendar para sumar días.
            long dias = d2 + 1;
            System.out.println("CÁLCULO DE CHECK-OUT");
            calcularCheckOut(f1, dias);
            System.out.println("Fecha de check-out calculada correctamente.");

            // d) Muestra las fechas formateadas nuevamente con: “EEEE, dd 'de' MMMM 'de' yyyy HH:mm”
            System.out.println("FECHAS FORMATEADAS\n" + "Entrada:\n" + formato.format(f1.getTime()));
            System.out.println("Salida:\n" + formato.format(f2.getTime()));
            System.out.println("Check-out calculado:\n" + formato.format(calcularCheckOut(f1, dias)));

        }catch (Exception e){
            JOptionPane.showMessageDialog(null, "Error al ingresar los datos");
        }


    }

    public static void validaFechas(Date f1, Date f2) {
        System.out.println("Validando fechas...");

        if (f1.before(f2)){
            System.out.println("Reserva válida.");
        } else {
            System.out.println("Reserva inválida");
        }
    }

    public static void calculaHoras (Date f1, Date f2) {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        Calendar fechaCalendar = Calendar.getInstance();
        fechaCalendar.setTime(f1);
        fechaCalendar.setTime(f2);

        System.out.println("CÁLCULO DE ESTANCIA");
        long d1 = Math.abs(f2.getTime() - f1.getTime());
        long d2 = d1 / (1000 * 60 * 60 * 24);
        System.out.println("Días completos de estancia: " + d2 + " días");
        long diferenciaMilisegundos = Math.abs(f2.getTime() - f1.getTime());
        long diferenciaHoras = diferenciaMilisegundos / (1000 * 60 * 60);
        System.out.println("Horas totales de estancia: " + diferenciaHoras + " horas");
    }

    public static Date calcularCheckOut(Date fechaEntrada, long dias){
        Calendar fechaCalendar = Calendar.getInstance();
        fechaCalendar.setTime(fechaEntrada);

        fechaCalendar.add(Calendar.DAY_OF_YEAR, (int) dias);
        return fechaCalendar.getTime();
    }
}
