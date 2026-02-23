package cursosOnline.cursoMouredvJava.poo.teoria;

public class Herencia {
    static void main(String[] args) {

        // Herencia

        var animal = new Animal("Esponjita");
        animal.eat();

        var dog = new Dog("Willy");
        dog.eat();

        var cat = new Cat("Nami");
        cat.eat();

        var bird = new Pajaro("Pipi");
        bird.eat();
        bird.fly();
    }

    public static class Animal {

        String name;

        public Animal(String name) {
            this.name = name;
        }

        public void eat(){
            System.out.println(name + " está comiendo.");
        }
    }

    public static  class Dog extends Animal {

        public Dog(String name){
            super(name);
        }

        public void eat(){
            System.out.println("El perro está comiendo.");
        }
    }

    public static  class Cat extends Animal {

        public Cat(String name){
            super(name);
        }

    }

    public  static  class Pajaro extends  Animal {

        public Pajaro(String name){
            super(name);
        }

        public void fly() {
            System.out.println(name + " está volando.");
        }
    }
}
