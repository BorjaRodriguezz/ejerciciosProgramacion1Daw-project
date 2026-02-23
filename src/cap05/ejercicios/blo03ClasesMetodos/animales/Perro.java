package cap05.ejercicios.blo03ClasesMetodos.animales;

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
