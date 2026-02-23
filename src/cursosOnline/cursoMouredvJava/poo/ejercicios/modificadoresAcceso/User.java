package cursosOnline.cursoMouredvJava.poo.ejercicios.modificadoresAcceso;

public class User {

    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void checkPassword(String password) {
        if (password.equals(this.password)) {
            System.out.println("Password correcta.");
        } else  {
            System.out.println("Password incorrecta.");
        }
    }
}
