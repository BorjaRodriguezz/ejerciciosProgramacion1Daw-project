package cap05.ejercicios.blo07Singleton.ej02;

public class ModuloB {

    public void hacerOtraCosa() {
        // Obtenemos el MISMO contador y registramos
        AccessCounter.getInstance().registerAccess();
        System.out.println("Módulo B ha registrado un acceso.");
    }
}
