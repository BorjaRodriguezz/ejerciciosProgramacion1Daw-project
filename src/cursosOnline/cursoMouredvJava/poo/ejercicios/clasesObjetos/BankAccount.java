package cursosOnline.cursoMouredvJava.poo.ejercicios.clasesObjetos;

public class BankAccount {

    public int balance;
    public int saldo;

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public int getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

    public int deposit(int cantidad){
        saldo += cantidad;
        return saldo;
    }

}
