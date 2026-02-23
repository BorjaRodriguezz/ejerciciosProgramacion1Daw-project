package cap05.ejercicios.blo07Singleton.ej02;

public class Main {

    public static void main(String[] args) {
        ModuloA modA = new ModuloA();
        ModuloB modB = new ModuloB();

        // Simulamos actividad en la aplicación
        modA.hacerAlgo();
        modB.hacerOtraCosa();
        modA.hacerAlgo(); // El módulo A hace algo otra vez

        // Consultamos el total desde la clase principal
        int total = AccessCounter.getInstance().getTotalAccesos();
        System.out.println("\nTotal de accesos en toda la aplicación: " + total);
        // El resultado será 3, porque todos comparten el mismo contador.
    }
}
