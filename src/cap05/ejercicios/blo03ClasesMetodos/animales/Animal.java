package cap05.ejercicios.blo03ClasesMetodos.animales;

public abstract class Animal {

    public abstract String getSonido();
    protected String getName;

    public Animal() {
    }

    public Animal(String getName) {
        this.getName = getName;
    }

    public String getGetName() {
        return getName;
    }

    public void setGetName(String getName) {
        this.getName = getName;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "getName='" + getName + '\'' +
                '}';
    }
}
