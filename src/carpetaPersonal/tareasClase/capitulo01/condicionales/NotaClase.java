package carpetaPersonal.tareasClase.capitulo01.condicionales;

import java.util.Scanner;

public class NotaClase {
    public static void main(String[] args) {
        /*
        Realiza un ejercicio que califique la nota obtenida por un alumno/a en un examen. El ejercicio pedirá al usuario
        la nota numérica, y se imprimirá en pantalla su traducción a nota de texto: muy deficiente, insuficiente, suficiente,
        bien, notable y sobresaliente. Debes realizar el ejercicio a través de una sentencia switch, no de if anidados.
         */

        Scanner sc = new Scanner(System.in);

        // Introducción.

        System.out.println("---Calificatorio---");
        System.out.println("\nIntroduzca nota: ");
        int nota = sc.nextInt();

        // Switch para dar resultado.

        switch (nota) {
            case 0:
                System.out.println("Horrible.");
                break;

            case 1:
            case 2:
            case 3:
            case 4:
                System.out.println("Insuficiente.");
                break;

            case 5:
                System.out.println("Suficiente.");
                break;

            case 6:
                System.out.println("Bien.");
                break;

            case 7:
            case 8:
                System.out.println("Notable.");
                break;

            case 9:
                System.out.println("Sobresaliente.");
                break;

            case 10:
                System.out.println("Perfecto.");
                break;

            default:
                System.out.println("El valor no pertenece a ninguna nota.");
                break;
        }
    }
}