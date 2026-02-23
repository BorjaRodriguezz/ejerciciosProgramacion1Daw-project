package cap07.ejercicios.Listener;

public class Main {

    public static void main(String[] args) {
        // 1. Creamos el emisor (el que controla)
        Sensor miSensor = new Sensor();

        // 2. Creamos los listeners
        Pantalla pantallaPasillo = new Pantalla("Pasillo Principal");
        AlarmaBomberos sistemaBomberos = new AlarmaBomberos();

        // 3. Los conectamos: Agregamos los listeners a la lista del sensor
        miSensor.addTemperaturaListener(pantallaPasillo);
        miSensor.addTemperaturaListener(sistemaBomberos);

        // 4. Simulamos el paso del tiempo y cambios de temperatura
        System.out.println("--- Iniciando simulación ---");
        miSensor.cambiarTemperatura(25.0); // No pasa nada
        miSensor.cambiarTemperatura(35.0); // No pasa nada

        System.out.println("\n--- Subida drástica de temperatura ---");
        // ¡Esto hará que la temperatura supere los 40 y disparará el evento a todos!
        miSensor.cambiarTemperatura(45.5);

        System.out.println("\n--- Desconectando un listener ---");
        // Quitamos la pantalla de la lista. Ya no recibirá avisos.
        miSensor.removeTemperaturaListener(pantallaPasillo);

        // Esta vez solo avisará a los bomberos, porque la pantalla ya no está suscrita
        miSensor.cambiarTemperatura(50.0);
    }
}
