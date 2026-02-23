package cap05.ejercicios.blo06ClasesAnonimasLambda;

public class Ejercicio01 {

    interface Mensaje{
        public void mostrar();
    }

    public static void main(String[] args) {
        Mensaje mensaje = new Mensaje() {
            @Override
            public void mostrar() {
                System.out.println("Mensaje desde clase anónima.");
            }
        };

        mensaje.mostrar();
    }

}
