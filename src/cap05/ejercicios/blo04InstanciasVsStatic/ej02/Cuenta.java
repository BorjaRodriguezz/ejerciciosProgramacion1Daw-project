package cap05.ejercicios.blo04InstanciasVsStatic.ej02;

public class Cuenta {
    private double saldo;
    private int numeroCuenta;

    public Cuenta(int numeroCuenta, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public void calcularInteres() {
        // Accedemos a Banco.tasaDeInteres.
        // No necesitamos un objeto de tipo Banco, vamos directos a la clase.
        double interes = this.saldo * Banco.tasaDeInteres;
        System.out.println("Cuenta " + numeroCuenta + " genera: " + interes + "€ de interés.");
    }
}
