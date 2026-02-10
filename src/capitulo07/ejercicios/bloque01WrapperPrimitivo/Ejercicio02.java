package capitulo07.ejercicios.bloque01WrapperPrimitivo;

import java.util.*;

public class Ejercicio02 {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean tieneMayus = false;
        boolean tieneMinus = false;
        boolean tieneDigito = false;
        boolean tieneEspecial = false;
        boolean esValido = false;

        do {
            System.out.println("Introduce una contraseña: ");
            String contrasena = sc.nextLine();

            for (int i = 0; i < contrasena.length(); i++) {
                char letra = contrasena.charAt(i);
                if (Character.isUpperCase(letra)) {
                    tieneMayus = true;
                } else if (Character.isLowerCase(letra)) {
                    tieneMinus = true;
                } else if (Character.isDigit(letra)) {
                    tieneDigito = true;
                } else if (!Character.isLetterOrDigit(letra)) {
                    // Si no es letra ni número es un carácter especial.
                    tieneEspecial = true;
                }
            }

            if (tieneMayus && tieneMinus && tieneDigito && tieneEspecial) {
                System.out.println("Contraseña válida.");
                esValido = true;
            } else {
                System.out.println("Contraseña invalida.");
            }

        } while (!esValido);

        sc.close();
    }
}
