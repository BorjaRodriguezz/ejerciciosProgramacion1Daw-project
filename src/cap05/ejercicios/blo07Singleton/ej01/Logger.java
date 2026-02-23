package cap05.ejercicios.blo07Singleton.ej01;

public class Logger {

    // Regla 1: Atributo estático privado para guardar la única instancia
    private static Logger instancia;

    // Definimos los niveles posibles
    public enum Nivel { INFO, WARNING, ERROR }

    // Regla 2: Constructor privado. Nadie fuera de esta clase puede usar "new Logger()"
    private Logger() {
        System.out.println("-> Iniciando el sistema de Logger...");
    }

    // Regla 3: Función de acceso global. Es el corazón del Singleton.
    public static Logger getInstance() {
        // Si nadie lo ha creado aún, lo creamos
        if (instancia == null) {
            instancia = new Logger();
        }
        // Si ya estaba creado, simplemente lo devolvemos
        return instancia;
    }

    // Función normal del objeto para registrar el mensaje
    public void registrar(Nivel nivel, String mensaje) {
        System.out.println("[" + nivel + "] " + mensaje);
    }
}
