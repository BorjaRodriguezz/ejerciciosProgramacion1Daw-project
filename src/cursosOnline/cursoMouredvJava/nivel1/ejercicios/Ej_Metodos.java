package cursosOnline.cursoMouredvJava.nivel1.ejercicios;

import capitulo05.ejercicios.bloque01.primerEjercicio.Persona;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Ej_Metodos {

    static void main(String[] args) {

        // 1. Ejercicio
        saludo();

        // 2. Ejercicio
        saludoPersona("Sevi");

        // 3. Ejercicio
        System.out.println(resta(1,3));

        // 4.. Ejercicio
        System.out.println(cuadradado(5));

        // 5. Ejercicio
        if (esPar(5)){
            System.out.println("Es par.");
        } else System.out.println("Es impar.");

        // 6. Ejercicio
        System.out.println(mayorEdad(17));

        // 7. Ejercicio
        longitudCad("Hola que tal");

        // 8. Ejercicio
        int[] array = new int[]{1,2,3,5,7};
        System.out.println(mediaArray(array));

        // 9. Ejercicio
        System.out.println(factorial(5));

        // 10. Ejercicio
        ArrayList<String> lista = new ArrayList<>();
        lista.add("Hola que tal");
        lista.add("Sevi");
        lista.add("Borja");
        mostrarLista(lista);
    }

    // 1. Crea una función que imprima "Te doy la bienvenida al curso de Java desde cero!"
    public static void saludo(){
        System.out.println("Te doy la bienvenida al curso de Java desde cero!");
    }

    // 2. Escribe una función que reciba un nombre como parametro y salude a esa persona.
    public static void saludoPersona(String name){
        System.out.println("Hola " + name);
    }

    // 3. Haz un método que reciba dos números enteros y devuelva su resta.
    public static int resta(int num1, int num2){
        return num1 - num2;
    }

    // 4. Crea un método que calcule el cuadrada de un número.
    public static int cuadradado(int num){
        return num * num;
    }

    // 5. Escribe una función que recibe un número y diga si es par o impar
    public static boolean esPar(int num){
        return num % 2 == 0;
    }

    // 6. Una función que reciba una edad y diga si true es mayor de edad (y false si es menor)
    public static boolean mayorEdad(int num){
        return num >= 18;
    }

    // 7. Implementa una función que reciba una cadena y retorne su longitud.
    public static void longitudCad(String cadena){
        System.out.println(cadena.length());
    }

    // 8. Crea un método que reciba un array de enteros, calcula su media y lo retorna.
    public static int mediaArray (int[] array){
        int media = 0;
        for (int i = 0; i < array.length; i++){
            media += array[i];
        }
        return media / array.length;
    }

    // 9. Escribe un método que reciba un número y retorna su factorial.
    public static int factorial(int n){
        int factorial = 1;
        for (int i = 1; i <= n; i++){
            factorial *= i;
        }
        return factorial;
    }

    // 10. Crea una función que reciba un ArrayList<String> y lo recorra mostrando cada elemento.
    public static void mostrarLista (ArrayList<String> lista){
        for (int i = 0; i < lista.size(); i++){
            System.out.println(i + ". " + lista.get(i));
        }
    }
}
