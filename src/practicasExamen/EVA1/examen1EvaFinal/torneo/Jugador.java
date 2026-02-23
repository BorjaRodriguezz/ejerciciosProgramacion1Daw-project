package practicasExamen.EVA1.examen1EvaFinal.torneo;

public class Jugador {
    private String nombre;
    private int nivel;
    private int puntosObtenidos; // Puntos en la ronda actual
    private int victorias;
    private int derrotas;

    public Jugador(String nombre, int nivel) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.victorias = 0;
        this.derrotas = 0;
    }

    // Getters y Setters necesarios
    public String getNombre() { return nombre; }

    public int getNivel() { return nivel; }

    public int getPuntosObtenidos() { return puntosObtenidos; }
    public void setPuntosObtenidos(int puntosObtenidos) { this.puntosObtenidos = puntosObtenidos; }

    public int getVictorias() { return victorias; }
    public void sumarVictoria() { this.victorias++; }

    public int getDerrotas() { return derrotas; }
    public void sumarDerrota() { this.derrotas++; }

    @Override
    public String toString() {
        return nombre + " | Nivel: " + nivel + " | Victorias: " + victorias + " | Derrotas: " + derrotas;
    }
}