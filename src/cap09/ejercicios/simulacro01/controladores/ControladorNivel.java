package cap09.ejercicios.simulacro01.controladores;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import cap09.ejercicios.simulacro01.modelo.Nivel;

public class ControladorNivel {
	public static List<Nivel> findAllNivel(int idCentro){
		List<Nivel> lista = new ArrayList<Nivel>();
		try {
			Connection conn = ConnectionManager.getConexion();
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery("select * from nivel where idCentro = " + idCentro);
			
			while (rs.next()) {
				Nivel n = new Nivel();
				n.setId(rs.getInt("id"));
				n.setDescripcion(rs.getString("descripcion"));
				n.setIdCentro(rs.getInt("idCentro"));
				lista.add(n);
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		
		return lista;
	}
}
