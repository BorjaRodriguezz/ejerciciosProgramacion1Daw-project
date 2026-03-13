package examenes.EVA2.examen20260313.ej02_AnalizadorListener;

public class EsDigito implements AnalizadorListener {

    @Override
    public void onAnalizadorListener(Character c) {
        System.out.println("Evento: dígito detectado -> " + c);
    }
}
