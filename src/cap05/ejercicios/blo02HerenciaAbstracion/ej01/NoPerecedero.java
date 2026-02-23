package cap05.ejercicios.blo02HerenciaAbstracion.ej01;

public class NoPerecedero extends Articulo {

    public NoPerecedero(String codigo, String nombre, double precio) {
        super(codigo, nombre, precio);
    }

    @Override
    public String toString() {
        return super.toString() + " | Tipo: No Perecedero";
    }
}
