package cap05.ejercicios.blo03ClasesMetodos.vehiculos;

public class Coche extends Vehiculo{
    public Coche(String modelo) {
        super(modelo);
    }

    // La etiqueta @Override indica que estamos sobreescribiendo la función del padre
    @Override
    public void acelerar() {
        velocidadActual += 20; // El coche acelera rápido
        System.out.println("El coche " + modelo + " pisa el acelerador a fondo.");
    }

    @Override
    public void frenar() {
        velocidadActual -= 10;
        if (velocidadActual < 0) velocidadActual = 0; // Para no tener velocidad negativa
        System.out.println("El coche " + modelo + " pisa el freno.");
    }
}
