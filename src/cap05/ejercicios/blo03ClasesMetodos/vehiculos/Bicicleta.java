package cap05.ejercicios.blo03ClasesMetodos.vehiculos;

public class Bicicleta extends Vehiculo{
    public Bicicleta(String modelo) {
        super(modelo);
    }

    @Override
    public void acelerar() {
        velocidadActual += 5; // La bici acelera más despacio
        System.out.println("La bicicleta " + modelo + " pedalea con fuerza.");
    }

    @Override
    public void frenar() {
        velocidadActual -= 2;
        if (velocidadActual < 0) velocidadActual = 0;
        System.out.println("La bicicleta " + modelo + " aprieta los frenos.");
    }
}
