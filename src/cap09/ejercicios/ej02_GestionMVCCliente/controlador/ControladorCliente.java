package cap09.ejercicios.ej02_GestionMVCCliente.controlador;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;

import cap09.ejercicios.ej02_GestionMVCCliente.modelo.Cliente;

public class ControladorCliente {
	
	/**
	 * Devuelve el primer registro de la tabla "cliente"
	 * 
	 */
	public static Cliente getPrimero() {
		return getCliente("select * from tutorialjavacoches.cliente "
				+ " order by id asc limit 1");
	}

	public static Cliente getUltimo() {
		return getCliente("select * from tutorialjavacoches.cliente "
				+ " order by id desc limit 1");
	}
	
	public static Cliente getSiguiente(int idActual) {
		return getCliente("select * from tutorialjavacoches.cliente "
				+ " where id > " + idActual + " order by id asc limit 1");
	}
	
	public static Cliente getAnterior(int idActual) {
		return getCliente("select * from tutorialjavacoches.cliente "
				+ " where id < " + idActual + " order by id desc limit 1");
	}

	/**
	 * Devuelve el primer registro de la tabla "cliente"
	 * 
	 */
	public static Cliente getCliente(String sql) {
		Cliente c = null;
		try {
			Connection conn = ConnectionManager.getConnection();
			Statement s = conn.createStatement();
			ResultSet rs = s.executeQuery(sql);
			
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
		}
		catch (Exception ex) {
			ex.printStackTrace();
		}
		return c;
	}
	
	public static int guardarCliente(Cliente c) {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			Connection conn = ConnectionManager.getConnection();
			Statement s = conn.createStatement();
			String sql = "update tutorialjavacoches.cliente set nombre='" + c.getNombre() 
					+ "', apellidos='" + c.getApellidos() + "', localidad='" + c.getLocalidad()
					+ "', dniNie='" + c.getDni() + "', fechaNac='" + sdf.format(c.getFechaNac()) 
					+ "', activo='" + ((c.isActivo())? 1 : 0) + " where id=" + c.getId();
			System.out.println("sql: " + sql);
			return s.executeUpdate(sql);
		} catch(Exception ex) {
			ex.printStackTrace();
		}
		return 0;
	}
}
