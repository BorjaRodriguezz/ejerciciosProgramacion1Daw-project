package cursosOnline.cursoMouredvJava.introduccion.ejercicios;

import java.util.Scanner;

public class Ej_Condicionales {

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Establece la edad de un usuario y muestra si puede votar.
        var age = 17;
        if (age >= 18) {
            System.out.println("El usuario puede votar.");
        } else {
            System.out.println("El usuario no puede votar.");
        }

        // 2. Declara 2 números y muestra cual es mayor o si son iguales.
        var num1 = 7;
        var num2 = 10;
        if (num1 > num2) {
            System.out.println(num1 + " es mayor a " + num2);
        } else if (num1 < num2) {
            System.out.println(num2 + " es mayor a " + num1);
        } else
            System.out.println(num1 + " es igual a " + num2);

        // 3. Dado un número verifica si es positivo, negativo o cero.
        var numN = -5;
        if (numN < 0) {
            System.out.println(numN + " es negativo.");
        } else if (numN > 0) {
            System.out.println(numN + " es positivo.");
        } else
            System.out.println(numN + " es neutro.");

        // 4. Crea un programa que diga si un número es par o impar.
        if (num2 % 2 == 0) {
            System.out.println(num2 + " es par.");
        } else
            System.out.println(num2 + " es impar.");

        // 5. Verifica si un número está en el rango de 1 a 100.
        if (numN > 0 && numN < 101) {
            System.out.println(numN + " está en el rango.");
        } else
            System.out.println(numN + " no está en el rango.");

        // 6. Declara una variable con el día de la semana y muestra su nombre en
        // consola.
        System.out.println("Introduce numero dia de la semana (1-7)");
        var opc = sc.nextInt();

        switch (opc) {
            case 1:
                System.out.println("Es lunes.");
                break;
            case 2:
                System.out.println("Es martes.");
                break;
            case 3:
                System.out.println("Es miércoles.");
                break;
            case 4:
                System.out.println("Es jueves.");
                break;
            case 5:
                System.out.println("Es viernes.");
                break;
            case 6:
                System.out.println("Es sábado.");
                break;
            case 7:
                System.out.println("Es domingo.");
                break;
            default:
                System.out.println("No es una opcion valida.");
                break;
        }

        // 9. Crea un programa que diga si una letra es vocal o consonante.
        char letra = 'a';
        if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
            System.out.println(letra + " es vocal.");
        } else
            System.out.println(letra + " es consonante.");

        // 10. Crea un programa con tres variables y muestra la mayor.
        if (num1 > num2 && num1 > numN) {
            System.out.println(num1 + " es mayor a " + num2 + " y " + numN);
        } else if (num2 > num1 && num2 > numN) {
            System.out.println(num2 + " es mayor a " + num1 + " y " + numN);
        } else if (numN > num1 && numN > num2) {
            System.out.println(numN + " es mayor a " + num2 + " y " + num1);
        }
        sc.close();
    }
}
