package examenes.EVA2.examen20260320.ejercicio02;

import java.util.List;

public class AnalizadorNumero {

    List<NumeroListener> listeners;

    // Función para suscribir objetos
    public void agregar(NumeroListener numeroListener){
        listeners.add(numeroListener);
    }

    public static void analizaNumero(int numero){
        if (numero % 2 == 0) {

        }
    }
}
