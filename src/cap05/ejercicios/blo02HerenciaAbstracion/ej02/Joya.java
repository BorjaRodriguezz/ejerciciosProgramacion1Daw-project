package cap05.ejercicios.blo02HerenciaAbstracion.ej02;

public class Joya extends Antiguedad{
    private String materialFabricacion;

    public Joya(int anioFabricacion, String origen, double precioVenta, String materialFabricacion) {
        super(anioFabricacion, origen, precioVenta);
        this.materialFabricacion = materialFabricacion;
    }

    @Override
    public String toString() {
        return "[Joya] " + super.toString() + " | Material: " + materialFabricacion;
    }
}
