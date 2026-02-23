package cap05.ejercicios.blo05Interfaces.ej01;

public class Suma implements Operable{
    @Override
    public int operar(int a, int b) {
        return a + b; // Implementamos la lógica específica de la suma
    }
}
