package cap05.ejercicios.blo03ClasesMetodos.polimorfismo;

public class Concierto {

    public static void main(String[] args) {

        // Creamos un array del tipo de la clase padre
        Instrumento[] banda = new Instrumento[3];

        // Llenamos el array con objetos de las clases hijas
        banda[0] = new Guitarra();
        banda[1] = new Piano();
        banda[2] = new Bateria();

        System.out.println("¡Empieza el concierto!\n");

        // Recorremos el array con un bucle for-each
        for (Instrumento instrumento : banda) {
            // POLIMORFISMO EN ACCIÓN:
            // Aunque la variable es de tipo 'Instrumento', ejecuta el tocar() de la Guitarra, Piano o Batería.
            instrumento.tocar();
        }
    }
}
