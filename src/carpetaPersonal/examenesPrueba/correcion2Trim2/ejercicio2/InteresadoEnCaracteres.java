package carpetaPersonal.examenesPrueba.correcion2Trim2.ejercicio2;

public class InteresadoEnCaracteres implements AnalizadorListener {

	
	
	public InteresadoEnCaracteres() {
		super();
		Principal.addAnalizadorListener(this);
	}

	@Override
	public void detectadaLetra(AnalizadorEvent e) {
		System.out.println("Soy un interesado y ha llegado una letra: " + e.getCaracter());
	}

	@Override
	public void detectadoDigito(AnalizadorEvent e) {
		System.out.println("Soy un interesado y ha llegado un dígito: " + e.getCaracter());
	}

}
