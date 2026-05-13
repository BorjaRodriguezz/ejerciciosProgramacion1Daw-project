package cap09.ejercicios.simulacroGimnasio.controladores;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import cap09.ejercicios.simulacroGimnasio.modelo.Gimnasio;


public class ControladorGimnasio {
	private static String nombreTabla = "gimnasio";

	public static List<Gimnasio> findAll(){
		List<Gimnasio> l = new ArrayList<Gimnasio>();
		
		try {
			ResultSet rs = ConnectionManager.getConexion().createStatement().executeQuery("select * from " + nombreTabla);
			
			while(rs.next()) {
				Gimnasio c = getEntidadFromResultSet(rs);
				l.add(c);
			}
				
		} catch(SQLException e) {
			e.printStackTrace();
		}
		return l;
	}
	
	private static Gimnasio getEntidadFromResultSet (ResultSet rs) throws SQLException {
		Gimnasio g = new Gimnasio();
		g.setId(rs.getInt("id"));
		g.setDescripcion(rs.getString("descripcion"));
		return g;
	}
}
