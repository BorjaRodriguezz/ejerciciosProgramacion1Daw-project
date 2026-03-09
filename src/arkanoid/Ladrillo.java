package arkanoid;

import java.awt.*;

public class Ladrillo extends Actor{
    private Color color;

    public Ladrillo(int x, int y, Color color) {
        super(x, y, 50, 20); // Tamaño estándar del ladrillo
        this.color = color;
    }


    @Override
    public void pintar(Graphics g) {
        g.setColor(this.color);
        g.fillRect(x, y, ancho, alto); // Dibuja el rectángulo
        g.setColor(Color.BLACK);
        g.drawRect(x, y, ancho, alto); // Dibuja el borde para separarlos
    }
}
