package examenes.EVA2.examen20260320.ejercicio01;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class Main {

    static void main(String[] args) {

        List<Voto> votos = new ArrayList<>();
        HashMap<String, List<Integer>> mapa = new HashMap<>();
        List<Integer> listaBorja = new ArrayList<>();
        List<Integer> listaMarcos = new ArrayList<>();

        Voto voto1 = new Voto("Rafa","Borja",10);
        votos.add(voto1);
        Voto voto2 = new Voto("Jesús","Marcos",8);
        votos.add(voto2);
        Voto voto3 = new Voto("Antonio","Borja",7);
        votos.add(voto3);
        Voto voto4 = new Voto("Nieto","Marcos",6);
        votos.add(voto4);

        listaBorja.add(voto1.getPuntuacion());
        listaBorja.add(voto3.getPuntuacion());
        listaMarcos.add(voto2.getPuntuacion());
        listaMarcos.add(voto4.getPuntuacion());

        mapa.put(voto1.getNombreParticipante(), listaBorja);
        mapa.put(voto2.getNombreParticipante(), listaMarcos);

        titulo();
        mostrarLista(votos);
        tituloPuntuaciones();
        mostrarMapa(mapa);
        tituloMedias();
        mostrarMedias(mapa);
        tituloClasificacion();
        ordenarClasificacion(mapa);
    }

    // Función para mostrar lista
    public static void mostrarLista(List<Voto> votos) {
        System.out.println("\nVotos registrados: ");
        for (Voto voto : votos) {
            System.out.println(voto);
        }
    }

    public static void titulo() {
        System.out.println("========================================\n" +
                "CONCURSO MUSICAL - SISTEMA DE VOTACIONES\n" +
                "========================================");
    }

    public static void tituloPuntuaciones(){
        System.out.println("\n----------------------------------------\n" +
                "PUNTUACIONES POR PARTICIPANTE\n" +
                "----------------------------------------");
    }

    public static void mostrarMapa(HashMap<String, List<Integer>> mapa){
        for (HashMap.Entry<String, List<Integer>> entry : mapa.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    public static void tituloMedias(){
        System.out.println("\n----------------------------------------\n" +
                "MEDIA DE PUNTUACIONES\n" +
                "----------------------------------------");
    }

    public static void mostrarMedias(HashMap<String, List<Integer>> mapa){
        for (HashMap.Entry<String, List<Integer>> entry : mapa.entrySet()) {
            float media = 0;
            for (Integer puntaje : entry.getValue()) {
                media += puntaje;
            }
            media /= entry.getValue().size();
            System.out.println(entry.getKey() + ": " + media);
        }
    }

    public static void tituloClasificacion(){
        System.out.println("\n----------------------------------------\n" +
                "CLASIFICACIÓN FINAL\n" +
                "----------------------------------------");
    }

    public static void ordenarClasificacion(HashMap<String, List<Integer>> mapa){
        List<Float> medias = new ArrayList<>();
        HashMap<String, List<Float>> mapaOrdenadas = new HashMap<>();
        for (HashMap.Entry<String, List<Integer>> entry : mapa.entrySet()) {
            float media = 0;
            for (Integer puntaje : entry.getValue()) {
                media += puntaje;
            }
            media /= entry.getValue().size();
            medias.add(media);
            mapaOrdenadas.put(entry.getKey(), medias);
        }
        Collections.sort(medias);
        Collections.reverse(medias);
        System.out.println(mapaOrdenadas);
    }
}
