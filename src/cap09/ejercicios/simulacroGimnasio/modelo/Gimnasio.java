package cap09.ejercicios.simulacroGimnasio.modelo;

public class Gimnasio {

	private int id;
	private String descripcion;
	
	
	// Constructores
	
	public Gimnasio() {
		super();
	}

	public Gimnasio(int id, String descripcion) {
		super();
		this.id = id;
		this.descripcion = descripcion;
	}
	
	// Getter y Setter
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	// To String
	
	@Override
	public String toString() {
		return descripcion;
	}
	
}
