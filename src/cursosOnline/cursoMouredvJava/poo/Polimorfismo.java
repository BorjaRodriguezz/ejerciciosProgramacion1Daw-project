package cursosOnline.cursoMouredvJava.poo;

import capitulo05.ejercicios.bloque03.animales.Perro;

public class Polimorfismo {

    static void main(String[] args) {


        // Polimorfismo

        // Polimorfimso por herencia (sobrescritura)

        var animal = new Animal();
        animal.sonido();

        var perro  = new Dog();
        perro.sonido();

        // Polimorfismo por sobrecarga (sobrecarga de métodos)

        var calculadora = new Calculadora();
        System.out.println(calculadora.suma(3,5));
        System.out.println(calculadora.suma(3.2,5.4));
    }

    // Polimorfimso por herencia (sobrescritura)

    public static class Animal {

        public void sonido() {
            System.out.println("Algún sonido.");
        }
    }

    public static class Dog extends Animal {
        public void sonido() {
            System.out.println("Guau!");
        }
    }

    // Polimorfismo por sobrecarga (sobrecarga de métodos)

    public static class Calculadora {

        public int suma(int a, int b) {

            return a + b;
        }

        public int suma(int a, int b, int c) {
            return a + b + c;
        }

        public double suma(double a, double b) {

            return a + b;
        }
    }

}
