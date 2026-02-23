package practicasExamen.EVA2.examen2025_01.ejC_ManejoFechas;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class GestorFechas {

    // Función para calcular los días hasta el 31/12/2025 [cite: 138]
    public static long diasHastaFinDeAno(Date fecha) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date finDeAno = sdf.parse("31/12/2025");

        // Calculamos la diferencia en milisegundos y la convertimos a días
        long diferenciaMillis = finDeAno.getTime() - fecha.getTime();
        return diferenciaMillis / (1000 * 60 * 60 * 24);
    }

    // Función para buscar el 1 de enero o 25 de diciembre más cercano [cite: 139]
    public static Date proximaFechaImportante(Date fecha) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        // Extraemos el año actual de la fecha introducida
        SimpleDateFormat yearFormat = new SimpleDateFormat("yyyy");
        String anio = yearFormat.format(fecha);

        Date navidadEsteAno = sdf.parse("25/12/" + anio);
        Date anoNuevoProximo = sdf.parse("01/01/" + (Integer.parseInt(anio) + 1));

        // Comparamos cuál está más cerca en el tiempo
        long diffNavidad = navidadEsteAno.getTime() - fecha.getTime();
        long diffAnoNuevo = anoNuevoProximo.getTime() - fecha.getTime();

        // Si la Navidad ya pasó, la diferencia será negativa, así que forzamos Año Nuevo
        if (diffNavidad < 0) {
            return anoNuevoProximo;
        }

        return (diffNavidad < diffAnoNuevo) ? navidadEsteAno : anoNuevoProximo;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Formato con precisión hasta segundos
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        System.out.println("Introduce una fecha (ej: 15/05/2025 14:30:00): ");
        String fechaTexto = scanner.nextLine();

        try {
            Date fechaUsuario = sdf.parse(fechaTexto);
            System.out.println("Días hasta fin de 2025: " + diasHastaFinDeAno(fechaUsuario));
            System.out.println("Próxima fecha importante: " + proximaFechaImportante(fechaUsuario));
        } catch (ParseException e) {
            System.out.println("Formato de fecha incorrecto.");
        }
        scanner.close();
    }
}
