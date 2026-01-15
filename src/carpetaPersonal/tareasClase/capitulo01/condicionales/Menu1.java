package carpetaPersonal.tareasClase.capitulo01.condicionales;

import java.util.Scanner;

public class Menu1 {
    public static void main(String[] args) {
        /*
        Realiza un programa que resuelva lo siguientes puntos:
           a.- Que muestre un menú en pantalla con opciones para:
                       1. Cálculo de la hipotenusa de un triángulo.
                       2. Cálculo de la superficie de una circunferencia.
                       3. Cálculo del perímetro de una circunferencia.
                       4. Cálculo del área de un rectángulo.
                       5. Cálculo del área de un triángulo.
           b.- En la opción "1" debe pedir dos datos, correspondientes a las longitudes de los dos catetos de un triángulo.
           Se debe imprimir la longitud de la hipotenusa. Recuerda que Hipotenusa al cuadrado = cateto1 al cuadrado + cateto2
           al cuadrado.
           c.- En la opción "2" debe pedir la longitud del radio de una circunferencia e imprimir la superficie de la misma.
           Recuerda que el área es igual a PI por el radio al cuadrado. Recuerda también que PI es igual a 3,1416.
           d.- En la opción "3" debe pedir la longitud del radio de una circunferencia e imprimir la longitud del perímetro
           de la misma. Recuerda que la longitud de la circunferencia = 2 por PI por el radio.
           e.- En la opción "4" debe pedir las longitudes de la base y la altura de un rectángulo, e imprimir el área
           de dicho rectángulo. Recuerda que el área del rectángulo es igual a la base por la altura.
           f.- En la opción "5" debe pedir la base y la altura de un tríangulo e imprimir el área del mismo. Recuerda
           que el área del triángulo es la mitad del área del rectángulo de igual base y altura.
           g.- Si la opción no fuese "0", "1", "2", "3", "4" o "5", el programa deberá dar el mensaje de "opción incorrecta".
         */

        Scanner sc = new Scanner(System.in);

        // Introducción.

        System.out.println("---Menú de calculos---");
        System.out.println("1. Cálculo de la hipotenusa de un triángulo.");
        System.out.println("2. Cálculo de la superficie de una circunferencia.");
        System.out.println("3. Cálculo del perímetro de una circunferencia.");
        System.out.println("4. Cálculo del área de un rectángulo.");
        System.out.println("5. Cálculo del área de un triángulo.");
        System.out.println("0. Salir.");
        int opcion = sc.nextInt();

        // Switch de los calculos.

        switch (opcion) {
            case 0:
                System.out.println("Saliendo...");
                break;

            case 1:
                System.out.println("---Cálculo de la hipotenusa de un triángulo---");
                System.out.println("Introduce los catetos: ");
                double cat1 = sc.nextDouble();
                double cat2 = sc.nextDouble();
                double hipo = (Math.sqrt(Math.pow(cat1, 2) + Math.pow(cat2, 2)));
                System.out.println("Resultado: " + hipo);
                break;

            case 2:
                System.out.println("---Cálculo de la superficie de una circunferencia---");
                System.out.println("Introduzca el radio: ");
                double radio = sc.nextDouble();
                double superficie = (3.1416 * (Math.pow(radio, 2)));
                System.out.println("Resultado: " + superficie);
                break;

            case 3:
                System.out.println("---Cálculo del perímetro de una circunferencia---");
                System.out.println("Introduzca el radio: ");
                double radio2 = sc.nextDouble();
                double longitud = (2 * 3.1416 * radio2);
                System.out.println("Resultado: " + longitud);
                break;

            case 4:
                System.out.println("---Cálculo del área de un rectángulo---");
                System.out.println("Introduzca la base: ");
                double base = sc.nextDouble();
                System.out.println("Introduzca la altura: ");
                double altura = sc.nextDouble();
                double areaRec = (base * altura);
                System.out.println("Resultado: " + areaRec);
                break;

            case 5:
                System.out.println("---Cálculo del área de un triángulo---");
                System.out.println("Introduzca la base: ");
                double baseT = sc.nextDouble();
                System.out.println("Introduzca la altura: ");
                double alturaT = sc.nextDouble();
                double areaTri = ((baseT * alturaT) / 2);
                System.out.println("Resultado: " + areaTri);
                break;

            default:
                System.out.println("Valor incorrecto.");
                break;
        }

        sc.close();
    }
}
