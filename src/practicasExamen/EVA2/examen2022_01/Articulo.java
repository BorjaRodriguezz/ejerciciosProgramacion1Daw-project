package practicasExamen.EVA2.examen2022_01;

public abstract class Articulo {

    protected int identificador; // identificador numérico
    protected String nombre;
    protected int unidades;
    protected double precio; // precio en euros

    public Articulo(int identificador, String nombre, int unidades, double precio) {
        this.identificador = identificador;
        this.nombre = nombre;
        this.unidades = unidades;
        this.precio = precio;
    }

    // Getters necesarios para la Caja
    public int getIdentificador() { return identificador; }
    public double getPrecio() { return precio; }
    public int getUnidades() { return unidades; }

    // Función abstracto obligatorio para las clases hijas
    public abstract String getDescripcion();
}
