package cap05.ejercicios.blo02HerenciaAbstracion.ej01;

public class Articulo {

    protected String codigo;
    protected String nombre;
    protected double precio;

    // El constructor inicializa los datos cuando creamos el objeto.


    public Articulo(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    // La función toString nos permite imprimir el objeto en texto fácilmente.
    @Override
    public String toString() {
        return "Código: " + codigo + " | Nombre: " + nombre + " | Precio: " + precio + "€";
    }
}
