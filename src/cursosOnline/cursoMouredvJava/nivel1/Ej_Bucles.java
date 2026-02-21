package cursosOnline.cursoMouredvJava.nivel1;

import java.util.ArrayList;

public class Ej_Bucles {

    static void main(String[] args) {

        // 1. Imprime los números del 1 al 10 usando while.
        int i = 1;
        while (i <= 10){
            System.out.println(i);
            i++;
        }

        // 2. Usa do-while para mostrar todos los valores de un ArrayList
        ArrayList<Integer> lista = new ArrayList<>();
        lista.add(1);
        lista.add(2);
        i = 0;
        do {
            System.out.println(lista.get(i));
            i++;
        } while (lista.size() != i);

        // 3. Imprime los multiplos de 5 del 1 al 50 usando for.
        for (int j = 1;j <= 50;j++){
            if (j % 5 == 0){
                System.out.println(j);
            }
        }

        // 4. Recorre un array de 5 números e imprime la suma total.
        int[] array = new int[]{1,3,5,7,9};
        int suma = 0;
        for (int j = 0; j < array.length; j++){
            suma += array[j];
        }
        System.out.println(suma);

        // 5. Usa un for para recorrer un Array y mostrar su valores
        for (int j = 0;j < array.length;j++){
            System.out.println(array[j]);
        }
    }
}
