package examenes.EVA2.examen20260224.ejercicio1;

public class Curso {

    public int id;
    public String nombre;
    public int duracionHoras;
    public double precio;

    // Constructor
    public Curso(int id, String nombre, int duracionHoras, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
        this.precio = precio;
    }

    // Getter and Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // ToString

    @Override
    public String toString() {
        return "Curso{" +
                "ID=" + id +
                ", Nombre='" + nombre + '\'' +
                ", Horas='" + duracionHoras + '\'' +
                ", Precio=" + precio +
                '}';
    }
}
