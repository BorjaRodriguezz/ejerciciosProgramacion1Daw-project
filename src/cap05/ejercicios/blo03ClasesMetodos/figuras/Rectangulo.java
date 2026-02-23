package cap05.ejercicios.blo03ClasesMetodos.figuras;

public class Rectangulo extends Figura {

    /**
     *
     */
    private float base;
    private float altura;

    /**
     *
     */
    public Rectangulo() {
        super();
    }

    /**
     *
     * @param base
     * @param altura
     */
    public Rectangulo(float base, float altura) {
        super();
        this.base = base;
        this.altura = altura;
    }

    /**
     *
     * @return
     */
    @Override
    public float getArea() {
        return this.base * this.altura;
    }

    /**
     *
     * @return
     */
    @Override
    public float getPerimetro() {
        return 2 * this.base + 2 * this.altura;
    }
}
