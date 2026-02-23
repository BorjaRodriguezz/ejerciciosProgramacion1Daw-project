package cap05.ejercicios.blo07Singleton.ej01;

public class Main {

    public static void main(String[] args) {
        // Obtenemos el logger por primera vez (esto ejecutará el constructor)
        Logger log1 = Logger.getInstance();
        log1.registrar(Logger.Nivel.INFO, "La aplicación ha arrancado correctamente.");

        // Simulamos que otra clase pide el logger
        // Como ya existe, NO se vuelve a ejecutar el constructor, nos da el mismo objeto
        Logger log2 = Logger.getInstance();
        log2.registrar(Logger.Nivel.WARNING, "Queda poca memoria RAM.");
        log2.registrar(Logger.Nivel.ERROR, "No se pudo conectar a la base de datos.");

        // Para demostrar que son exactamente el mismo objeto en memoria:
        if (log1 == log2) {
            System.out.println("\nComprobación: log1 y log2 son la MISMA instancia.");
        }
    }
}
