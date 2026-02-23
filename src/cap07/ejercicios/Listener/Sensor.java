package cap07.ejercicios.Listener;

import java.util.ArrayList;
import java.util.List;

public class Sensor {

    // 1. La lista de suscriptores (listeners)
    private List<TemperaturaListener> listeners;
    private double temperatura;

    public Sensor() {
        // Inicializamos la lista vacía al crear el sensor
        this.listeners = new ArrayList<>();
        this.temperatura = 20.0; // Temperatura normal inicial
    }

    // 2. Función para AGREGAR un listener (Suscribirse)
    public void addTemperaturaListener(TemperaturaListener listener) {
        listeners.add(listener);
    }

    // 3. Función para ELIMINAR un listener (Desuscribirse)
    public void removeTemperaturaListener(TemperaturaListener listener) {
        listeners.remove(listener);
    }

    // 4. Función que simula la acción que puede producir el evento
    public void cambiarTemperatura(double nuevaTemperatura) {
        this.temperatura = nuevaTemperatura;
        System.out.println("Sensor: La temperatura ha cambiado a " + temperatura + "ºC.");

        // Si la temperatura pasa de 40 grados, ¡disparamos el evento!
        if (temperatura > 40.0) {
            dispararEventoAlarma();
        }
    }

    // 5. Función privado para notificar a todos los de la lista
    private void dispararEventoAlarma() {
        // Creamos el paquete de información
        EventoTemperatura evento = new EventoTemperatura(temperatura, "¡ALERTA! Sobrecalentamiento detectado.");

        // Recorremos la lista y avisamos uno por uno
        for (TemperaturaListener listener : listeners) {
            listener.onTemperaturaPeligrosa(evento);
        }
    }
}
