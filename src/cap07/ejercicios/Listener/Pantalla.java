package cap07.ejercicios.Listener;

public class Pantalla implements TemperaturaListener{

    private String ubicacion;

    public Pantalla(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public void onTemperaturaPeligrosa(EventoTemperatura evento) {
        System.out.println("[Pantalla en " + ubicacion + "] Mostrando aviso visual: "
                + evento.getMensaje() + " (" + evento.getTemperaturaActual() + "ºC)");
    }
}
