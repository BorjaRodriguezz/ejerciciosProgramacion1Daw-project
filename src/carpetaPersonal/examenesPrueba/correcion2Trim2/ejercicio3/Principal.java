package carpetaPersonal.examenesPrueba.correcion2Trim2.ejercicio3;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		System.out.println("Dame fecha inicial: ");
		String strFechaInicial = sc.nextLine();
		
		System.out.println("Dame fecha final: ");
		String strFechaFinal = sc.nextLine();
		
		try {
			Date fechaInicial = sdf.parse(strFechaInicial);
			Date fechaFinal = sdf.parse(strFechaFinal);
			
			Calendar calInicial = Calendar.getInstance();
			calInicial.setTime(fechaInicial);
			
			Calendar calFinal = Calendar.getInstance();
			calFinal.setTime(fechaFinal);
			
			int contFechasMostradas =  muestraFechasEnIntervalo(calInicial, calFinal, sdf);
			System.out.println("Contador de fechas: " + contFechasMostradas);
			
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	
	private static int muestraFechasEnIntervalo (Calendar calInicial, Calendar calFinal, 
			SimpleDateFormat sdf) {

		int contFechasMostradas = 0;
		
		do {
			System.out.println("Fecha: " + sdf.format(calInicial.getTime()));
			contFechasMostradas++;
			calInicial.add(Calendar.HOUR, 24);
		} while (calInicial.getTime().before(calFinal.getTime()));
		System.out.println("Fecha: " + sdf.format(calInicial.getTime()));
		contFechasMostradas++;
		
		return contFechasMostradas;
	}
	

}














