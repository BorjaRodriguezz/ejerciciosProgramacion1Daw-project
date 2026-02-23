package cap05.ejercicios.blo05Interfaces.ej03;

public class Main {

    public static void main(String[] args) {
        // Hacemos pruebas con diferentes textos
        probarVehiculo("Coche");
        System.out.println("---");
        probarVehiculo("Moto");
        System.out.println("---");
        probarVehiculo("Bicicleta");
    }

    // He creado esta función auxiliar para no repetir código en el main
    public static void probarVehiculo(String tipoDeseado) {
        // Pedimos a la fábrica que nos dé un vehículo
        Vehiculo v = FabricaVehiculos.crearVehiculo(tipoDeseado);

        // MUY IMPORTANTE: Comprobar que no es nulo antes de usarlo
        if (v != null) {
            v.arrancar();
            v.detener();
        } else {
            System.out.println("Tipo de vehículo no reconocido (" + tipoDeseado + ").");
        }
    }
}
