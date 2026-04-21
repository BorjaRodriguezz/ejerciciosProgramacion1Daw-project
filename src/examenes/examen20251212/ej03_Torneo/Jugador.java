package examenes.examen20251212.ej03_Torneo;

import practicasExamen.utils;

public class Jugador {
	private String name;
	private int lvl;
	private int puntosObtenidos;
	private int wins;
	private int derrotas;
	
	// Constructor
	public Jugador(String name) {
		this.name = name;
		this.lvl = utils.obtenerNumeroAzar(1, 100);
		this.puntosObtenidos = puntosObtenidos;
		this.wins = wins;
		this.derrotas = derrotas;
	}
	
	// Getter y Setter
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getLvl() {
		return lvl;
	}
	public void setLvl(int lvl) {
		this.lvl = lvl;
	}
	public int getPuntosObtenidos() {
		return puntosObtenidos;
	}
	public void setPuntosObtenidos(int puntosObtenidos) {
		this.puntosObtenidos = puntosObtenidos;
	}
	public int getWins() {
		return wins;
	}
	public void setWins(int wins) {
		this.wins = wins;
	}
	public int getDerrotas() {
		return derrotas;
	}
	public void setDerrotas(int derrotas) {
		this.derrotas = derrotas;
	}
	
	// To String
	@Override
	public String toString() {
		return "Jugador [name=" + name + ", lvl=" + lvl + ", puntosObtenidos=" + puntosObtenidos + 
				", wins=" + wins + ", derrotas=" + derrotas + "]";
	}
	
	
}
