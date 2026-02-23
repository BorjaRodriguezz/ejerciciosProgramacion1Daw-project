package cap05.ejercicios.blo03ClasesMetodos.figuras;

public class Circulo extends Figura {

    private final float radio;

    public Circulo(float radio) {
        super();
        this.radio = radio;
    }

    @Override
    public float getArea() {
        return (float) (Math.PI * this.radio * this.radio);
    }

    @Override
    public float getPerimetro() {
        return (float) (2 * Math.PI * this.radio) ;
    }

    public float getRadio() {
        return radio;
    }
}
