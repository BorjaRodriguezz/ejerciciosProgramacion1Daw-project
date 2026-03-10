package arkanoid;

import java.awt.*;

public class Nave extends ObjetoCanvas{
    public Nave(int x, int y){
        super(x, y, 80, 15, Color.CYAN);
    }

    public void setX(int nuevaX, int limiteAncho){
        if (nuevaX < 0){
            this.x = 0; // Límite izquierdo
        } else if (nuevaX + this.ancho > limiteAncho) {
            this.x = limiteAncho - this.ancho; // Límite derecho
        } else  {
            this.x = nuevaX;
        }
    }

    @Override
    public void dibujar(Graphics g) {
        g.setColor(this.color);
        g.fillRoundRect(x, y, ancho, alto, 10, 10);
    }
}
