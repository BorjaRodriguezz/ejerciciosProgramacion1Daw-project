package cap09.ejercicios.simulacroGimnasio.controladores;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import cap09.ejercicios.simulacroGimnasio.modelo.Localidad;

public class ControladorLocalidad {

	private static String nombreTabla = "localidad";
	
	public static List<Localidad> findLocalidad() {
		List<Localidad> list = new ArrayList<Localidad>();
		
		try {
			ResultSet rs = ConnectionManager.getConexion().createStatement().executeQuery(
					"select * from " + nombreTabla);
			while(rs.next()) {
				Localidad l = getEntidadFromResultSet(rs);
				list.add(l);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	
	private static Localidad getEntidadFromResultSet(ResultSet rs) throws SQLException {
		Localidad l = new Localidad();
		l.setId(rs.getInt("id"));
		l.setLocalidad(rs.getString("localidad"));
		return l;
	}
}
