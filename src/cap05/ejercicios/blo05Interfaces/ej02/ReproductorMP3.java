package cap05.ejercicios.blo05Interfaces.ej02;

public class ReproductorMP3 extends Dispositivo implements Reproductor {

    public ReproductorMP3() {
        super("Reproductor MP3"); // Llamamos al constructor del padre
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo archivo MP3...");
    }
}
