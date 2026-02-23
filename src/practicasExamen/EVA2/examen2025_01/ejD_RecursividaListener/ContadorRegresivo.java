package practicasExamen.EVA2.examen2025_01.ejD_RecursividaListener;

import java.util.ArrayList;
import java.util.List;

// 3. La clase controladora
public class ContadorRegresivo {
    private List<FinalizacionListener> listeners = new ArrayList<>();

    public void agregarListener(FinalizacionListener listener) {
        listeners.add(listener);
    }

    // Función recursiva
    public void contar(int n) {
        System.out.println("Cuenta regresiva: " + n);

        // Caso Base
        if (n <= 0) {
            notificarListeners(); // Al llegar a 0, avisamos
            return;
        }

        // Caso Recursivo
        contar(n - 1);
    }

    private void notificarListeners() {
        for (FinalizacionListener listener : listeners) {
            listener.onCuentaTerminada();
        }
    }

    // Main para probarlo
    public static void main(String[] args) {
        ContadorRegresivo miContador = new ContadorRegresivo();

        miContador.agregarListener(new AlarmaSonora());
        miContador.agregarListener(new LanzadorCohetes());

        System.out.println("Iniciando secuencia...");
        miContador.contar(5);
    }
}
