package cap07.ejercicios.Listener;

public interface TemperaturaListener {

    // Esta función recibirá el paquete de información (el evento)
    void onTemperaturaPeligrosa(EventoTemperatura evento);
}
