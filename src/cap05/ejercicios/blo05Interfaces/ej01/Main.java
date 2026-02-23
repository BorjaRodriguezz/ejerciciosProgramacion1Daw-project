package cap05.ejercicios.blo05Interfaces.ej01;

public class Main {

    public static void main(String[] args) {
        // Instanciamos los objetos
        Suma miSuma = new Suma();
        Resta miResta = new Resta();

        // Ejecutamos los métodos y mostramos el resultado
        System.out.println("Resultado de la suma: " + miSuma.operar(10, 5));
        System.out.println("Resultado de la resta: " + miResta.operar(10, 5));
    }
}
