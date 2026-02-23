package cap05.ejercicios.blo06ClasesAnonimasLambda;

public class Ejercicio05 {

    interface Callback {
        void alFinalizar();
    }

    void Ejecutar(Callback callback) {
        callback.alFinalizar();
    }

    static void main(String[] args) {

        Callback callback = new Callback() {
            @Override
            public void alFinalizar() {
                System.out.println("Tarea finalizada.");
            }
        };

        callback.alFinalizar();
    }
}
