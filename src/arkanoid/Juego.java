package arkanoid;

import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Juego extends Canvas {

    Pelota pelota = new Pelota(300, 400);
    Nave nave = new Nave(260, 750);

    public Juego(){
        // Control ratón
        this.addMouseListener(new MouseAdapter(){
            public void mouseMoved(MouseEvent e){
                // La nave sigue la X del ratón
                nave.moverA(e.getX() - (nave.ancho / 2));
            }
        });

        // Control teclado
        this.addKeyListener(new KeyAdapter(){
            public void keyPressed(KeyEvent e){
                if(e.getKeyCode() == KeyEvent.VK_LEFT) nave.moverA(nave.x - 20);
                if(e.getKeyCode() == KeyEvent.VK_RIGHT) nave.moverA(nave.x + 20);
            }
        });
    }

    public void bucle() {
        while(true){
            pelota.mover(); // La pelota smp se mueve
            repaint();

            try {
                Thread.sleep(1000 / 60);
            }  catch (Exception e) {}
        }
    }
}
