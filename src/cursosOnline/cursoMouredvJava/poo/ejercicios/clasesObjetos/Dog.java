package cursosOnline.cursoMouredvJava.poo.ejercicios.clasesObjetos;

public class Dog {

    public String sonido = "¡GUAU!";

    public Dog() {}

    public String getSonido() {
        return sonido;
    }

    public void setSonido(String sonido) {
        this.sonido = sonido;
    }

    public void bark(){
        System.out.println("¡GUAU!");
    }
}
