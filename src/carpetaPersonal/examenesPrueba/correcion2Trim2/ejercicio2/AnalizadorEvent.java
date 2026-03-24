package carpetaPersonal.examenesPrueba.correcion2Trim2.ejercicio2;

public class AnalizadorEvent {

	private char caracter;

	public AnalizadorEvent(char caracter) {
		super();
		this.caracter = caracter;
	}

	public char getCaracter() {
		return caracter;
	}

	public void setCaracter(char caracter) {
		this.caracter = caracter;
	}

	@Override
	public String toString() {
		return "AnalizadorEvent [caracter=" + caracter + "]";
	}
	
	
}
