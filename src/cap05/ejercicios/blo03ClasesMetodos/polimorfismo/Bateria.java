package cap05.ejercicios.blo03ClasesMetodos.polimorfismo;

public class Bateria extends Instrumento {
    @Override
    public void tocar() {
        System.out.println("🥁 Golpeando la batería: ¡Ba-dum tss!");
    }
}
