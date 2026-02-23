package practicasExamen.EVA2.examen2022_01;

public class Tomate extends Articulo{
    private String origen; // Propiedad específica

    public Tomate(int id, String nombre, int unidades, double precio, String origen) {
        super(id, nombre, unidades, precio);
        this.origen = origen;
    }

    @Override
    public String getDescripcion() {
        return unidades + "x " + nombre + " (Origen: " + origen + ") - " + precio + "€/u";
    }
}

// (Para no alargar, imagina que también hemos creado 'Leche' con la propiedad 'tipoGrasa'
// y 'Pan' con la propiedad 'esIntegral', siguiendo exactamente la misma estructura).
