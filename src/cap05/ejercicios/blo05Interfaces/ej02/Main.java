package cap05.ejercicios.blo05Interfaces.ej02;

public class Main {

    public static void main(String[] args) {
        ReproductorMP3 mp3 = new ReproductorMP3();
        ReproductorCD cd = new ReproductorCD();

        mp3.mostrarNombre(); // Función heredada de Dispositivo
        mp3.reproducir();    // Función obligada por Reproductor

        cd.mostrarNombre();
        cd.reproducir();
    }
}
