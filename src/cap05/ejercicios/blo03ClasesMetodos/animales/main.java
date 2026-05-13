package cap05.ejercicios.blo03ClasesMetodos.animales;

public class Main {
    public static void main(String[] args) {

        Animal[] animales = new Animal[2];

        animales[0] = new Perro("Perro","¡Guau!");
        animales[1] = new Gato("Gato", "¡Miau!");

        // Mostrar resultado
        System.out.println(animales[0].getName() + ": " + animales[0].getSonido());
        System.out.println(animales[1].getName() + ": " + animales[1].getSonido());
    }
}
