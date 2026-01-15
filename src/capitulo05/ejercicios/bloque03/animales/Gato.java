package capitulo05.ejercicios.bloque03.animales;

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
