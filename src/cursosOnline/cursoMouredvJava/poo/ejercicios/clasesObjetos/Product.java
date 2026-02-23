package cursosOnline.cursoMouredvJava.poo.ejercicios.clasesObjetos;

public class Product {

    public double precio;

    public Product(double precio) {
        this.precio = precio;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double descuento(int descuento) {
        return (precio - (precio * descuento / 100));
    }
}
