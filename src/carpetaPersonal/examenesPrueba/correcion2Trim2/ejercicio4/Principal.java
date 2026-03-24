package carpetaPersonal.examenesPrueba.correcion2Trim2.ejercicio4;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		System.out.println("Dame tu fecha de nacimiento: ");
		String str = sc.nextLine();
		
		try {
			
			Date fechaNacimiento = sdf.parse(str);
			
			ComprobadorEdad comp = new ComprobadorEdad() {
				@Override
				public void comprobar(Date fechaNacimiento) throws EdadInvalidaException {
					Date actual = new Date();
					
					int anios = (int) ((actual.getTime() - fechaNacimiento.getTime()) 
							/ 1000 / 60 / 60 / 24 /365.25);
					
					if (anios < 18) {
						throw new EdadInvalidaException();
					}
				}
			};
			
			comp.comprobar(fechaNacimiento);
			System.out.println("Mayor de edad");
		
		} catch (ParseException e) {
			e.printStackTrace();
		} catch (EdadInvalidaException e) {
			System.out.println("MENOR de edad");
		}
	}

}










