package cap05.ejercicios.blo03ClasesMetodos.vehiculos;

public abstract class Vehiculo {

    protected String modelo;
    protected double velocidadActual;

    // Constructor
    public Vehiculo(String modelo) {
        this.modelo = modelo;
        this.velocidadActual = 0; // Todos empiezan parados
    }

    // Métodos abstractos: decimos QUÉ hay que hacer, pero no CÓMO
    public abstract void acelerar();
    public abstract void frenar();

    // Función normal (concreto): este sí tiene código y lo heredan tal cual
    public void mostrarVelocidad() {
        System.out.println(modelo + " va a " + velocidadActual + " km/h.");
    }
}
