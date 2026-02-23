package cursosOnline.cursoMouredvJava.poo.ejercicios.modificadoresAcceso;

public class Product {

    public double price;

    public Product() {}

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
//        this.price = price;
        if (price <= 0) {
            System.out.println("El precio del producto no puede ser igual o inferior a 0.");
        } else  {
            this.price = price;
            System.out.println("Precio=" + this.price + "$");
        }
    }


}
