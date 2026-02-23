package cursosOnline.cursoMouredvJava.poo.ejercicios.clasesObjetos;

public class Empleado {

    public String name;
    public int salario;

    public Empleado(String name, int salario) {
        this.name = name;
        this.salario = salario;
    }

    public int getSalario() {
        return salario;
    }

    public void setSalario(int salario) {
        this.salario = salario;
    }
}
