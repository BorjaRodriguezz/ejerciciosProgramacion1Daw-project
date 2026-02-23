package cap05.ejercicios.blo03ClasesMetodos.polimorfismo;

public class Piano extends Instrumento {
    @Override
    public void tocar() {
        System.out.println("🎹 Tocando las teclas del piano: ¡Plin plin plon!");
    }
}
