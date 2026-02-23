package cap05.ejercicios.blo07Singleton.ej02;

public class AccessCounter {

    // Regla 1: La única instancia
    private static AccessCounter instancia;

    // El dato que queremos gestionar de forma global
    private int contadorAccesos;

    // Regla 2: Constructor privado
    private AccessCounter() {
        contadorAccesos = 0; // Inicializamos a 0
    }

    // Regla 3: Función para obtener la instancia
    public static AccessCounter getInstance() {
        if (instancia == null) {
            instancia = new AccessCounter();
        }
        return instancia;
    }

    // Función para sumar un acceso
    public void registerAccess() {
        contadorAccesos++;
    }

    // Función para consultar el total
    public int getTotalAccesos() {
        return contadorAccesos;
    }
}
