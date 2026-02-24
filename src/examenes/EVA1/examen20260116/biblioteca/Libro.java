package examenes.EVA1.examen20260116.biblioteca;

public class Libro {

    private String titulo;
    private int popularidad;
    private int prestamos;
    private int devoluciones;

    public Libro(String titulo,  int popularidad) {
        this.titulo = titulo;
        this.popularidad = popularidad;
        this.prestamos = 0;
        this.devoluciones = 0;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getPopularidad() {
        return popularidad;
    }

    public void setPopularidad(int popularidad) {
        this.popularidad = popularidad;
    }

    public int getPrestamos() {
        return prestamos;
    }

    public void setPrestamos(int prestamos) {
        this.prestamos = prestamos;
    }

    public int getDevoluciones() {
        return devoluciones;
    }

    public void setDevoluciones(int devoluciones) {
        this.devoluciones = devoluciones;
    }

    @Override
    public String toString() {
        return titulo + " | " +
                " Popularidad=" + popularidad + " | " +
                " Prestamos=" + prestamos + " | " +
                " Devoluciones=" + devoluciones;
    }
}
