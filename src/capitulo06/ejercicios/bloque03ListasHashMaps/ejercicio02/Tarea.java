package capitulo06.ejercicios.bloque03ListasHashMaps.ejercicio02;

public class Tarea {

    private int id;
    private String descripcion;
    private boolean esCompletada;

    // Constructor
    public Tarea(int id, String descripcion, boolean esCompleada) {
        this.id = id;
        this.descripcion = descripcion;
        this.esCompletada = esCompleada;
    }

    // Getter y Setter
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public boolean getesCompletada() {
        return esCompletada;
    }
    public void setesCompletada(boolean esCompletada) {
        this.esCompletada = esCompletada;
    }

    // To String
    @Override
    public String toString() {
        return "Tarea -> " +
                "id: " + id +
                ", descripcion: " + descripcion +
                ", compleada: " + esCompletada;
    }
}
