package cap07.ejercicios.blo04ListenerResultados;

public class MonitorAlarmas implements CalculadoraListener{
    @Override
    public void onResultadoElevado(EventoMatematico evento) {
        System.out.println("ALARMA [" + evento.getTipoError() + "]: " + evento.getMensaje());
    }

    @Override
    public void onResultadoNegativo(EventoMatematico evento) {
        System.out.println("ALARMA [" + evento.getTipoError() + "]: " + evento.getMensaje());
    }

    @Override
    public void onDivisionPorCero(EventoMatematico evento) {
        System.out.println("ERROR CRÍTICO [" + evento.getTipoError() + "]: " + evento.getMensaje());
    }

    @Override
    public void onRaizNegativa(EventoMatematico evento) {
        System.out.println("ERROR CRÍTICO [" + evento.getTipoError() + "]: " + evento.getMensaje());
    }
}
