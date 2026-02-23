package cursosOnline.cursoMouredvJava.poo.teoria;

public class Classes {

    static void main(String[] args) {

        var person = new Person("Borja", -22, "12345678A");
        person.sayHello();

        System.out.println(person.getId());

        person.setAge(22);
        System.out.println(person.getAge());

        var person2 = new Person("Sevi", 18, "87654321B");
        person2.sayHello();
    }
}
