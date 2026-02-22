package cursosOnline.cursoMouredvJava.nivel1.ejercicios;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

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

        // 6. Usa for-each para recorrer un HashSet y un HashMap.
        HashSet<Integer> hashSet = new HashSet<>();
        hashSet.add(3);
        hashSet.add(1);
        for (Integer num: hashSet){
            System.out.println(num);
        }

        HashMap<Integer, Integer> hashMap = new HashMap<>();
        hashMap.put(1,1);
        hashMap.put(4,4);
        for (Integer num: hashMap.keySet()){
            System.out.println(num);
        }

        // 7. Imprime los números del 10 al 1 con un bucle for.
        for (int j = 10; j >= 1; j--){
            System.out.println(j);
        }

        // 8. Usa continue para saltar multiplos de 3 del 1 al 20.
        for (int j = 1; j <= 20; j++){
            if (j % 3 == 0){
                continue;
            } else System.out.println(j);
        }

        // 9. Usa break para detener un bucle cuando encuentres un número negativo.
        for (int j = 0; j >= -20; j--){
            if (j == -7){
                System.out.println(j);
                break;
            } else System.out.println(j);
        }

        // 10. Crea un programa que calcule el factorial de un número dado.
        int num = 5;
        int total = num;

        while (num != 1){
            total *= num - 1;
            num--;
        }
        System.out.println(total);
    }
}
