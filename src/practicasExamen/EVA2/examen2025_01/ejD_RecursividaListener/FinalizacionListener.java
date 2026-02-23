package practicasExamen.EVA2.examen2025_01.ejD_RecursividaListener;

public interface FinalizacionListener {
    void onCuentaTerminada();
}

// 2. Objetos que escuchan (Necesitamos al menos dos) [cite: 142]
class AlarmaSonora implements FinalizacionListener {
    @Override
    public void onCuentaTerminada() { System.out.println("¡BEEP BEEP BEEP! La cuenta ha llegado a cero."); }
}

class LanzadorCohetes implements FinalizacionListener {
    @Override
    public void onCuentaTerminada() { System.out.println("¡Fiuuuuuu! Cohete despegando."); }
}

