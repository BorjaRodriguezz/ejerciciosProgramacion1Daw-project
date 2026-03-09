package arkanoid;

import java.awt.*;

public class Nave extends Actor{

    public Nave(int x, int y, int ancho, int alto) {
        super(x, y, 80, 15); // Tamaño nave
    }

    @Override
    public void pintar(Graphics g) {
        g.fillRect(x, y, ancho, alto);
    }

    public void moverA(int nuevaX) {
        // Si la nueva posición se sale por la izquierda, la frenamos en 0
        if (nuevaX < 0){
            x = 0;
        }
    }
}
