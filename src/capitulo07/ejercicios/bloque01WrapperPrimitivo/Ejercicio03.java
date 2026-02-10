package capitulo07.ejercicios.bloque01WrapperPrimitivo;

import java.util.*;

public class Ejercicio03 {

    static void main(String[] args) {

        // Mostrando los primeros 100 valores hexadecimales.

        for (int i = 0; i <= 100; i++) {
            String hex = Integer.toHexString(i);
            System.out.println(hex);
        }
    }
}
