package cap07.ejercicios.blo03Excepciones.ej01;

public class NumeroImparException extends Exception {

    public NumeroImparException(String mensaje) {
        super(mensaje); // Pasamos el mensaje a la clase padre
    }
}
