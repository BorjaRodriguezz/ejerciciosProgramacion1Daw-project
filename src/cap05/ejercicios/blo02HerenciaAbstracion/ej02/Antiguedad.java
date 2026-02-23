package cap05.ejercicios.blo02HerenciaAbstracion.ej02;

public class Antiguedad {
    protected int anioFabricacion;
    protected String origen;
    protected double precioVenta;

    public Antiguedad(int anioFabricacion, String origen, double precioVenta) {
        this.anioFabricacion = anioFabricacion;
        this.origen = origen;
        this.precioVenta = precioVenta;
    }

    // Getters y Setters (Métodos para consultar y actualizar)
    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    @Override
    public String toString() {
        return "Año: " + anioFabricacion + " | Origen: " + origen + " | Precio: " + precioVenta + "€";
    }
}
