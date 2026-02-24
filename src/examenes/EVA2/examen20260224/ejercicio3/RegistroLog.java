package examenes.EVA2.examen20260224.ejercicio3;

public class RegistroLog implements TemperaturaListener {

    private String ubicacion;

    public RegistroLog() {
    }

    @Override
    public void temperaturaCritica(TemperaturaEvent e) {
        System.out.println("[Registro]" + e.getMensaje() + " (" + e.getTemperaturaActual() + "ºC)");
    }
}
