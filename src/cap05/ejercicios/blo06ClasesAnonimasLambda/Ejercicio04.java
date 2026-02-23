package cap05.ejercicios.blo06ClasesAnonimasLambda;

public class Ejercicio04 {

    interface Validador {
        boolean validar(String texto);
    }

    static void main(String[] args) {
        Validador validador = new Validador() {
            @Override
            public boolean validar(String texto) {
                return texto.length() > 5;
            }
        };

        System.out.println("¿Es válido 'Sevilla'?" + validador.validar("Sevilla"));
        System.out.println("¿Es válido 'Betis'?" + validador.validar("Betis"));
    }
}
