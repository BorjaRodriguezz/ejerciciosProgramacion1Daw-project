package cap07.ejercicios.blo04ListenerResultados;

import java.util.ArrayList;
import java.util.List;

public class Calculadora {

    // 1. Lista de listeners
    private List<CalculadoraListener> listeners;

    public Calculadora() {
        this.listeners = new ArrayList<>();
    }

    // 2. Métodos para gestionar los listeners
    public void addCalculadoraListener(CalculadoraListener listener) {
        listeners.add(listener);
    }

    public void removeCalculadoraListener(CalculadoraListener listener) {
        listeners.remove(listener);
    }

    // 3. Operaciones matemáticas y disparadores de eventos
    public double sumar(double a, double b) {
        double resultado = a + b;
        if (resultado > 1000) {
            dispararResultadoElevado(new EventoMatematico("Exceso de Límite", "El resultado de la suma es superior a 1000."));
        }
        return resultado;
    }

    public double restar(double a, double b) {
        double resultado = a - b;
        if (resultado < 0) {
            dispararResultadoNegativo(new EventoMatematico("Resultado Negativo", "El resultado de la resta es menor que 0."));
        }
        return resultado;
    }

    public double multiplicar(double a, double b) {
        double resultado = a * b;
        if (resultado > 1000) {
            dispararResultadoElevado(new EventoMatematico("Exceso de Límite", "El resultado de la multiplicación es superior a 1000."));
        }
        return resultado;
    }

    public double dividir(double a, double b) {
        if (b == 0) {
            dispararDivisionPorCero(new EventoMatematico("División por Cero", "Se ha intentado dividir por cero."));
            return 0; // Evitamos que el programa falle devolviendo 0 o se podría lanzar una Exception aquí.
        }
        return a / b;
    }

    public double raizCuadrada(double a) {
        if (a < 0) {
            dispararRaizNegativa(new EventoMatematico("Raíz Irreal", "Se ha intentado hacer la raíz cuadrada de un número negativo."));
            return 0;
        }
        return Math.sqrt(a);
    }

    // 4. Métodos privados para notificar a la lista
    private void dispararResultadoElevado(EventoMatematico e) {
        for (CalculadoraListener listener : listeners) listener.onResultadoElevado(e);
    }

    private void dispararResultadoNegativo(EventoMatematico e) {
        for (CalculadoraListener listener : listeners) listener.onResultadoNegativo(e);
    }

    private void dispararDivisionPorCero(EventoMatematico e) {
        for (CalculadoraListener listener : listeners) listener.onDivisionPorCero(e);
    }

    private void dispararRaizNegativa(EventoMatematico e) {
        for (CalculadoraListener listener : listeners) listener.onRaizNegativa(e);
    }
}
