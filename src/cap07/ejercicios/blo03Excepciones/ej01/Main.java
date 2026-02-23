package cap07.ejercicios.blo03Excepciones.ej01;

import static cap07.ejercicios.blo03Excepciones.ej01.PeticionNumeros.pideNumeroPar;

public class Main {

    public static void main(String[] args) {
        // El código que llame a una función con "throws" debe estar dentro de un try-catch
        try {
            pideNumeroPar();
        } catch (NumeroImparException e) {
            // Si la excepción se dispara, el programa salta directamente aquí
            System.out.println(e.getMessage());
        } catch (Exception e) {
            // Un catch genérico por si el usuario introduce una letra en vez de un número
            System.out.println("Error inesperado: Debes introducir un número entero.");
        }
    }
}
