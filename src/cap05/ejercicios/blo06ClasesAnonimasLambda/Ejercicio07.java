package cap05.ejercicios.blo06ClasesAnonimasLambda;

public class Ejercicio07 {

    interface Saludo {
        void saludar(String nombre);
    }

    static void main(String[] args) {

        Saludo saludo = nombre -> System.out.println("Hola, " + nombre);

        saludo.saludar("Borja");
    }
}
