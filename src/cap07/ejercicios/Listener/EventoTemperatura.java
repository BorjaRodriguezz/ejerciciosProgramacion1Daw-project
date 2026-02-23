package cap07.ejercicios.Listener;

public class EventoTemperatura {

    private double temperaturaActual;
    private String mensaje;

    public EventoTemperatura(double temperaturaActual, String mensaje) {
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
