package capitulo06.ejercicios.bloque03ListasHashMaps.ejercicio01;

public class Alumno {

    private String dni;
    private String nombre;
    private int edad;

    // Constructor

    public Alumno(String dni, String nombre, int edad) {
        this.dni = dni;
        this.nombre = nombre;
        this.edad = edad;
    }

    // Getter y Setter

    public String getDni() {
        return dni;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }

    // ToString

    @Override
    public String toString() {
        return "Alumno -> dni: " + dni +
                " | nombre: " + nombre +
                " | edad: " + edad;
    }
}
