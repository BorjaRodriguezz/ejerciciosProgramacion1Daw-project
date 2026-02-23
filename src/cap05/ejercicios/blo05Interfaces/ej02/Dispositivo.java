package cap05.ejercicios.blo05Interfaces.ej02;

public abstract class Dispositivo {
    protected String nombre; // protected para que las hijas accedan a él

    // Función para inicializar el nombre (Constructor)
    public Dispositivo(String nombre) {
        this.nombre = nombre;
    }

    // Función común que ya tiene código
    public void mostrarNombre() {
        System.out.println("Dispositivo: " + nombre);
    }
}
