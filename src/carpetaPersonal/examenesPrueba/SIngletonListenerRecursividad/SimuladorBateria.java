package carpetaPersonal.examenesPrueba.SIngletonListenerRecursividad;

import java.util.ArrayList;
import java.util.List;

public class SimuladorBateria {

    // Variable estática que guarda la única instancia (Singleton)
    private static SimuladorBateria instance;
    private List<BateriaBaja.BateriaBajaListener> listeners = new ArrayList<>();

    // Constructor privado para evitar instanciación externa.
    private SimuladorBateria() {}

    // Función para obtener la instancia única
    public static SimuladorBateria getInstance() {
        if (instance == null) {
            instance = new SimuladorBateria();
        }
        return instance;
    }

    // Función para suscribir objetos
    public void suscribir(BateriaBaja.BateriaBajaListener listener){
        listeners.add(listener);
    }

    // Función recursiva de descarga
    public void descargaBateria(int nivel){
        // CASO BASE: Si llegamos a -1, la batería se agotó

        if (nivel < 0){
            System.out.println("Batería agotada.");
            return;
        }

        System.out.println("Nivel de batería: " + nivel + "%");

        // NOTIFICACIÓN: Si el nivel es exactamente 15
        if (nivel == 15){
            System.out.println("---ALERTA: Batería baja.");
            for (BateriaBaja.BateriaBajaListener listener : listeners) {
                listener.onBateriaBaja(nivel);
            }
        }

        descargaBateria(nivel - 1);
    }
}
