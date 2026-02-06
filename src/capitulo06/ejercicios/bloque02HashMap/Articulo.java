package capitulo06.ejercicios.bloque02HashMap;

public class Articulo {

    private String codigoBarras;
    private int estante;
    private int stock;

    // Constructor
    public Articulo(String codigoBarras, int estante, int stock) {
        this.codigoBarras = codigoBarras;
        this.estante = estante;
        this.stock = stock;
    }

    // Getter y Setter
    public String getCodigoBarras() {
        return codigoBarras;
    }
    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }
    public int getEstante() {
        return estante;
    }
    public void setEstante(int estante) {
        this.estante = estante;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }

    // ToString

    @Override
    public String toString() {
        return "Código: " + codigoBarras +
                " | estante: " + estante +
                " | stock: " + stock;
    }
}
