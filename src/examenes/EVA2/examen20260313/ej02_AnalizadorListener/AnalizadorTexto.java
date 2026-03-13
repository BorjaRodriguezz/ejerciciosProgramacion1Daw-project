package examenes.EVA2.examen20260313.ej02_AnalizadorListener;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AnalizadorTexto {

    // Variable estática que guarda la única instancia (Singleton)
    private static AnalizadorTexto instance;
    public List<AnalizadorListener> listeners = new ArrayList<>();

    // Función para obtener la instancia única
    public static AnalizadorTexto getInstance() {
        if (instance == null) {
            instance = new AnalizadorTexto();
        }
        return instance;
    }

    // Función para suscribir objetos
    public void agregar(AnalizadorListener analizadorListener){
        listeners.add(analizadorListener);
    }

    public void anlizaTexto(String texto){
        int contadorL = 0;
        int contadorD = 0;
        int contadorO = 0;
        for (Character c : texto.toCharArray()){
            if(Character.isLetter(c)){
                contadorL++;
                EsLetra esLetra = new EsLetra();
                esLetra.onAnalizadorListener(c);
            } else if(Character.isDigit(c)){
                contadorD++;
                EsDigito esDigito = new EsDigito();
                esDigito.onAnalizadorListener(c);
            } else contadorO++;
        }
        System.out.println("""
                --------------------------------
                RESULTADO DEL ANÁLISIS
                --------------------------------""");
        System.out.println("\nContador letras: " + contadorL + "\n" +
                " Contador dígitos: " + contadorD + "\n" +
                " Contador otros: " + contadorO);
    }
}
