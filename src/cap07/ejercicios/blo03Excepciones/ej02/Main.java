package cap07.ejercicios.blo03Excepciones.ej02;

import java.util.Scanner;

import static cap07.ejercicios.blo03Excepciones.ej02.ValidadorFrase.analizarFrase;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Escribe una frase de al menos 3 palabras que contenga 'bombilla':");
        String fraseUsuario = scanner.nextLine();

        // El bloque try-catch con múltiples catch para manejar cada problema por separado
        try {
            analizarFrase(fraseUsuario);
        } catch (FraseVaciaException e) {
            System.out.println("ERROR DE FORMATO: " + e.getMessage());
        } catch (PalabraOfensivaException e) {
            System.out.println("ERROR DE CENSURA: " + e.getMessage());
        } catch (FraseCortaException e) {
            System.out.println("ERROR DE LONGITUD: " + e.getMessage());
        } catch (FaltaBombillaException e) {
            System.out.println("ERROR DE CONTENIDO: " + e.getMessage());
        } finally {
            // El bloque finally es opcional, pero siempre se ejecuta, haya error o no.
            // Es ideal para cerrar el Scanner.
            scanner.close();
            System.out.println("\nFin del análisis.");
        }
    }
}
