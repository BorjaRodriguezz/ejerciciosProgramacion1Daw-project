package cap09.ejercicios.simulacroGimnasio.modelo;

public class Localidad {

	private int id;
	private String localidad;
	
	// Constructores
	
	public Localidad() {
		super();
	}

	public Localidad(int id, String localidad) {
		super();
		this.id = id;
		this.localidad = localidad;
	}

	// Getter y Setter
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getLocalidad() {
		return localidad;
	}

	public void setLocalidad(String localidad) {
		this.localidad = localidad;
	}

	// To String
	
	@Override
	public String toString() {
		return localidad;
	}
	
	
}
