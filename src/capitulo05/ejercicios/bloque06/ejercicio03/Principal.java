package capitulo05.ejercicios.bloque06.ejercicio03;

import cursosOnline.cursoMouredvJava.poo.Abstracion;

public class Principal {

    public abstract static class Empleado{
        public abstract int calcularSalario();

        void mostrarInfo() {
            System.out.println("Calculando salario del empleado...");
        }
    }

    static void main(String[] args) {
        Empleado empleado = new Empleado() {
            @Override
            public int calcularSalario() {
                return 77000;
            }
        };

        empleado.mostrarInfo();
        System.out.println("Salario del empleado: " + empleado.calcularSalario() + "€");
    }
}
