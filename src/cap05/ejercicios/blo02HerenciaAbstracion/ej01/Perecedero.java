package cap05.ejercicios.blo02HerenciaAbstracion.ej01;

public class Perecedero extends Articulo{

    private String fechaCaducidad;

    public Perecedero(String codigo, String nombre, double precio, String fechaCaducidad) {
        // super() llama al constructor de la clase padre (Artículo)
        super(codigo, nombre, precio);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public String toString() {
        // Reutilizamos el toString del padre y le añadimos lo específico
        return super.toString() + " | Caducidad: " + fechaCaducidad;
    }
}
