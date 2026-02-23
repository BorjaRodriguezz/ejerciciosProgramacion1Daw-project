package cursosOnline.cursoMouredvJava.poo.ejercicios.clasesObjetos;

public class Rectangle {

    public int base;
    public int height;

    public Rectangle(int base, int height) {
        this.base = base;
        this.height = height;
    }

    public int Area(){
        return base * height;
    }

    public int Perimetro(){
        return 2 * (base + height);
    }
}
