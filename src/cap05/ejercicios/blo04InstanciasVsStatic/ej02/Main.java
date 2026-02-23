package cap05.ejercicios.blo04InstanciasVsStatic.ej02;

public class Main {

    public static void main(String[] args) {
        Cuenta c1 = new Cuenta(101, 1000); // 1000€ de saldo
        Cuenta c2 = new Cuenta(102, 2000); // 2000€ de saldo

        System.out.println("--- Tasa al 5% (0.05) ---");
        c1.calcularInteres(); // 1000 * 0.05 = 50
        c2.calcularInteres(); // 2000 * 0.05 = 100

        // CAMBIAMOS LA TASA GLOBAL
        Banco.cambiarTasaDeInteres(0.10); // Subimos al 10%

        System.out.println("\n--- Tasa cambiada al 10% (0.10) ---");
        // Automáticamente, las cuentas usan el nuevo valor
        c1.calcularInteres(); // 1000 * 0.10 = 100
        c2.calcularInteres(); // 2000 * 0.10 = 200
    }
}
