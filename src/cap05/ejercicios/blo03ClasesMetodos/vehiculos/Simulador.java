package cap05.ejercicios.blo03ClasesMetodos.vehiculos;

public class Simulador {

    public static void main(String[] args) {

        // No podemos hacer: Vehiculo v = new Vehiculo("Modelo"); ¡Daría error!
        Coche miCoche = new Coche("Seat Leon");
        Bicicleta miBici = new Bicicleta("Orbea");

        miCoche.acelerar();
        miCoche.mostrarVelocidad();
        miCoche.frenar();
        miCoche.mostrarVelocidad();

        System.out.println("---");

        miBici.acelerar();
        miBici.mostrarVelocidad();
    }
}
