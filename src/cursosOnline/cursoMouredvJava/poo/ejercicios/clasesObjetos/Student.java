package cursosOnline.cursoMouredvJava.poo.ejercicios.clasesObjetos;

public class Student {

    public int nota;

    public void calificacion(int nota){
        this.nota = nota;
        if (nota < 5) {
            System.out.println("Suspenso.");
        } else if (nota >= 5 && nota <= 10) {
            System.out.println("Aprobado.");
        } else System.out.println("Nota no válida.");
    }
}
