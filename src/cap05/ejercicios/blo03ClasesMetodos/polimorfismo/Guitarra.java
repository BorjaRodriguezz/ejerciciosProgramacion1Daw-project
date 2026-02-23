package cap05.ejercicios.blo03ClasesMetodos.polimorfismo;

public class Guitarra extends Instrumento{
    @Override
    public void tocar() {
        System.out.println("🎸 Rasgueando las cuerdas de la guitarra: ¡Chraaan!");
    }
}
