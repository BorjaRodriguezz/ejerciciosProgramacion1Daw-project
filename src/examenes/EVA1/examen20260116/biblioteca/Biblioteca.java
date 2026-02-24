package examenes.EVA1.examen20260116.biblioteca;

import practicasExamen.utils;

public class Biblioteca {

    private Libro[] libros;
    private int dias;

    public Biblioteca() {
        this.libros = new Libro[10];
        this.dias = 7;
        inicializarLibros();
    }

    public int getDias() {
        return dias;
    }
    public void setDias(int dias) {
        this.dias = dias;
    }

    private void inicializarLibros() {
        for (int i = 0; i < libros.length; i++) {
            // Nivel popularidad 1-100
            int popularidad = utils.obtenerNumeroAzar(1, 100);
            libros[i] = new Libro("Libro" + (i + 1), popularidad);
        }
    }

    public void mostrarLibros() {
        for (Libro l : libros) {
            System.out.println(l);
        }
    }

    public void simPrestamoDiario(int numDias) {
        int prestamo = 0;
        int devolucion = 0;
        System.out.println("===DÍA " + numDias + "===");

        for (Libro l : libros) {
            int num = utils.obtenerNumeroAzar(0, 100);
            if (num <= l.getPopularidad()){
                l.setPrestamos(prestamo++);
                System.out.println(l.getTitulo() + " prestado.");
            } else {
                l.setDevoluciones(devolucion++);
                System.out.println(l.getTitulo() + " devuelto.");
            }
        }
        System.out.println();
    }

    public void mostrarClasificacion() {
        System.out.println("=== CLASIFICACIÓN FINAL DE LA BIBLIOTECA ===");
        ordenarLibros();

        for (int i = 0; i < libros.length; i++) {
            System.out.println((i + 1) + ". " + libros[i]);
        }
    }

    // Algoritmo burbuja para ordenar de Mayor a Menor
    private void ordenarLibros() {
        for (int i = 0; i < libros.length - 1; i++) {
            for (int j = 0; j < libros.length - 1 - i; j++) {
                if (libros[j].getPrestamos() < libros[j + 1].getPrestamos()) {
                    Libro temp = libros[j];
                    libros[j] = libros[j + 1];
                    libros[j + 1] = temp;
                }
            }
        }
    }
}
