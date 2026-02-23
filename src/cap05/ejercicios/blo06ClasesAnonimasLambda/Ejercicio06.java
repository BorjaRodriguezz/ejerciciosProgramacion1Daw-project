package cap05.ejercicios.blo06ClasesAnonimasLambda;

public class Ejercicio06 {

    interface ClickListener{
        void onClick();
    }

    static class Boton {
        private ClickListener listener;

        public void setClickListener(ClickListener clickListener) {
            this.listener = clickListener;
        }

        public void click() {
            listener.onClick();
        }
    }

    static void main(String[] args) {

        Boton boton = new Boton();

        boton.setClickListener(new ClickListener() {
            @Override
            public void onClick() {
                System.out.println("El usuario ha pulsado el botón.");
            }
        });

        boton.click();
    }
}
