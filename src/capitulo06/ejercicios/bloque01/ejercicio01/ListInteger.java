package capitulo06.ejercicios.bloque01.ejercicio01;

public class ListInteger {

    int longitud;
    int minimo;
    int maximo;
    int valor;

    public ListInteger(int longitud, int minimo, int maximo, int valor) {
        this.longitud = longitud;
        this.minimo = minimo;
        this.maximo = maximo;
        this.valor = valor;
    }

    public int getLongitud() {
        return longitud;
    }

    public void setLongitud(int longitud) {
        this.longitud = longitud;
    }

    public int getMinimo() {
        return minimo;
    }

    public void setMinimo(int minimo) {
        this.minimo = minimo;
    }

    public int getMaximo() {
        return maximo;
    }

    public void setMaximo(int maximo) {
        this.maximo = maximo;
    }

    public int getValor() {
        return valor;
    }
    public void setValor(int valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "ListInteger{" +
                "longitud=" + longitud +
                ", minimo=" + minimo +
                ", maximo=" + maximo +
                ", valor=" + valor +
                '}';
    }
}
