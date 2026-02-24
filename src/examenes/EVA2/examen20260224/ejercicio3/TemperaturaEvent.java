package examenes.EVA2.examen20260224.ejercicio3;

public class TemperaturaEvent {

    private double temperaturaActual;
    private String mensaje;

    public TemperaturaEvent(double temperaturaActual, String mensaje) {
        this.temperaturaActual = temperaturaActual;
        this.mensaje = mensaje;
    }

    // Getters para que los Listeners puedan leer la información
    public double getTemperaturaActual() {
        return temperaturaActual;
    }

    public String getMensaje() {
        return mensaje;
    }
}
