package examenes.EVA2.examen20260224.ejercicio1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Main {

    static void main(String[] args) {

        // a) Crea al menos 4 objetos Curso y guárdalos en una lista parametrizada
        Curso curso1 = new Curso(1, "Chapa", 40,100);
        Curso curso2 = new Curso(2, "Soldadura", 60,120);
        Curso curso3 = new Curso(3, "Frío", 55,110);
        Curso curso4 = new Curso(4, "Riesgos", 55,120);

        List<Curso> listaCursos = new ArrayList<>();
        listaCursos.add(curso1);
        listaCursos.add(curso2);
        listaCursos.add(curso3);
        listaCursos.add(curso4);

        // b) A continuación, pásalos a una colección de tipo HashMap<Integer, Curso>, sólo los cursos cuya
        //duración sea mayor a 50 horas. Como clave debes usar el id del curso.
        HashMap<Integer, Curso> cursos = new HashMap<>();
        for (Curso curso : listaCursos){
            if (curso.getDuracionHoras() > 50) {
                cursos.put(curso.getId(), curso);
            }
        }

        // Resultado consola.
        mostrarLista(listaCursos);
        mostrarHashMap(cursos);
        cursoMasCaro(cursos);
        eliminarCurso(cursos);
        mostrarHashMap(cursos);
        precioMedia(cursos);
    }

    // c) Implementa métodos que permitan:

    public static void mostrarLista(List<Curso> cursos){
        System.out.println("===== LISTA ORIGINAL DE CURSOS =====");
        for (Curso curso : cursos){
            System.out.println(curso);
        }
    }

    // a. Mostrar todos los cursos del HashMap.
    public static void mostrarHashMap(HashMap<Integer, Curso> cursos){
        System.out.println("===== CURSOS CON DURACIÓN MAYOR A 50 HORAS (HashMap) =====");
        for (Integer key : cursos.keySet()){
            System.out.println(cursos.get(key));
        }
    }

    // b. Mostrar el curso más caro del HashMap.
    public static void cursoMasCaro (HashMap<Integer, Curso> cursos){
        int save = 0;
        double num = 0;
        System.out.println("===== CURSO MÁS CARO =====");
        for (Integer key : cursos.keySet()){
            if (cursos.get(key).getPrecio() >= num) {
                save = key;
                num = cursos.get(key).getPrecio();
            }
        }
        System.out.println(cursos.get(save));
    }

    // c. Eliminar un curso indicando su id, dentro del HashMap.
    public static void eliminarCurso(HashMap<Integer, Curso> cursos){
        Scanner sc = new Scanner(System.in);
        System.out.println("===== ELIMINAR CURSO =====");
        System.out.println("Introduce el id del curso a eliminar:");
        int id = sc.nextInt();
        cursos.remove(id);
        System.out.println("Curso eliminado correctamente.");
    }

    // d. Calcular el precio medio de todos los cursos, dentro del HashMap.
    public static void precioMedia(HashMap<Integer, Curso> cursos){
        System.out.println("===== NUEVO PRECIO MEDIO =====");
        System.out.println("Precio medio actualizado: " + calcularMedia(cursos) + "€");
    }

    public static double calcularMedia(HashMap<Integer, Curso> cursos){
        double suma = 0;
        for (Integer key : cursos.keySet()){
            suma += cursos.get(key).getPrecio();
        }
        return suma / cursos.size();
    }
}
