package carpetaPersonal.examenesPrueba.SIngletonListenerRecursividad;

import cursosOnline.cursoMouredvJava.poo.teoria.Abstracion;

public class Pantalla implements BateriaBaja.BateriaBajaListener {

    @Override
    public void onBateriaBaja(int nivel) {
        System.out.println("Pantalla: Reduciendo brillo. Nivel actual: " + nivel + "%");
    }
}
