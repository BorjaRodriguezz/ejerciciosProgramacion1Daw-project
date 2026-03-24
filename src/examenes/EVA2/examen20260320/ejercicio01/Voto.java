package examenes.EVA2.examen20260320.ejercicio01;

public class Voto {

    public String nombreJuez;
    public String nombreParticipante;
    public int puntuacion;

    // Constructor

    public Voto(String nombreJuez, String nombreParticipante, int puntuacion) {
        this.nombreJuez = nombreJuez;
        this.nombreParticipante = nombreParticipante;
        this.puntuacion = puntuacion;
    }

    // Getter y Setter

    public String getNombreJuez() {
        return nombreJuez;
    }

    public void setNombreJuez(String nombreJuez) {
        this.nombreJuez = nombreJuez;
    }

    public String getNombreParticipante() {
        return nombreParticipante;
    }

    public void setNombreParticipante(String nombreParticipante) {
        this.nombreParticipante = nombreParticipante;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    // To String

    @Override
    public String toString() {
        return "Voto{" +
                "Juez: " + nombreJuez + '\'' +
                "| Participante: " + nombreParticipante + '\'' +
                "| Puntuación=" + puntuacion +
                '}';
    }
}
