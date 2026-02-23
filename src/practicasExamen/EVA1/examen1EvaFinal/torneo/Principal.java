package practicasExamen.EVA1.examen1EvaFinal.torneo;

public class Principal {
    public static void main(String[] args) {
        // 1. Crear Torneo
        Torneo torneo = new Torneo();

        // 2. Mostrar iniciales
        System.out.println("=== JUGADORES INICIALES ===");
        torneo.mostrarJugadores();
        System.out.println();

        // 3. Ejecutar rondas
        for (int i = 1; i <= torneo.getNumRondas(); i++) {
            torneo.jugarRonda(i);
        }
        System.out.println();

        // 4. Clasificación final
        torneo.mostrarClasificacion();
    }
}
