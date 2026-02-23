package cursosOnline.cursoMouredvJava.poo.ejercicios.clasesObjetos;

public class Book {

    public String titulo;
    public String autor;

    public Book() {
    }

    // 3. Añade un constructor a la clase Book que reciba title y author.
    public Book(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    @Override
    public String toString() {
        return "Book{" +
                "título='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                '}';
    }
}
