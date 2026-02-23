package cursosOnline.cursoMouredvJava.poo.ejercicios.modificadoresAcceso;

public class Employee {

    private double salary;

    public Employee(double salary) {
        this.salary = salary;
    }

    public void raiseSalary(double salary) {
        if (salary <= 0) {
            System.out.println("Un incremento no puede ser negativo o igual a 0.");
        } else  {
            this.salary = salary;
            System.out.println("Aumento de salario: " + this.salary + "$");
        }
    }
}
