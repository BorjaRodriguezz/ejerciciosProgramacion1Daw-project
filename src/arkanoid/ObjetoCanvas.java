package arkanoid;

import java.awt.*;

public abstract class ObjetoCanvas {
    int x, y, ancho, alto;
    Color color;

    public ObjetoCanvas(int x, int y, int ancho, int alto, Color color) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.color = color;
    }

    // Función abstracta para que cada uno se dibuje como quiere
    public abstract void dibujar(Graphics g);
}
