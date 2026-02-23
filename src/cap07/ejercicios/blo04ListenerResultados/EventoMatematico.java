package cap07.ejercicios.blo04ListenerResultados;

public class EventoMatematico {

    private String tipoError;
    private String mensaje;

    public EventoMatematico(String tipoError, String mensaje) {
        this.tipoError = tipoError;
        this.mensaje = mensaje;
    }

    public String getTipoError() {
        return tipoError;
    }

    public String getMensaje() {
        return mensaje;
    }
}
