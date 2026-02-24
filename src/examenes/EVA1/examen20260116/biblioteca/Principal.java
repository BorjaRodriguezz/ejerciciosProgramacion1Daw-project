package examenes.EVA1.examen20260116.biblioteca;

public class Principal {
    public static void main(String[] args) {
        // Creamos biblioteca
        Biblioteca biblioteca = new Biblioteca();

        // Mostramos libros
        System.out.println("=== LIBROS ===");
        biblioteca.mostrarLibros();
        System.out.println();

        // Simulamos los días
        for (int i = 1; i <= biblioteca.getDias(); i++) {
            biblioteca.simPrestamoDiario(i);
        }
        System.out.println();

        // Clasificación final
        biblioteca.mostrarClasificacion();
    }
}
