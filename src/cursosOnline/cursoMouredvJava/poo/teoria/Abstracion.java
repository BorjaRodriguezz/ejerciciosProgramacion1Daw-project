package cursosOnline.cursoMouredvJava.poo.teoria;

public class Abstracion {

    static void main(String[] args) {

        // Abstración

        // Clase Abstracta

        var dog = new Dog();
        dog.sleep();
        dog.sound();

        var cat = new Cat();
        cat.sleep();
        cat.sound();

        // Interfaz

        var bird = new Bird();
        bird.sleep();
        bird.sound();
        bird.fly();

        var bat  = new Bat();
        bat.sleep();
        bat.sound();
        bat.fly();
    }

    // Clase Abstracta

    public static abstract class Animal {

        public abstract void sound();

        public void sleep() {
            System.out.println("El animal está durmiendo.");
        }
    }

    public static  class Dog extends Animal {
        public void sleep() {
            System.out.println("El perro está durmiendo.");
        }

        @Override
        public void sound() {
            System.out.println("El perro ladra.");
        }
    }

    public static  class Cat extends Animal {
        public void sleep() {
            System.out.println("El gato está durmiendo.");
        }
        @Override
        public void sound() {
            System.out.println("El gato maulla.");
        }
    }

    // Interfaz

    interface Flying {

        void fly();
    }

    public static  class Bird extends Animal implements Flying {
        public void sleep() {
            System.out.println("El pájaro está durmiendo.");
        }
        @Override
        public void sound() {
            System.out.println("El pájaro pía.");
        }

        public void fly() {
            System.out.println("El pájaro vuela");
        }
    }

    public static  class Bat extends Animal implements Flying {
        public void sleep() {
            System.out.println("El murciélago está durmiendo.");
        }

        public void sound() {
            System.out.println("Soy batman!");
        }

        public void fly() {
            System.out.println("El murciélago vuela");
        }
    }
}
