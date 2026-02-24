package examenes.EVA2.examen20260224.ejercicio3;

public class Main {

    public static void main(String[] args) {
        // 1. Creamos el emisor (el que controla)
        SensorTemperatura miSensor = new SensorTemperatura();

        // 2. Creamos los listeners
        RegistroLog registroLog = new RegistroLog();
        SistemaAlarma sistemaAlarma = new SistemaAlarma();

        // 3. Los conectamos: Agregamos los listeners a la lista del sensor
        System.out.println("""
                Sensor iniciado correctamente.
                Listeners registrados:
                - SistemaAlarma
                - RegistroLog""");
        miSensor.addTemperaturaListener(registroLog);
        miSensor.addTemperaturaListener(sistemaAlarma);

        // 4. Simulamos el paso del tiempo y cambios de temperatura
        System.out.println("--- Iniciando simulación ---");
        miSensor.cambiarTemperatura(25.0);
        miSensor.cambiarTemperatura(35.0);

        System.out.println("\n--- Subida drástica de temperatura ---");
        // ¡Esto hará que la temperatura supere los 80 y disparará el evento a todos!
        miSensor.cambiarTemperatura(85.5);
    }
}
