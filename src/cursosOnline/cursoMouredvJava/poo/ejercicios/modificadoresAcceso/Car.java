package cursosOnline.cursoMouredvJava.poo.ejercicios.modificadoresAcceso;

public class Car {

    public int speed;


    public Car() {
    }

    public void acelerar(int amount) {
        if (this.speed <= 120) {
            this.speed += amount;
        }
        if (this.speed > 120) {
            this.speed = 120;
        }
        System.out.println("Acelerando... velocidad actual: " + this.speed);
    }

    public void frenar(int amount) {
        if (this.speed >= 0) {
            this.speed -= amount;
        }
        if (this.speed < 0) {
            this.speed = 0;
        }
        System.out.println("Frenando... velocidad actual: " + this.speed);
    }
}
