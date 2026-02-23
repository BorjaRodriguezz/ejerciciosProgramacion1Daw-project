package cap05.ejercicios.blo04InstanciasVsStatic.ej03;

public class Usuario {

    // Contador compartido
    private static int totalUsuarios = 0;

    private String nombre;

    public Usuario(String nombre) {
        this.nombre = nombre;
        // Al crear el objeto, lo sumamos al registro
        agregarUsuario();
    }

    // Función privada que usa el constructor
    private static void agregarUsuario() {
        totalUsuarios++;
        System.out.println("-> Nuevo usuario registrado. Total: " + totalUsuarios);
    }

    // Función pública para darse de baja
    public void eliminarUsuario() {
        totalUsuarios--;
        System.out.println("-> Usuario " + this.nombre + " eliminado. Total: " + totalUsuarios);
        // Nota: En Java el objeto sigue existiendo en memoria hasta que pasa el recolector de basura,
        // pero lógicamente para nuestro programa ya "no cuenta".
    }

    public static int getTotalUsuarios() {
        return totalUsuarios;
    }
}
