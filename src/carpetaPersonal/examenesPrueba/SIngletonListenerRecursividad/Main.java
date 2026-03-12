package carpetaPersonal.examenesPrueba.SIngletonListenerRecursividad;

public class Main {

    static void main(String[] args) {
        // Obtenemos la única instancia del Singleton
        SimuladorBateria bateria = SimuladorBateria.getInstance();

        // Creamos y suscribimos los objetos
        bateria.suscribir(new Pantalla());
        bateria.suscribir(new AhorroEnergia());

        // Iniciamos el proceso recursivo desde 100
        bateria.descargaBateria(100);
    }
}
