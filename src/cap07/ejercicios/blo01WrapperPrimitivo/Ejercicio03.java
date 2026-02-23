package cap07.ejercicios.blo01WrapperPrimitivo;

public class Ejercicio03 {

    static void main(String[] args) {

        // Mostrando los primeros 100 valores hexadecimales.

        for (int i = 0; i <= 100; i++) {
            String hex = Integer.toHexString(i);
            System.out.println(hex);
        }
    }
}
