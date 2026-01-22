package capitulo05.ejercicios.bloque03.animales;

public class Perro extends Animal{
    private String sonido;

    public Perro() {
        super();
    }

    public Perro(String name, String sonido) {
        super(name);
        this.sonido = sonido;
    }

    @Override
    public String getSonido() {
        return this.sonido;
    }
}
