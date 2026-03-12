package carpetaPersonal.examenesPrueba.SIngletonListenerRecursividad;

public class AhorroEnergia implements BateriaBaja.BateriaBajaListener {

    @Override
    public void onBateriaBaja(int nivel) {
        System.out.println("AhorroEnergía: Desactivando procesos en segundo plano.");
    }
}
