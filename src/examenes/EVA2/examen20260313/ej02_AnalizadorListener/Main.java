package examenes.EVA2.examen20260313.ej02_AnalizadorListener;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static void main(String[] args) {
        AnalizadorTexto a = new AnalizadorTexto();
        a.agregar(new EsDigito());
        a.agregar(new EsLetra());

        System.out.println("Introduce texto: ");
        String texto = sc.nextLine();

        System.out.println("Analizando texto...");

        a.anlizaTexto(texto);
    }
}
