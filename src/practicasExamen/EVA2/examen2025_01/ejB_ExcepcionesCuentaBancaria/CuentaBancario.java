package practicasExamen.EVA2.examen2025_01.ejB_ExcepcionesCuentaBancaria;

public class CuentaBancario {

    private double saldo = 0; // Inicializado a 0 [cite: 129]

    // Lanza IllegalArgumentException (ya existe en Java, no hay que crearla) [cite: 131]
    public void depositar(double cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a depositar debe ser mayor que 0.");
        }
        saldo += cantidad;
    }

    // Lanza nuestra excepción personalizada si no hay dinero [cite: 134]
    public void retirar(double cantidad) throws SaldoInsuficienteException {
        if (cantidad > saldo) {
            throw new SaldoInsuficienteException("No hay saldo suficiente para retirar " + cantidad);
        }
        saldo -= cantidad;
    }

    public double getSaldo() {
        return saldo;
    }
}
