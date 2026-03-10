package arkanoid;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Arkanoid extends JPanel implements ActionListener, MouseMotionListener, KeyListener {
    private Pelota pelota;
    private Nave nave;
    private ArrayList<Ladrillo> ladrillos;
    private Timer timer;
    private final int anchoPantalla = 600;

    public Arkanoid(){
        this.pelota = new Pelota(300, 200);
        this.nave = new Nave(250, 725);
        this.ladrillos = new ArrayList<>();

        // Registrar los listener
        addMouseMotionListener(this);
        addKeyListener(this);
        setFocusable(true); // Necesario para el teclado

        crearNivel();
        this.timer = new Timer(16, this);
        this.timer.start();
    }

    // Movimiento del ratón
    @Override
    public void mouseMoved(MouseEvent e){
        // Centramos la nave con el puntero del ratón
        int nuevaX = e.getX() - (nave.ancho / 2);
        nave.setX(nuevaX, anchoPantalla);
    }

    @Override public void mouseDragged(MouseEvent e){}

    // Movimiento teclado
    @Override
    public void keyPressed(KeyEvent e){
        int paso = 20; // Píxeles que se mueve por pulsación
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            nave.setX(nave.x - paso, anchoPantalla);
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            nave.setX(nave.x + paso, anchoPantalla);
        }
    }

    @Override public void keyReleased(KeyEvent e){}
    @Override public void keyTyped(KeyEvent e){}

    private void crearNivel() {
        Color[] colores = {Color.RED, Color.YELLOW, Color.PINK, Color.CYAN, Color.GREEN, Color.ORANGE};
        // Bucle para crear filas y columnas de ladrillos
        for (int i = 0; i < colores.length; i++){
            for (int j = 0; j < 12; j++){
                int posx = 40 + (j * 42);
                int posy = 50 + (i * 22);
                ladrillos.add(new Ladrillo(posx, posy, colores[i]));
            }
        }
    }

    protected void paintComponent(Graphics g){
        super.paintComponent(g); // Limpia la pelota
        setBackground(Color.BLACK);
        pelota.dibujar(g);
        nave.dibujar(g);
        // Dibujamos ladrillos
        for (Ladrillo l : ladrillos){
            l.dibujar(g);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        pelota.mover(); // Actualiza la posición
        repaint(); // Vuelve a llamar a paintComponent
    }

    static void main(String[] args) {
        JFrame ventana = new JFrame("Arkanoid");
        ventana.add(new Arkanoid());
        ventana.setSize(600, 800);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setResizable(false); // Para que los límites no se rompan al redimensionar
        ventana.setVisible(true);
    }

}
