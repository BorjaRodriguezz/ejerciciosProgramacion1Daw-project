package cap05.ejercicios.blo03ClasesMetodos.animales;

public class Gato extends Animal{

    private String sonido;

    public Gato() {
        super();
    }


    public Gato(String name, String sonido) {
        this.getName = name;
        this.sonido = sonido;
    }

    @Override
    public String getSonido() {
        return this.sonido;
    }
}
