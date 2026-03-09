package arkanoid;

import java.awt.*;

public abstract class Actor {

    protected int x, y; // Posición
    protected int ancho, alto; // Dimensiones

    // Constructor
    public Actor(int x, int y, int ancho, int alto) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
    }

    // Función abstracta: cada hijo decidirá como dibujarse
    public abstract void pintar(Graphics g);
}
