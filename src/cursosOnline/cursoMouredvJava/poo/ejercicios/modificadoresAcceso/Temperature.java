package cursosOnline.cursoMouredvJava.poo.ejercicios.modificadoresAcceso;

public class Temperature {

    public double celsius;

    public Temperature() {
    }

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double celsius) {
        if (celsius >= -100 && celsius <= 100) {
            this.celsius = celsius;
        } else  {
            System.out.println("Error: celsius invalido");
        }
    }
}
