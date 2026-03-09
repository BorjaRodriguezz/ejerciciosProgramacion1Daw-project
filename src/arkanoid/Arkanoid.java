package arkanoid;

import javax.swing.*;
import java.awt.*;

public class Arkanoid extends Canvas {

    // Tamaño de la pantalla
    public static final int ancho = 600;
    public static final int alto = 800;

    public Arkanoid() {
        // Creamos la ventana JFrame
        JFrame ventana = new JFrame("Arkanoid");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Configuramos el canvas
        this.setPreferredSize(new Dimension(ancho, alto));
        ventana.add(this);
        ventana.pack();
        ventana.setVisible(true);
    }
}
