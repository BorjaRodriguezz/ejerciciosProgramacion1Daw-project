package cap09.ejercicios.simulacroGimnasio.vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import cap09.ejercicios.simulacroGimnasio.controladores.ControladorAsistente;
import cap09.ejercicios.simulacroGimnasio.controladores.ControladorGimnasio;
import cap09.ejercicios.simulacroGimnasio.controladores.ControladorLocalidad;
import cap09.ejercicios.simulacroGimnasio.modelo.Asistente;
import cap09.ejercicios.simulacroGimnasio.modelo.Gimnasio;
import cap09.ejercicios.simulacroGimnasio.modelo.Localidad;

import java.awt.GridBagLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Font;
import java.awt.Insets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Ventana extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField jtfFiltro;
	private JTextField jtfId;
	private JTextField jtfDni;
	private JTextField jtfNombre;
	private JTextField jtfApellido;
	private JTextField jtfFechaDeNacimiento;
	private JTextField jtfCuotaMensual;
	JComboBox<Gimnasio> jcbGimnasio;
	JComboBox<Asistente> jcbAsistente;
	JComboBox<Localidad> jcbLocalidad;
	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
	JCheckBox checkActivo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ventana frame = new Ventana();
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
	public Ventana() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 420);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		GridBagLayout gbl_contentPane = new GridBagLayout();
		gbl_contentPane.columnWidths = new int[]{0, 179, 82, 0};
		gbl_contentPane.rowHeights = new int[]{0, 0, 0, 0, 29, -20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
		gbl_contentPane.columnWeights = new double[]{0.0, 1.0, 1.0, Double.MIN_VALUE};
		gbl_contentPane.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		contentPane.setLayout(gbl_contentPane);
		
		JLabel labGestion = new JLabel("Gestion de asistentes a gimnasio");
		labGestion.setFont(new Font("Tahoma", Font.BOLD, 13));
		GridBagConstraints gbc_labGestion = new GridBagConstraints();
		gbc_labGestion.gridwidth = 3;
		gbc_labGestion.insets = new Insets(0, 0, 5, 0);
		gbc_labGestion.gridx = 0;
		gbc_labGestion.gridy = 0;
		contentPane.add(labGestion, gbc_labGestion);
		
		JLabel labGimnasio = new JLabel("Gimnasio:");
		GridBagConstraints gbc_labGimnasio = new GridBagConstraints();
		gbc_labGimnasio.insets = new Insets(0, 0, 5, 5);
		gbc_labGimnasio.anchor = GridBagConstraints.EAST;
		gbc_labGimnasio.gridx = 0;
		gbc_labGimnasio.gridy = 1;
		contentPane.add(labGimnasio, gbc_labGimnasio);
		
		jcbGimnasio = new JComboBox();
		GridBagConstraints gbc_comboBox = new GridBagConstraints();
		gbc_comboBox.gridwidth = 2;
		gbc_comboBox.insets = new Insets(0, 0, 5, 0);
		gbc_comboBox.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBox.gridx = 1;
		gbc_comboBox.gridy = 1;
		contentPane.add(jcbGimnasio, gbc_comboBox);
		
		JLabel labFiltro = new JLabel("Filtro apellidos asistente:");
		GridBagConstraints gbc_labFiltro = new GridBagConstraints();
		gbc_labFiltro.anchor = GridBagConstraints.EAST;
		gbc_labFiltro.insets = new Insets(0, 0, 5, 5);
		gbc_labFiltro.gridx = 0;
		gbc_labFiltro.gridy = 2;
		contentPane.add(labFiltro, gbc_labFiltro);
		
		jtfFiltro = new JTextField();
		GridBagConstraints gbc_jtfFiltro = new GridBagConstraints();
		gbc_jtfFiltro.insets = new Insets(0, 0, 5, 5);
		gbc_jtfFiltro.fill = GridBagConstraints.HORIZONTAL;
		gbc_jtfFiltro.gridx = 1;
		gbc_jtfFiltro.gridy = 2;
		contentPane.add(jtfFiltro, gbc_jtfFiltro);
		jtfFiltro.setColumns(10);
		
		JButton btnFiltrarAsistentes = new JButton("Filtrar asistentes");
		btnFiltrarAsistentes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				filtrarAsistentes();
			}
		});
		GridBagConstraints gbc_btnFiltrarAsistentes = new GridBagConstraints();
		gbc_btnFiltrarAsistentes.insets = new Insets(0, 0, 5, 0);
		gbc_btnFiltrarAsistentes.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnFiltrarAsistentes.gridx = 2;
		gbc_btnFiltrarAsistentes.gridy = 2;
		contentPane.add(btnFiltrarAsistentes, gbc_btnFiltrarAsistentes);
		
		JLabel labAsistentes = new JLabel("Asistentes filtrados:");
		GridBagConstraints gbc_labAsistentes = new GridBagConstraints();
		gbc_labAsistentes.anchor = GridBagConstraints.EAST;
		gbc_labAsistentes.insets = new Insets(0, 0, 5, 5);
		gbc_labAsistentes.gridx = 0;
		gbc_labAsistentes.gridy = 3;
		contentPane.add(labAsistentes, gbc_labAsistentes);
		
		jcbAsistente = new JComboBox();
		jcbAsistente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cargarDatosAsistente();
			}
		});
		GridBagConstraints gbc_comboBox_1 = new GridBagConstraints();
		gbc_comboBox_1.insets = new Insets(0, 0, 5, 0);
		gbc_comboBox_1.gridwidth = 2;
		gbc_comboBox_1.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBox_1.gridx = 1;
		gbc_comboBox_1.gridy = 3;
		contentPane.add(jcbAsistente, gbc_comboBox_1);
		
		JLabel labDatos = new JLabel("Datos del asistente");
		labDatos.setFont(new Font("Tahoma", Font.BOLD, 11));
		GridBagConstraints gbc_labDatos = new GridBagConstraints();
		gbc_labDatos.anchor = GridBagConstraints.SOUTH;
		gbc_labDatos.insets = new Insets(0, 0, 5, 0);
		gbc_labDatos.gridwidth = 4;
		gbc_labDatos.gridx = 0;
		gbc_labDatos.gridy = 4;
		contentPane.add(labDatos, gbc_labDatos);
		
		JLabel labId = new JLabel("Id:");
		GridBagConstraints gbc_labId = new GridBagConstraints();
		gbc_labId.anchor = GridBagConstraints.EAST;
		gbc_labId.insets = new Insets(0, 0, 5, 5);
		gbc_labId.gridx = 0;
		gbc_labId.gridy = 5;
		contentPane.add(labId, gbc_labId);
		
		jtfId = new JTextField();
		jtfId.setEnabled(false);
		GridBagConstraints gbc_jtfId = new GridBagConstraints();
		gbc_jtfId.insets = new Insets(0, 0, 5, 0);
		gbc_jtfId.gridwidth = 2;
		gbc_jtfId.fill = GridBagConstraints.HORIZONTAL;
		gbc_jtfId.gridx = 1;
		gbc_jtfId.gridy = 5;
		contentPane.add(jtfId, gbc_jtfId);
		jtfId.setColumns(10);
		
		JLabel labDNI = new JLabel("DNI/NIE/Pasaporte:");
		GridBagConstraints gbc_labDNI = new GridBagConstraints();
		gbc_labDNI.anchor = GridBagConstraints.EAST;
		gbc_labDNI.insets = new Insets(0, 0, 5, 5);
		gbc_labDNI.gridx = 0;
		gbc_labDNI.gridy = 6;
		contentPane.add(labDNI, gbc_labDNI);
		
		jtfDni = new JTextField();
		GridBagConstraints gbc_jtfDni = new GridBagConstraints();
		gbc_jtfDni.gridwidth = 2;
		gbc_jtfDni.insets = new Insets(0, 0, 5, 0);
		gbc_jtfDni.fill = GridBagConstraints.HORIZONTAL;
		gbc_jtfDni.gridx = 1;
		gbc_jtfDni.gridy = 6;
		contentPane.add(jtfDni, gbc_jtfDni);
		jtfDni.setColumns(10);
		
		JLabel labLocalidad = new JLabel("Localidad:");
		GridBagConstraints gbc_labLocalidad = new GridBagConstraints();
		gbc_labLocalidad.anchor = GridBagConstraints.EAST;
		gbc_labLocalidad.insets = new Insets(0, 0, 5, 5);
		gbc_labLocalidad.gridx = 0;
		gbc_labLocalidad.gridy = 7;
		contentPane.add(labLocalidad, gbc_labLocalidad);
		
		jcbLocalidad = new JComboBox();
		GridBagConstraints gbc_comboBox_2 = new GridBagConstraints();
		gbc_comboBox_2.gridwidth = 2;
		gbc_comboBox_2.insets = new Insets(0, 0, 5, 0);
		gbc_comboBox_2.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBox_2.gridx = 1;
		gbc_comboBox_2.gridy = 7;
		contentPane.add(jcbLocalidad, gbc_comboBox_2);
		
		JLabel labNombre = new JLabel("Nombre:");
		GridBagConstraints gbc_labNombre = new GridBagConstraints();
		gbc_labNombre.anchor = GridBagConstraints.EAST;
		gbc_labNombre.insets = new Insets(0, 0, 5, 5);
		gbc_labNombre.gridx = 0;
		gbc_labNombre.gridy = 8;
		contentPane.add(labNombre, gbc_labNombre);
		
		jtfNombre = new JTextField();
		GridBagConstraints gbc_jtfNombre = new GridBagConstraints();
		gbc_jtfNombre.gridwidth = 2;
		gbc_jtfNombre.insets = new Insets(0, 0, 5, 0);
		gbc_jtfNombre.fill = GridBagConstraints.HORIZONTAL;
		gbc_jtfNombre.gridx = 1;
		gbc_jtfNombre.gridy = 8;
		contentPane.add(jtfNombre, gbc_jtfNombre);
		jtfNombre.setColumns(10);
		
		JLabel labApellido = new JLabel("Apellido:");
		GridBagConstraints gbc_labApellido = new GridBagConstraints();
		gbc_labApellido.anchor = GridBagConstraints.EAST;
		gbc_labApellido.insets = new Insets(0, 0, 5, 5);
		gbc_labApellido.gridx = 0;
		gbc_labApellido.gridy = 9;
		contentPane.add(labApellido, gbc_labApellido);
		
		jtfApellido = new JTextField();
		GridBagConstraints gbc_jtfApellido = new GridBagConstraints();
		gbc_jtfApellido.gridwidth = 2;
		gbc_jtfApellido.insets = new Insets(0, 0, 5, 0);
		gbc_jtfApellido.fill = GridBagConstraints.HORIZONTAL;
		gbc_jtfApellido.gridx = 1;
		gbc_jtfApellido.gridy = 9;
		contentPane.add(jtfApellido, gbc_jtfApellido);
		jtfApellido.setColumns(10);
		
		checkActivo = new JCheckBox("");
		GridBagConstraints gbc_chckbxNewCheckBox = new GridBagConstraints();
		gbc_chckbxNewCheckBox.anchor = GridBagConstraints.EAST;
		gbc_chckbxNewCheckBox.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxNewCheckBox.gridx = 0;
		gbc_chckbxNewCheckBox.gridy = 10;
		contentPane.add(checkActivo, gbc_chckbxNewCheckBox);
		
		JLabel labActivo = new JLabel("Activo");
		GridBagConstraints gbc_labActivo = new GridBagConstraints();
		gbc_labActivo.anchor = GridBagConstraints.WEST;
		gbc_labActivo.insets = new Insets(0, 0, 5, 5);
		gbc_labActivo.gridx = 1;
		gbc_labActivo.gridy = 10;
		contentPane.add(labActivo, gbc_labActivo);
		
		JLabel labFechaDeNacimiento = new JLabel("Fecha de nacimiento");
		GridBagConstraints gbc_labFechaDeNacimiento = new GridBagConstraints();
		gbc_labFechaDeNacimiento.anchor = GridBagConstraints.EAST;
		gbc_labFechaDeNacimiento.insets = new Insets(0, 0, 5, 5);
		gbc_labFechaDeNacimiento.gridx = 0;
		gbc_labFechaDeNacimiento.gridy = 11;
		contentPane.add(labFechaDeNacimiento, gbc_labFechaDeNacimiento);
		
		jtfFechaDeNacimiento = new JTextField();
		GridBagConstraints gbc_jtfFechaDeNacimiento = new GridBagConstraints();
		gbc_jtfFechaDeNacimiento.gridwidth = 2;
		gbc_jtfFechaDeNacimiento.insets = new Insets(0, 0, 5, 0);
		gbc_jtfFechaDeNacimiento.fill = GridBagConstraints.HORIZONTAL;
		gbc_jtfFechaDeNacimiento.gridx = 1;
		gbc_jtfFechaDeNacimiento.gridy = 11;
		contentPane.add(jtfFechaDeNacimiento, gbc_jtfFechaDeNacimiento);
		jtfFechaDeNacimiento.setColumns(10);
		
		JLabel labCuotaMensual = new JLabel("Cuota mensual(€):");
		GridBagConstraints gbc_labCuotaMensual = new GridBagConstraints();
		gbc_labCuotaMensual.anchor = GridBagConstraints.EAST;
		gbc_labCuotaMensual.insets = new Insets(0, 0, 5, 5);
		gbc_labCuotaMensual.gridx = 0;
		gbc_labCuotaMensual.gridy = 12;
		contentPane.add(labCuotaMensual, gbc_labCuotaMensual);
		
		jtfCuotaMensual = new JTextField();
		GridBagConstraints gbc_jtfCuotaMensual = new GridBagConstraints();
		gbc_jtfCuotaMensual.insets = new Insets(0, 0, 5, 0);
		gbc_jtfCuotaMensual.gridwidth = 2;
		gbc_jtfCuotaMensual.fill = GridBagConstraints.HORIZONTAL;
		gbc_jtfCuotaMensual.gridx = 1;
		gbc_jtfCuotaMensual.gridy = 12;
		contentPane.add(jtfCuotaMensual, gbc_jtfCuotaMensual);
		jtfCuotaMensual.setColumns(10);
		
		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				guardarAsistente();
			}
		});
		GridBagConstraints gbc_btnGuardar = new GridBagConstraints();
		gbc_btnGuardar.insets = new Insets(0, 0, 0, 5);
		gbc_btnGuardar.gridx = 1;
		gbc_btnGuardar.gridy = 14;
		contentPane.add(btnGuardar, gbc_btnGuardar);

		cargarGimnasios();
		cargarLocalidades();
	}
	
	private void cargarGimnasios() {
		List<Gimnasio> list = ControladorGimnasio.findAll();
		for (Gimnasio g : list) {
			this.jcbGimnasio.addItem(g);
		}
	}
	
	private void cargarLocalidades() {
		List<Localidad> list = ControladorLocalidad.findLocalidad();
		this.jcbLocalidad.removeAllItems();
		for(Localidad l : list) {
			this.jcbLocalidad.addItem(l);
		}
	}
	
	private void filtrarAsistentes() {
		int idGimnasioSelecionado = ((Gimnasio) this.jcbGimnasio.getSelectedItem()).getId();
		List<Asistente> list = ControladorAsistente.filterByApellidosAndGimnasio(idGimnasioSelecionado, this.jtfFiltro.getText());
		
		this.jcbAsistente.removeAllItems();
		for(Asistente a : list) {
			this.jcbAsistente.addItem(a);
		}
	}
	
	private void cargarDatosAsistente() {
		if(this.jcbAsistente.getSelectedItem() != null) {
			Asistente a = (Asistente) this.jcbAsistente.getSelectedItem();
			this.jtfId.setText("" + a.getId());
			this.jtfDni.setText(a.getDniNiePasaporte());
			
			for(int i = 0; i < this.jcbAsistente.getItemCount(); i++) {
				if(this.jcbAsistente.getItemAt(i).getId() == a.getId()) {
					this.jcbAsistente.setSelectedIndex(i);
				}
			}
			
			this.jtfNombre.setText(a.getNombre());
			this.jtfApellido.setText(a.getApellidos());
			this.checkActivo.setSelected(a.isActivo());
			this.jtfCuotaMensual.setText("" + a.getCuotaMensual());
			String strFechaNac = (a.getFechaNacimiento() != null)? sdf.format(a.getFechaNacimiento()) : "";
			this.jtfFechaDeNacimiento.setText(strFechaNac);
		}
	}
	
	private void guardarAsistente() {
		try {
			if (!isDniValido()) {
				JOptionPane.showMessageDialog(null, "El dni/nie/pasaporte no es válido. Debe contente 8 dígitos contiguos");
				return;
			}
			
			if (!isFechaNacimientoValida()) {
				JOptionPane.showMessageDialog(null, "La fecha de nacimiento no es válida, debe ser anterior a hoy (dd/MM/yyyy)");
				return;
			}
			
			if (!isCuotaMensualValida()) {
				JOptionPane.showMessageDialog(null, "La cuota mensual debe ser numérica");
				return;
			}
			
			
			// Guardado del asistente
			Asistente a  = new Asistente();
			
			a.setId(Integer.parseInt(this.jtfId.getText()));
			a.setDniNiePasaporte(this.jtfDni.getText());
			a.setIdLocalidad( ((Localidad) this.jcbLocalidad.getSelectedItem()).getId() );
			a.setNombre(this.jtfNombre.getText());
			a.setApellidos(this.jtfApellido.getText());
			a.setActivo(this.checkActivo.isSelected());		
			
			Date nuevaFecha = (!this.jtfFechaDeNacimiento.getText().trim().equals(""))?
					sdf.parse(this.jtfFechaDeNacimiento.getText()) : null;
			a.setFechaNacimiento(nuevaFecha);
			a.setCuotaMensual(Float.parseFloat(this.jtfCuotaMensual.getText()));
			
			// Envío el producto a guardado
			if (ControladorAsistente.update(a) == 1) {
				JOptionPane.showMessageDialog(null, "Guardado correctamente");
			}
			else {
				JOptionPane.showMessageDialog(null, "NO se ha podido guardar");
			}
	
		}
		catch (Exception ex) {
			ex.printStackTrace();
		}		

	}
	
	private boolean isDniValido() {
		return this.jtfDni.getText().matches(".*[0-9]{8}.*");
	}
	
	private boolean isFechaNacimientoValida() {
		String strFechaNac = this.jtfFechaDeNacimiento.getText();
		
		if (strFechaNac.trim().equals("")) {
			return true;
		}
		
		Date fechaNac = null;
		try {
			fechaNac = sdf.parse(strFechaNac);
		}
		catch (Exception ex) {
			return false;
		}
		
		if ((new Date()).before(fechaNac)) {
			return false;
		}
		else {
			return true;
		}
	}
	
	private boolean isCuotaMensualValida () {
		try {
			Float.parseFloat(this.jtfCuotaMensual.getText());
			return true;
		}
		catch (Exception ex) {
			return false;
		}
	}

}
