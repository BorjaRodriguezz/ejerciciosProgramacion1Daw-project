package cap05.ejercicios.blo03ClasesMetodos.figuras;

public class main {
    public static void main(String[] args) {

        Figura figuras[] = new Figura[2];

        figuras[0] = new Rectangulo(5, 8);
        figuras[1] = new Circulo(19);

        System.out.println("Área del rectángulo: " + figuras[0].getArea());
        System.out.println("Perímetro del rectángulo: " + figuras[0].getPerimetro());
        System.out.println("Área del círculo: " + figuras[1].getArea());
        System.out.println("Perímetro del círculo: " + figuras[1].getPerimetro());

    }
}
