package examenes.examen20251212.ej03_Torneo;

import java.util.Iterator;

public class Torneo {
	private Jugador jugador[];
	private int numRondas;
	private String name;
	
	// Constructor
	public Torneo(String nameTorneo) {
		this.jugador = new Jugador[8];
		this.numRondas = 5;
		
		for (int i = 0; i < jugador.length; i++) {
			this.jugador[i] = new Jugador("Jugador" + i);
		}
	}
	
}
