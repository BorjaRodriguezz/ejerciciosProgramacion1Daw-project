package arkanoid;

import java.awt.*;

public class Pelota extends Actor {

    private int vx = 3, vy = -3; // Velocidad

    public Pelota(int x, int y) {
        super(x, y, 15, 15);
    }

    @Override
    public void pintar(Graphics g) {
        g.fillOval(x, y, ancho, alto); // Dibuja un círculo
    }

    public void mover() {
        x += vx;
        y += vy;
        // Lógica de rebote en paredes
        if (x < 0 || x > Arkanoid.ancho - ancho) {
            vx = -vx;
        }
        if (y < 0 ||  y > Arkanoid.alto - alto)  {
            vy = -vy;
        }
    }
}
