package cap09.ejercicios.bloque01;

import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class VentanaCRUDCoche extends JFrame {

    // 1º - Componentes gráficos
    private JTextField jtfId, jtfIdFabricante, jtfBastidor, jtfModelo, jtfColor;
    private JButton btnPrimero, btnAnterior, btnSiguiente, btnUltimo, btnNuevo, btnGuardar, btnEliminar;

    private Connection conexion;

    public VentanaCRUDCoche() {
        super("CRUD Tabla Coche");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500, 300);
        this.setLayout(new GridBagLayout());

        conectarBD();
        inicializarComponentes();

        // 3º - Al iniciar, cargar el primer registro
        cargarPrimerRegistro();
    }

    private void conectarBD() {
        try {
            // Ajusta aquí tu puerto (ej. 3330) y credenciales
            String url = "jdbc:mysql://localhost:3330/tutorialjavacoches?serverTimezone=Europe/Madrid";
            conexion = DriverManager.getConnection(url, "root", "1234");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error de conexión: " + e.getMessage());
        }
    }

    private void inicializarComponentes() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- Creación de los JTextField ---
        jtfId = new JTextField(15);
        jtfId.setEditable(false); // El ID no debe ser editable a mano
        jtfIdFabricante = new JTextField(15);
        jtfBastidor = new JTextField(15);
        jtfModelo = new JTextField(15);
        jtfColor = new JTextField(15);

        // Añadimos etiquetas y campos a la ventana
        gbc.gridx = 0;
        gbc.gridy = 0;
        this.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1;
        this.add(jtfId, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        this.add(new JLabel("ID Fabricante:"), gbc);
        gbc.gridx = 1;
        this.add(jtfIdFabricante, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        this.add(new JLabel("Bastidor:"), gbc);
        gbc.gridx = 1;
        this.add(jtfBastidor, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        this.add(new JLabel("Modelo:"), gbc);
        gbc.gridx = 1;
        this.add(jtfModelo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        this.add(new JLabel("Color:"), gbc);
        gbc.gridx = 1;
        this.add(jtfColor, gbc);

        // --- Creación de los Botones ---
        JPanel panelBotonesNav = new JPanel(new FlowLayout());
        btnPrimero = new JButton("<<");
        btnAnterior = new JButton("<");
        btnSiguiente = new JButton(">");
        btnUltimo = new JButton(">>");

        panelBotonesNav.add(btnPrimero);
        panelBotonesNav.add(btnAnterior);
        panelBotonesNav.add(btnSiguiente);
        panelBotonesNav.add(btnUltimo);

        JPanel panelBotonesAccion = new JPanel(new FlowLayout());
        btnNuevo = new JButton("Nuevo");
        btnGuardar = new JButton("Guardar");
        btnEliminar = new JButton("Eliminar");

        panelBotonesAccion.add(btnNuevo);
        panelBotonesAccion.add(btnGuardar);
        panelBotonesAccion.add(btnEliminar);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        this.add(panelBotonesNav, gbc);
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        this.add(panelBotonesAccion, gbc);

        // 6º - Configurar ToolTips
        btnPrimero.setToolTipText("Cargar primer registro");
        btnAnterior.setToolTipText("Cargar registro anterior");
        btnSiguiente.setToolTipText("Cargar siguiente registro");
        btnUltimo.setToolTipText("Cargar último registro");
        btnNuevo.setToolTipText("Crear un nuevo registro en blanco");
        btnGuardar.setToolTipText("Guardar o actualizar el registro");
        btnEliminar.setToolTipText("Eliminar este registro");

        // --- Listeners de los botones ---
        btnPrimero.addActionListener(e -> cargarPrimerRegistro());
        btnUltimo.addActionListener(e -> cargarUltimoRegistro());
        btnAnterior.addActionListener(e -> cargarRegistroAnterior());
        btnSiguiente.addActionListener(e -> cargarRegistroSiguiente());
        btnNuevo.addActionListener(e -> limpiarCampos()); // 7º
        btnGuardar.addActionListener(e -> guardarRegistro()); // 8º
        btnEliminar.addActionListener(e -> eliminarRegistro()); // 9º
    }

    // --- LÓGICA DE NAVEGACIÓN (2º, 3º) ---

    private boolean cargarRegistro(String query) {
        try {
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(query);
            if (rs.next()) {
                jtfId.setText(String.valueOf(rs.getInt("id")));
                jtfIdFabricante.setText(String.valueOf(rs.getInt("idfabricante")));
                jtfBastidor.setText(rs.getString("bastidor"));
                jtfModelo.setText(rs.getString("modelo"));
                jtfColor.setText(rs.getString("color"));

                comprobarEstadoBotones(); // 4º y 5º
                return true;
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private void cargarPrimerRegistro() {
        cargarRegistro("SELECT * FROM coche ORDER BY id ASC LIMIT 1");
    }

    private void cargarUltimoRegistro() {
        cargarRegistro("SELECT * FROM coche ORDER BY id DESC LIMIT 1");
    }

    private boolean cargarRegistroAnterior() {
        if (jtfId.getText().isEmpty())
            return false;
        int idActual = Integer.parseInt(jtfId.getText());
        return cargarRegistro("SELECT * FROM coche WHERE id < " + idActual + " ORDER BY id DESC LIMIT 1");
    }

    private boolean cargarRegistroSiguiente() {
        if (jtfId.getText().isEmpty())
            return false;
        int idActual = Integer.parseInt(jtfId.getText());
        return cargarRegistro("SELECT * FROM coche WHERE id > " + idActual + " ORDER BY id ASC LIMIT 1");
    }

    // 4º y 5º - Deshabilitar botones lógicamente
    private void comprobarEstadoBotones() {
        if (jtfId.getText().isEmpty()) {
            btnPrimero.setEnabled(false);
            btnAnterior.setEnabled(false);
            btnSiguiente.setEnabled(false);
            btnUltimo.setEnabled(false);
            return;
        }
        int idActual = Integer.parseInt(jtfId.getText());

        try {
            Statement st = conexion.createStatement();
            // Comprobar si hay menores (Anterior/Primero)
            ResultSet rsPrev = st.executeQuery("SELECT count(*) FROM coche WHERE id < " + idActual);
            rsPrev.next();
            boolean hayAnteriores = rsPrev.getInt(1) > 0;
            btnPrimero.setEnabled(hayAnteriores);
            btnAnterior.setEnabled(hayAnteriores);

            // Comprobar si hay mayores (Siguiente/Último)
            ResultSet rsNext = st.executeQuery("SELECT count(*) FROM coche WHERE id > " + idActual);
            rsNext.next();
            boolean haySiguientes = rsNext.getInt(1) > 0;
            btnSiguiente.setEnabled(haySiguientes);
            btnUltimo.setEnabled(haySiguientes);

            st.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 7º - Botón Nuevo
    private void limpiarCampos() {
        jtfId.setText("");
        jtfIdFabricante.setText("");
        jtfBastidor.setText("");
        jtfModelo.setText("");
        jtfColor.setText("");
        comprobarEstadoBotones(); // Deshabilita navegación porque no hay ID
    }

    // 8º - Botón Guardar (Insertar o Actualizar)
    private void guardarRegistro() {
        try {
            if (jtfId.getText().trim().isEmpty()) {
                // INSERCIÓN (Calculando el nuevo ID como en tu ejercicio anterior)
                int nuevoId = 1;
                Statement stMax = conexion.createStatement();
                ResultSet rsMax = stMax.executeQuery("SELECT MAX(id) FROM coche");
                if (rsMax.next()) {
                    nuevoId = rsMax.getInt(1) + 1;
                }
                stMax.close();

                String query = "INSERT INTO coche (id, idfabricante, bastidor, modelo, color) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement pst = conexion.prepareStatement(query);
                pst.setInt(1, nuevoId);
                pst.setInt(2, Integer.parseInt(jtfIdFabricante.getText()));
                pst.setString(3, jtfBastidor.getText());
                pst.setString(4, jtfModelo.getText());
                pst.setString(5, jtfColor.getText());

                pst.executeUpdate();
                jtfId.setText(String.valueOf(nuevoId)); // Cargamos el nuevo ID en pantalla
                JOptionPane.showMessageDialog(this, "Registro insertado correctamente.");
                pst.close();

            } else {
                // ACTUALIZACIÓN (Update)
                String query = "UPDATE coche SET idfabricante=?, bastidor=?, modelo=?, color=? WHERE id=?";
                PreparedStatement pst = conexion.prepareStatement(query);
                pst.setInt(1, Integer.parseInt(jtfIdFabricante.getText()));
                pst.setString(2, jtfBastidor.getText());
                pst.setString(3, jtfModelo.getText());
                pst.setString(4, jtfColor.getText());
                pst.setInt(5, Integer.parseInt(jtfId.getText()));

                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Registro modificado correctamente.");
                pst.close();
            }
            comprobarEstadoBotones(); // Refrescamos los botones por si es un registro nuevo
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor, introduce números válidos en los campos ID y Fabricante.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 9º - Botón Eliminar
    private void eliminarRegistro() {
        if (jtfId.getText().isEmpty())
            return;

        int confirmacion = JOptionPane.showOptionDialog(this, "¿Seguro que deseas eliminar este coche?",
                "Confirmar Borrado",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE, null, new Object[] { "Sí", "No" }, "No");

        if (confirmacion == JOptionPane.YES_OPTION) {
            try {
                int idAEliminar = Integer.parseInt(jtfId.getText());
                String query = "DELETE FROM coche WHERE id = ?";
                PreparedStatement pst = conexion.prepareStatement(query);
                pst.setInt(1, idAEliminar);
                pst.executeUpdate();
                pst.close();

                JOptionPane.showMessageDialog(this, "Registro eliminado satisfactoriamente.");

                // Intentar cargar anterior, si no, el siguiente, si no, limpiar (vaciar)
                if (!cargarRegistroAnterior()) {
                    if (!cargarRegistroSiguiente()) {
                        limpiarCampos();
                    }
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this,
                        "Error al eliminar. Posible restricción (constraint): " + ex.getMessage(), "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new VentanaCRUDCoche().setVisible(true);
        });
    }
}
