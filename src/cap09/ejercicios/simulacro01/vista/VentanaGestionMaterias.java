package cap09.ejercicios.simulacro01.vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import cap09.ejercicios.simulacro01.controladores.ControladorCentro;
import cap09.ejercicios.simulacro01.controladores.ControladorMateria;
import cap09.ejercicios.simulacro01.controladores.ControladorNivel;
import cap09.ejercicios.simulacro01.modelo.CentroEducativo;
import cap09.ejercicios.simulacro01.modelo.Materia;
import cap09.ejercicios.simulacro01.modelo.Nivel;

import java.awt.GridBagLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Font;
import java.awt.Insets;
import javax.swing.JComboBox;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.awt.event.ActionEvent;

public class VentanaGestionMaterias extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField jtfId;
	private JTextField jtfNombre;
	private JTextField jtfCodigo;
	private JTextField jtfUrlClassroom;
	private JTextField jtfFechaInicio;
	JComboBox<CentroEducativo> jcbCentro;
	JComboBox<Nivel> jcbNivel;
	JComboBox<Materia> jcbMateria;
	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
	JCheckBox checkAdmiteMatricula;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaGestionMaterias frame = new VentanaGestionMaterias();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public VentanaGestionMaterias() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 524, 372);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		GridBagLayout gbl_contentPane = new GridBagLayout();
		gbl_contentPane.columnWidths = new int[]{0, 0, 0, 0, 0};
		gbl_contentPane.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
		gbl_contentPane.columnWeights = new double[]{0.0, 1.0, 0.0, 0.0, Double.MIN_VALUE};
		gbl_contentPane.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		contentPane.setLayout(gbl_contentPane);
		
		JLabel titulo = new JLabel("Gestión de Materias");
		titulo.setFont(new Font("Tahoma", Font.BOLD, 13));
		titulo.setHorizontalAlignment(SwingConstants.CENTER);
		GridBagConstraints gbc_titulo = new GridBagConstraints();
		gbc_titulo.gridwidth = 3;
		gbc_titulo.insets = new Insets(0, 0, 5, 5);
		gbc_titulo.gridx = 0;
		gbc_titulo.gridy = 0;
		contentPane.add(titulo, gbc_titulo);
		
		JLabel labCentro = new JLabel("Centro:");
		labCentro.setFont(new Font("Tahoma", Font.BOLD, 10));
		labCentro.setHorizontalAlignment(SwingConstants.CENTER);
		GridBagConstraints gbc_labCentro = new GridBagConstraints();
		gbc_labCentro.anchor = GridBagConstraints.EAST;
		gbc_labCentro.insets = new Insets(0, 0, 5, 5);
		gbc_labCentro.gridx = 0;
		gbc_labCentro.gridy = 1;
		contentPane.add(labCentro, gbc_labCentro);
		
		jcbCentro = new JComboBox();
		GridBagConstraints gbc_comboBoxCentro = new GridBagConstraints();
		gbc_comboBoxCentro.insets = new Insets(0, 0, 5, 5);
		gbc_comboBoxCentro.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBoxCentro.gridx = 1;
		gbc_comboBoxCentro.gridy = 1;
		contentPane.add(jcbCentro, gbc_comboBoxCentro);
		jcbCentro.removeAllItems();
		
		JButton btnCargarNiveles = new JButton("Cargar niveles");
		btnCargarNiveles.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cargarNivelesDeCentro();
			}
		});
		btnCargarNiveles.setFont(new Font("Tahoma", Font.BOLD, 10));
		GridBagConstraints gbc_btnCargarNiveles = new GridBagConstraints();
		gbc_btnCargarNiveles.insets = new Insets(0, 0, 5, 5);
		gbc_btnCargarNiveles.gridx = 2;
		gbc_btnCargarNiveles.gridy = 1;
		contentPane.add(btnCargarNiveles, gbc_btnCargarNiveles);
		
		JLabel labNivel = new JLabel("Nivel:");
		labNivel.setFont(new Font("Tahoma", Font.BOLD, 10));
		GridBagConstraints gbc_labNivel = new GridBagConstraints();
		gbc_labNivel.anchor = GridBagConstraints.EAST;
		gbc_labNivel.insets = new Insets(0, 0, 5, 5);
		gbc_labNivel.gridx = 0;
		gbc_labNivel.gridy = 2;
		contentPane.add(labNivel, gbc_labNivel);
		
		jcbNivel = new JComboBox();
		GridBagConstraints gbc_comboBoxNivel = new GridBagConstraints();
		gbc_comboBoxNivel.insets = new Insets(0, 0, 5, 5);
		gbc_comboBoxNivel.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBoxNivel.gridx = 1;
		gbc_comboBoxNivel.gridy = 2;
		contentPane.add(jcbNivel, gbc_comboBoxNivel);
		
		JButton btnCargarMaterias = new JButton("Cargar materias");
		btnCargarMaterias.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cargarMaterias();
			}
		});
		btnCargarMaterias.setFont(new Font("Tahoma", Font.BOLD, 10));
		GridBagConstraints gbc_btnCargarMaterias = new GridBagConstraints();
		gbc_btnCargarMaterias.insets = new Insets(0, 0, 5, 5);
		gbc_btnCargarMaterias.gridx = 2;
		gbc_btnCargarMaterias.gridy = 2;
		contentPane.add(btnCargarMaterias, gbc_btnCargarMaterias);
		
		JLabel labMateria = new JLabel("Materia:");
		labMateria.setFont(new Font("Tahoma", Font.BOLD, 10));
		GridBagConstraints gbc_labMateria = new GridBagConstraints();
		gbc_labMateria.anchor = GridBagConstraints.EAST;
		gbc_labMateria.insets = new Insets(0, 0, 5, 5);
		gbc_labMateria.gridx = 0;
		gbc_labMateria.gridy = 3;
		contentPane.add(labMateria, gbc_labMateria);
		
		jcbMateria = new JComboBox();
		GridBagConstraints gbc_comboBoxMateria = new GridBagConstraints();
		gbc_comboBoxMateria.insets = new Insets(0, 0, 5, 5);
		gbc_comboBoxMateria.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBoxMateria.gridx = 1;
		gbc_comboBoxMateria.gridy = 3;
		contentPane.add(jcbMateria, gbc_comboBoxMateria);
		
		JButton btnVerMateria = new JButton("Ver materias");
		btnVerMateria.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cargarDatosMateria();
			}
		});
		btnVerMateria.setFont(new Font("Tahoma", Font.BOLD, 10));
		GridBagConstraints gbc_btnVerMateria = new GridBagConstraints();
		gbc_btnVerMateria.insets = new Insets(0, 0, 5, 5);
		gbc_btnVerMateria.gridx = 2;
		gbc_btnVerMateria.gridy = 3;
		contentPane.add(btnVerMateria, gbc_btnVerMateria);
		
		JLabel labDatos = new JLabel("Datos de la materia");
		labDatos.setFont(new Font("Tahoma", Font.BOLD, 11));
		labDatos.setHorizontalAlignment(SwingConstants.CENTER);
		GridBagConstraints gbc_labDatos = new GridBagConstraints();
		gbc_labDatos.insets = new Insets(0, 0, 5, 5);
		gbc_labDatos.gridx = 1;
		gbc_labDatos.gridy = 4;
		contentPane.add(labDatos, gbc_labDatos);
		
		JLabel labId = new JLabel("id:");
		labId.setFont(new Font("Tahoma", Font.BOLD, 10));
		GridBagConstraints gbc_labId = new GridBagConstraints();
		gbc_labId.anchor = GridBagConstraints.EAST;
		gbc_labId.insets = new Insets(0, 0, 5, 5);
		gbc_labId.gridx = 0;
		gbc_labId.gridy = 5;
		contentPane.add(labId, gbc_labId);
		
		jtfId = new JTextField();
		jtfId.setEnabled(false);
		GridBagConstraints gbc_jtfId = new GridBagConstraints();
		gbc_jtfId.gridwidth = 3;
		gbc_jtfId.insets = new Insets(0, 0, 5, 0);
		gbc_jtfId.fill = GridBagConstraints.HORIZONTAL;
		gbc_jtfId.gridx = 1;
		gbc_jtfId.gridy = 5;
		contentPane.add(jtfId, gbc_jtfId);
		jtfId.setColumns(10);
		
		JLabel labNombre = new JLabel("Nombre:");
		labNombre.setFont(new Font("Tahoma", Font.BOLD, 10));
		GridBagConstraints gbc_labNombre = new GridBagConstraints();
		gbc_labNombre.anchor = GridBagConstraints.EAST;
		gbc_labNombre.insets = new Insets(0, 0, 5, 5);
		gbc_labNombre.gridx = 0;
		gbc_labNombre.gridy = 6;
		contentPane.add(labNombre, gbc_labNombre);
		
		jtfNombre = new JTextField();
		GridBagConstraints gbc_jtfNombre = new GridBagConstraints();
		gbc_jtfNombre.gridwidth = 3;
		gbc_jtfNombre.insets = new Insets(0, 0, 5, 0);
		gbc_jtfNombre.fill = GridBagConstraints.HORIZONTAL;
		gbc_jtfNombre.gridx = 1;
		gbc_jtfNombre.gridy = 6;
		contentPane.add(jtfNombre, gbc_jtfNombre);
		jtfNombre.setColumns(10);
		
		JLabel labCodigo = new JLabel("Código:");
		labCodigo.setFont(new Font("Tahoma", Font.BOLD, 10));
		GridBagConstraints gbc_labCodigo = new GridBagConstraints();
		gbc_labCodigo.anchor = GridBagConstraints.EAST;
		gbc_labCodigo.insets = new Insets(0, 0, 5, 5);
		gbc_labCodigo.gridx = 0;
		gbc_labCodigo.gridy = 7;
		contentPane.add(labCodigo, gbc_labCodigo);
		
		jtfCodigo = new JTextField();
		GridBagConstraints gbc_jtfCodigo = new GridBagConstraints();
		gbc_jtfCodigo.gridwidth = 3;
		gbc_jtfCodigo.insets = new Insets(0, 0, 5, 0);
		gbc_jtfCodigo.fill = GridBagConstraints.HORIZONTAL;
		gbc_jtfCodigo.gridx = 1;
		gbc_jtfCodigo.gridy = 7;
		contentPane.add(jtfCodigo, gbc_jtfCodigo);
		jtfCodigo.setColumns(10);
		
		JLabel labUrl = new JLabel("URL Classroom:");
		labUrl.setFont(new Font("Tahoma", Font.BOLD, 10));
		GridBagConstraints gbc_labUrl = new GridBagConstraints();
		gbc_labUrl.anchor = GridBagConstraints.EAST;
		gbc_labUrl.insets = new Insets(0, 0, 5, 5);
		gbc_labUrl.gridx = 0;
		gbc_labUrl.gridy = 8;
		contentPane.add(labUrl, gbc_labUrl);
		
		jtfUrlClassroom = new JTextField();
		GridBagConstraints gbc_jtfUrlClassroom = new GridBagConstraints();
		gbc_jtfUrlClassroom.gridwidth = 3;
		gbc_jtfUrlClassroom.insets = new Insets(0, 0, 5, 0);
		gbc_jtfUrlClassroom.fill = GridBagConstraints.HORIZONTAL;
		gbc_jtfUrlClassroom.gridx = 1;
		gbc_jtfUrlClassroom.gridy = 8;
		contentPane.add(jtfUrlClassroom, gbc_jtfUrlClassroom);
		jtfUrlClassroom.setColumns(10);
		
		JLabel labFechaIni = new JLabel("Fecha Inicio:");
		labFechaIni.setFont(new Font("Tahoma", Font.BOLD, 10));
		GridBagConstraints gbc_labFechaIni = new GridBagConstraints();
		gbc_labFechaIni.anchor = GridBagConstraints.EAST;
		gbc_labFechaIni.insets = new Insets(0, 0, 5, 5);
		gbc_labFechaIni.gridx = 0;
		gbc_labFechaIni.gridy = 9;
		contentPane.add(labFechaIni, gbc_labFechaIni);
		
		jtfFechaInicio = new JTextField();
		GridBagConstraints gbc_jtfFechaInicio = new GridBagConstraints();
		gbc_jtfFechaInicio.gridwidth = 3;
		gbc_jtfFechaInicio.insets = new Insets(0, 0, 5, 0);
		gbc_jtfFechaInicio.fill = GridBagConstraints.HORIZONTAL;
		gbc_jtfFechaInicio.gridx = 1;
		gbc_jtfFechaInicio.gridy = 9;
		contentPane.add(jtfFechaInicio, gbc_jtfFechaInicio);
		jtfFechaInicio.setColumns(10);
		
		checkAdmiteMatricula = new JCheckBox("");
		GridBagConstraints gbc_chckbxNewCheckBox = new GridBagConstraints();
		gbc_chckbxNewCheckBox.anchor = GridBagConstraints.EAST;
		gbc_chckbxNewCheckBox.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxNewCheckBox.gridx = 0;
		gbc_chckbxNewCheckBox.gridy = 10;
		contentPane.add(checkAdmiteMatricula, gbc_chckbxNewCheckBox);
		
		JLabel lblNewLabel_6 = new JLabel("Admite matrícula");
		lblNewLabel_6.setFont(new Font("Tahoma", Font.BOLD, 10));
		GridBagConstraints gbc_lblNewLabel_6 = new GridBagConstraints();
		gbc_lblNewLabel_6.anchor = GridBagConstraints.WEST;
		gbc_lblNewLabel_6.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel_6.gridx = 1;
		gbc_lblNewLabel_6.gridy = 10;
		contentPane.add(lblNewLabel_6, gbc_lblNewLabel_6);
		
		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.setFont(new Font("Tahoma", Font.BOLD, 10));
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				guardarMateria();
			}
		});
		GridBagConstraints gbc_btnGuardar = new GridBagConstraints();
		gbc_btnGuardar.gridwidth = 4;
		gbc_btnGuardar.gridx = 0;
		gbc_btnGuardar.gridy = 11;
		contentPane.add(btnGuardar, gbc_btnGuardar);

		cargarListaCentros();
	}
	
	private void cargarListaCentros() {
		List<CentroEducativo> lista = ControladorCentro.findAll();
		for(CentroEducativo c : lista) {
			this.jcbCentro.addItem(c);
		}
	}
	
	private void cargarNivelesDeCentro() {
		CentroEducativo c = (CentroEducativo) this.jcbCentro.getSelectedItem();
		this.jcbNivel.removeAllItems();
		List<Nivel> niveles = ControladorNivel.findAllNivel(c.getId());
		for(Nivel n : niveles) {
			this.jcbNivel.addItem(n);
		}
	}
	
	private void cargarMaterias() {
		Nivel n = (Nivel) this.jcbNivel.getSelectedItem();
		this.jcbMateria.removeAllItems();
		List<Materia> materias = ControladorMateria.findAllByIdNivel(n.getId());
		for(Materia m : materias) {
			this.jcbMateria.addItem(m);
		}
	}
	
	private void cargarDatosMateria() {
		Materia m = (Materia) this.jcbMateria.getSelectedItem();
		
		if(m != null) {
			this.jtfId.setText("" + m.getId());
			this.jtfCodigo.setText(m.getCodigo());
			this.jtfNombre.setText(m.getNombre());
			this.jtfUrlClassroom.setText(m.getUrlClassroom());
			this.jtfFechaInicio.setText(sdf.format(m.getFechaInicio()));
			this.checkAdmiteMatricula.setSelected(m.isAdmiteMatricula());
		}
	}
	
	private void guardarMateria() {
		
		if (!isCodigoValido()) {
			JOptionPane.showMessageDialog(null, "El código indicado no tiene al menos tres letras");
			return;
		}
		
		if (!isUrlValida()) {
			JOptionPane.showMessageDialog(null, "La url debe comenzar por http o https");
			return;
		}
		
		Materia m = new Materia();
		
		m.setId(Integer.parseInt(this.jtfId.getText()));
		m.setCodigo(this.jtfCodigo.getText());
		m.setNombre(this.jtfNombre.getText());
		m.setUrlClassroom(this.jtfUrlClassroom.getText());
		try {
			m.setFechaInicio(sdf.parse(this.jtfFechaInicio.getText()));
		} catch (ParseException e) {
			e.printStackTrace();
		}
		m.setAdmiteMatricula(this.checkAdmiteMatricula.isSelected());
		
		if (ControladorMateria.modificar(m) == 1) {
			JOptionPane.showMessageDialog(null, "Modificado correctamente");
		}
		else {
			JOptionPane.showMessageDialog(null, "NO se ha modificado correctamente");			
		}
	}
	
	/**
	 * 
	 * @return
	 */
	private boolean isCodigoValido () {
		String codigo = this.jtfCodigo.getText();
		int contLetras = 0;
		
		for (int i = 0; i < codigo.length(); i++) {
			if (Character.isLetter(codigo.charAt(i))) {
				contLetras++;
			}
		}
		
		if (contLetras > 2) {
			return true;
		}
		return false;
	}
	
	private boolean isUrlValida() {
		String url = this.jtfUrlClassroom.getText().toUpperCase();
		if (url.startsWith("HTTP") || url.startsWith("HTTPS")) {
			return true;
		}
		return false;
	}

}
