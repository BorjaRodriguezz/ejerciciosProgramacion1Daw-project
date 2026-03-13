package examenes.EVA2.examen20260313.ej02_AnalizadorListener;

public class EsLetra implements AnalizadorListener {

    public void onAnalizadorListener(Character c) {
        System.out.println("Evento: letra detectada -> " + c);
    }
}
