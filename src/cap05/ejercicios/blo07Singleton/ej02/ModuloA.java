package cap05.ejercicios.blo07Singleton.ej02;

public class ModuloA {

    public void hacerAlgo() {
        // Obtenemos el contador y registramos
        AccessCounter.getInstance().registerAccess();
        System.out.println("Módulo A ha registrado un acceso.");
    }
}
