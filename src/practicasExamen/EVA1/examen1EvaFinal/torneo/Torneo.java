package practicasExamen.EVA1.examen1EvaFinal.torneo;

import java.util.Random;

public class Torneo {
    private Jugador[] jugadores;
    private int numRondas;

    public Torneo() {
        this.jugadores = new Jugador[8];
        this.numRondas = 5;
        inicializarJugadores();
    }

    public int getNumRondas() {return numRondas; }

    private void inicializarJugadores() {
        Random rand = new Random();
        for (int i = 0; i < jugadores.length; i++) {
            // Nivel aleatorio 1-100
            int nivel = rand.nextInt(100) + 1;
            jugadores[i] = new Jugador("Jugador" + (i + 1), nivel);
        }
    }

    public void mostrarJugadores() {
        for (Jugador j : jugadores) {
            System.out.println(j);
        }
    }

    public void jugarRonda(int numeroRonda) {
        System.out.println("=== RONDA " + numeroRonda + " ===");
        Random rand = new Random();
        int maxPuntuacion = -1;

        System.out.println("Puntuaciones de la ronda:");

        // PASO 1: Asignar puntuaciones y encontrar el MÁXIMO
        for (Jugador j : jugadores) {
            // Puntuación entre 0 y su nivel
            int puntos = rand.nextInt(j.getNivel() + 1);
            j.setPuntosObtenidos(puntos);

            System.out.println(j.getNombre() + ": " + puntos);

            if (puntos > maxPuntuacion) {
                maxPuntuacion = puntos;
            }
        }

        // PASO 2: Repartir victorias y derrotas
        System.out.print("Ganador(es) de la ronda: ");
        for (Jugador j : jugadores) {
            if (j.getPuntosObtenidos() == maxPuntuacion) {
                j.sumarVictoria();
                System.out.print(j.getNombre() + " ");
            } else {
                j.sumarDerrota();
            }
        }
        System.out.println(); // Salto de línea
    }

    public void mostrarClasificacion() {
        System.out.println("=== CLASIFICACIÓN FINAL ORDENADA ===");
        ordenarPorVictorias();

        for (int i = 0; i < jugadores.length; i++) {
            System.out.println((i + 1) + ". " + jugadores[i]);
        }
    }

    // Algoritmo de la BURBUJA para ordenar de Mayor a Menor
    private void ordenarPorVictorias() {
        for (int i = 0; i < jugadores.length - 1; i++) {
            for (int j = 0; j < jugadores.length - 1 - i; j++) {
                // Si el actual tiene MENOS victorias que el siguiente, los cambiamos
                // (Para que el mayor quede arriba)
                if (jugadores[j].getVictorias() < jugadores[j + 1].getVictorias()) {
                    Jugador temp = jugadores[j];
                    jugadores[j] = jugadores[j + 1];
                    jugadores[j + 1] = temp;
                }
            }
        }
    }
}
