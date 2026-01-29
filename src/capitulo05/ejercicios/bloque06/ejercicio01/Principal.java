package capitulo05.ejercicios.bloque06.ejercicio01;

public class Principal {

    interface Mensaje{
        public void mostrar();
    }

    public static void main(String[] args) {
        Mensaje mensaje = () -> System.out.println("Mensaje desde clase anónima.");

        mensaje.mostrar();
    }

}
