package cap05.ejercicios.blo06ClasesAnonimasLambda;

public class Ejercicio03 {

    public abstract static class Empleado{
        public abstract float calcularSalario();

        void mostrarInfo() {
            System.out.println("Calculando salario del empleado...");
        }
    }

    static void main(String[] args) {
        Empleado empleado = new Empleado() {
            @Override
            public float calcularSalario() {
                return 77000;
            }
        };

        empleado.mostrarInfo();
        System.out.println("Salario del empleado: " + empleado.calcularSalario() + "€");
    }
}
