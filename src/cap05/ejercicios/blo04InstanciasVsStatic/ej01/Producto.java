package cap05.ejercicios.blo04InstanciasVsStatic.ej01;

public class Producto {
    // ATRIBUTO ESTÁTICO: Pertenece a la clase, no a un objeto concreto.
    // Se inicializa a 0 una sola vez cuando arranca el programa.
    private static int contador = 0;

    private String nombre; // Atributo normal (cada producto tiene el suyo)

    public Producto(String nombre) {
        this.nombre = nombre;
        // Cada vez que llamamos al constructor (new), sumamos 1 al contador compartido
        contador++;
    }

    public String getNombre() {
        return nombre;
    }

    // FUNCIÓN ESTÁTICA: Se puede llamar sin crear objetos (Producto.obtenerContador())
    public static int obtenerContador() {
        return contador;
    }
}
