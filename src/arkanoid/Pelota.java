package arkanoid;

import java.awt.*;

public class Pelota extends ObjetoCanvas{
    int vx = 4, vy = 4; // Velocidad

    Pelota(int x, int y) {
        super(x, y, 15, 15, Color.WHITE);
    }

    public void mover() {
        x += vx;
        y += vy;
        // Rebote simple con bordes (600x800)
        if (x <= 0 || x + ancho >= 600) vx *= -1;
        if (y <= 0 || y + alto >= 800) vy *= -1;

    }

    @Override
    public void dibujar(Graphics g) {
        g.setColor(this.color);
        g.fillOval(x, y, ancho, alto);
    }
}
