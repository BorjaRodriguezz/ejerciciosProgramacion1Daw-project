package arkanoid;

import java.awt.*;

public class Ladrillo extends ObjetoCanvas{
    public Ladrillo(int x, int y, Color color) {
        super(x, y, 50, 20, color);
    }

    @Override
    public void dibujar(Graphics g) {
        g.setColor(this.color);
        g.fillRect(x, y, ancho, alto);
        // Dibujamos un borde
        g.setColor(Color.BLACK);
        g.drawRect(x, y, ancho, alto);
    }
}
