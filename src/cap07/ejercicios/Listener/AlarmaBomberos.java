package cap07.ejercicios.Listener;

public class AlarmaBomberos implements TemperaturaListener{

    @Override
    public void onTemperaturaPeligrosa(EventoTemperatura evento) {
        System.out.println("[Sistema de Bomberos] ¡Llamando a emergencias! Temperatura crítica: "
                + evento.getTemperaturaActual() + "ºC");
    }
}
