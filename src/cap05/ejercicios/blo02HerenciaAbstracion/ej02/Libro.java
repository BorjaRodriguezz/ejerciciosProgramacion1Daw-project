package cap05.ejercicios.blo02HerenciaAbstracion.ej02;

public class Libro extends Antiguedad{
    private String autor;
    private String titulo;

    public Libro(int anioFabricacion, String origen, double precioVenta, String autor, String titulo) {
        super(anioFabricacion, origen, precioVenta);
        this.autor = autor;
        this.titulo = titulo;
    }

    @Override
    public String toString() {
        return "[Libro] " + super.toString() + " | Título: " + titulo + " | Autor: " + autor;
    }
}
