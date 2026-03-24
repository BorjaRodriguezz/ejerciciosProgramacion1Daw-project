package examenes.EVA2.examen20260320.ejercicio03;

import javax.swing.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class Main {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("========================================\n" +
                "SISTEMA DE PRÉSTAMOS - BIBLIOTECA\n" +
                "========================================");


        String fechaPrestamo = JOptionPane.showInputDialog(null,
                "Introduce la fecha de préstamo (dd/MM/yyyy):\n" +
                        "Ejemplo: 25/12/2023");
        System.out.println("Introduce el número de días de préstamo: ");
        int diasPrestamo = sc.nextInt();

        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        try{
            Date fechaInicio = formato.parse(fechaPrestamo);
            Calendar cal = Calendar.getInstance();
            cal.setTime(fechaInicio);
            System.out.println("Calculando fecha de devolución...");

            System.out.println("Fecha de devolución: " + fechaInicio.getTime());
        } catch (Exception e) {
            // Esto se ejecuta si el usuario escribe mal la fecha
            JOptionPane.showMessageDialog(null, "Error: El formato de fecha no es correcto.");
            System.out.println("Error al procesar la fecha: " + e.getMessage());
        }
    }
}
