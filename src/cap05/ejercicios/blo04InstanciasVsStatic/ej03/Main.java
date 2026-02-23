package cap05.ejercicios.blo04InstanciasVsStatic.ej03;

public class Main {

    public static void main(String[] args) {
        System.out.println("Total inicial: " + Usuario.getTotalUsuarios());

        Usuario u1 = new Usuario("Ana");
        Usuario u2 = new Usuario("Luis");
        Usuario u3 = new Usuario("Maria");

        System.out.println("Verificación: Hay " + Usuario.getTotalUsuarios() + " usuarios.");

        // Luis se da de baja
        u2.eliminarUsuario();

        System.out.println("Verificación final: Quedan " + Usuario.getTotalUsuarios() + " usuarios.");
    }
}
