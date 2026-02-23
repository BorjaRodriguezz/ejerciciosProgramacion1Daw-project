package practicasExamen.EVA2.examen2025_01.ejB_ExcepcionesCuentaBancaria;

public class SaldoInsuficienteException extends Exception{

    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
