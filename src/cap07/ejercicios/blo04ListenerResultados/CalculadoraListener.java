package cap07.ejercicios.blo04ListenerResultados;

public interface CalculadoraListener {
    void onResultadoElevado(EventoMatematico evento);   // Para suma y multiplicación > 1000
    void onResultadoNegativo(EventoMatematico evento);  // Para resta < 0
    void onDivisionPorCero(EventoMatematico evento);    // Para divisor == 0
    void onRaizNegativa(EventoMatematico evento);       // Para raíz de negativo
}
