package practicasExamen.EVA2.examen2023_02.ejBHashMapCromos;

public class CromoBaloncesto {

    private int id;
    private String nombre;
    private int puntos;
    private int rebotes;

    public CromoBaloncesto(int id, String nombre, int puntos, int rebotes) {
        this.id = id;
        this.nombre = nombre;
        this.puntos = puntos;
        this.rebotes = rebotes;
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getPuntos() { return puntos; }
    public int getRebotes() { return rebotes; }

    public void setPuntos(int puntos) { this.puntos = puntos; }
    public void setRebotes(int rebotes) { this.rebotes = rebotes; }

    @Override
    public String toString() {
        return "ID: " + id + " | " + nombre + " | Pts: " + puntos + " | Reb: " + rebotes;
    }

}
