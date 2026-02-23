package cap05.ejercicios.blo05Interfaces.ej03;

public class FabricaVehiculos {

    // Devuelve un Vehiculo (polimorfismo)
    public static Vehiculo crearVehiculo(String tipo) {
        if (tipo.equalsIgnoreCase("Coche")) {
            return new Coche();
        } else if (tipo.equalsIgnoreCase("Moto")) {
            return new Moto();
        } else {
            return null; // Si no es ninguno de los dos, devolvemos nulo
        }
    }
}
