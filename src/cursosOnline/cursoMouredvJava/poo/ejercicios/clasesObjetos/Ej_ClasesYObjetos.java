package cursosOnline.cursoMouredvJava.poo.ejercicios.clasesObjetos;

import java.util.ArrayList;

public class Ej_ClasesYObjetos {

    static void main(String[] args) {

        // 1. Crea una clase book con atributos title y author. Crea un objeto y muestra sus datos.
        Book libro = new Book();
        System.out.println(libro);

        // 2. Crea una clase Dog con una función bark() que imprima su sonido.
        Dog dog = new Dog();
        dog.bark();

        // 3. Añade un constructor a la clase Book que reciba title y author.
        Book libro2 = new Book("One Piece", "Echiro Oda");
        System.out.println(libro2);

        // 4. Crea una clase Car con atributos brand y model y una función showData().
        Car coche = new Car();
        coche.showData();

        // 5. Crea una clase Student con atributo score y una función que diga si aprobó (mayor o gual a 5).
        Student student = new Student();
        student.calificacion(7);

        // 6. Crea una clase BankAccount con atributo balance y una función deposit() que sume el saldo.
        BankAccount bankAccount = new BankAccount();
        bankAccount.deposit(500);
        System.out.println(bankAccount.getSaldo());

        // 7. Crea una clase Rectangle con funciones para calcular el área y el perímetro.
        Rectangle rectangle = new Rectangle(2, 4);
        System.out.println(rectangle.Area());
        System.out.println(rectangle.Perimetro());

        // 8. Crea una clase Empleado que reciba nombre y salario, y una función que muestre su salario.
        Empleado empleado = new Empleado("Borja", 1400);
        System.out.println(empleado.getSalario());

        // 9. Crea varios objetos Person y guárdalos en un ArrayList.
        Person person = new Person();
        Person person2 = new Person();
        ArrayList lista = new ArrayList();
        lista.add(person);
        lista.add(person2);
        System.out.println(lista);

        // 10. Crea una clase Product y una función que aplique un descuento sobre su precio.
        Product choco = new Product(5);
        System.out.println(choco.descuento(15));
    }

}
