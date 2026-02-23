package cursosOnline.cursoMouredvJava.poo.ejercicios.modificadoresAcceso;

public class Ej_ModificadoresAcceso {

    static void main(String[] args) {

        // 1. Crea una clase Person con atributos privados name y age. Usa las funciones getter and setter para modificar los valores.
        Person p = new Person();
        p.setName("Juanito");
        p.setAge(23);
        System.out.println(p.getName());
        System.out.println(p.getAge());

        // 2. Crear una clase Product con el atributo price. Añade la función setPrice(double price) que solo permita precios mayores a 0.
        Product chocolate = new Product();
        chocolate.setPrice(2);

        // 3. Crea una clase BankAccount con el atributo privado balance. Añade las funciones deposit(double amount) y wihtdraw(double amount) que validen las cantidades correctamente.
        BankAccount cuenta = new BankAccount(0);
        cuenta.deposit(200);
        cuenta.withdraw(300);
        System.out.println(cuenta.getBalance());

        // 4. Crea una clase Book con el atributo privado title. Permite leerlo con la función getTitle() pero no modificarlo (sin setTitle()).
        Book libro = new Book("One Piece");
        System.out.println(libro.getTitulo());

        // 5. Crea la clase Temperature con el atributo celsius. La función setCelcius(double celcius) solo debe aceptar valores entre -100 y 100.
        Temperature temp = new Temperature();
        temp.setCelsius(30);
        System.out.println(temp.getCelsius() + " grados celsius.");

        // 6. Crea una clase User con los atributos privados username y password. Implementa las funciones setUsername(String username), setPassword(String password) y checkPassword(String inputPassword) que compare contraseñás.
        User user = new User("Sevi", "Sevi1");
        user.checkPassword("Sevi1");

        // 7. Crea una clase Employee con el atributo privado salary. Agrega la función raiseSalary(double percent) que solo permita aumentos positivos.
        Employee employee = new Employee(1200);
        employee.raiseSalary(10);

        // 10. Crea una clase Car con el atributo speed. Agrega las funciones accelerate(int amount) que aumente la velocidad (máximo 120) y brake(int amount) que reduzca la velocidad (mínimo 0)
        Car car = new Car();
        car.acelerar(20);
        car.acelerar(130);
        car.frenar(10);
    }
}
