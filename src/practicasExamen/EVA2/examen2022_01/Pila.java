package practicasExamen.EVA2.examen2022_01;

public class Pila extends Articulo {
    private String voltaje; // Propiedad específica

    public Pila(int id, String nombre, int unidades, double precio, String voltaje) {
        super(id, nombre, unidades, precio);
        this.voltaje = voltaje;
    }

    @Override
    public String getDescripcion() {
        return unidades + "x " + nombre + " (" + voltaje + ") - " + precio + "€/u";
    }
}
