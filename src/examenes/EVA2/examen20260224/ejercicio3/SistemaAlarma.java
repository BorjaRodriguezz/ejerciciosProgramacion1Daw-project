package examenes.EVA2.examen20260224.ejercicio3;

public class SistemaAlarma implements TemperaturaListener {

    @Override
    public void temperaturaCritica(TemperaturaEvent evento) {
        System.out.println("[Sistema de Alarma] ¡ALERTA! ¡Llamando a emergencias! Temperatura crítica: "
                + evento.getTemperaturaActual() + "ºC");
    }
}
