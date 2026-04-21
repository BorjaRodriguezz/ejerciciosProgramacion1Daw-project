package cap09.ejercicios.ej02_GestionMVCCliente.controlador;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import cap09.ejercicios.ej02_GestionMVCCliente.modelo.Cliente;

public class ControladorCliente {
	
	// Devuelve el primer registro de la tabla cliente.
	public static Cliente getPrimero() {
		Cliente c = null;
		try {
			Connection conn = ConnectionManager.getConnection();
			Statement s = conn.createStatement();
			ResultSet rs = s.executeQuery("select * from tutorialjavacoches.cliente "
					+ "order by id asc limit 1");
			
			if (rs.next()) {
				c = new Cliente();
				c.setId(rs.getInt("id"));
				c.setNombre(rs.getString("nombre"));
				c.setApellidos(rs.getString("apellidos"));
				c.setLocalidad(rs.getString("localidad"));
				c.setDni(rs.getString("dniNie"));
				java.sql.Date sqlDate = rs.getDate("fechaNac");
				java.util.Date utilDate = new java.util.Date(sqlDate.getTime());
				c.setFechaNac(utilDate);
				c.setActivo(rs.getBoolean("activo"));
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return c;
	}
}
