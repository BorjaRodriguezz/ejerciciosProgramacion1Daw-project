package cap09.teoria;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import cap08.ejercicios.bloque01.JDBCPropiedades;

public class Ejemplo01_ConexionBasica {
	
	private static void pruebaConsultaBasica() {
		
		try {
			
			// A través de la siguiente líena comprobamos si tenemos al dirver MySQL, si no
			// fuera así no podemos trabajar con esa BBDD.
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			// Necesitamos obtener un acceso a la BBDD, eso se materializa en un objeto de
			// tipo Connection, al cual le tenemos que pasar los parametros de conexión.
			Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost:3330/tutorialjavacoches?serverTimezone=UTC",
					"root", "1234");
			
			// Para poder ejecutar una consulta necesitamos utilizar un objeto de tipo Statement
			Statement s = (Statement) conexion.createStatement();
			
			// La ejecución de la consulta se relaiza a través de un objeto Statement y se recibe en forma de objeto
			// de tipo ResultSet, que puede ser navegado para descubrir todos los registros obtenidos por la consulta.
			ResultSet rs = s.executeQuery("select * from coche");
			
			// Navegación del objeto ResultSet
			while (rs.next()) {
				System.out.println(rs.getInt(1) + " " + rs.getInt(2) +
						" " + rs.getString(3) + " " + rs.getString(4) +
						" " + rs.getString(5));
			}
			
			// Cierre de los elementos
			rs.close();
			s.close();
			conexion.close();
			
		} catch (ClassNotFoundException ex) {
			System.out.println("Imposible acceder al driver Mysql");
		} catch (SQLException ex) {
			System.out.println("Error en la ejecución SQL: " + ex.getMessage());
		}
	}
	
	private static void pruebaConsultaBasicaProp() {
		
		String driver = JDBCPropiedades.getProperty("JDBC_DRIVER_CLASS");
        String user = JDBCPropiedades.getProperty("JDBC_USER");
        String password = JDBCPropiedades.getProperty("JDBC_PASSWORD");
        String host = JDBCPropiedades.getProperty("JDBC_HOST");
        String schema = JDBCPropiedades.getProperty("JDBC_SCHEMA");
        String properties = JDBCPropiedades.getProperty("JDBC_PROPERTIES");
		
		try {
			
			// A través de la siguiente líena comprobamos si tenemos al dirver MySQL, si no
			// fuera así no podemos trabajar con esa BBDD.
			Class.forName(driver);
			
			// Necesitamos obtener un acceso a la BBDD, eso se materializa en un objeto de
			// tipo Connection, al cual le tenemos que pasar los parametros de conexión.
			Connection conexion = DriverManager.getConnection(
					"jdbc:mysql://" + host + "/" + schema + properties, 
					user, password);
			
			// Para poder ejecutar una consulta necesitamos utilizar un objeto de tipo Statement
			Statement s = (Statement) conexion.createStatement();
			
			// La ejecución de la consulta se relaiza a través de un objeto Statement y se recibe en forma de objeto
			// de tipo ResultSet, que puede ser navegado para descubrir todos los registros obtenidos por la consulta.
			ResultSet rs = s.executeQuery("select * from coche");
			
			// Navegación del objeto ResultSet
			while (rs.next()) {
				System.out.println(rs.getInt(1) + " " + rs.getInt(2) +
						" " + rs.getString(3) + " " + rs.getString(4) +
						" " + rs.getString(5));
			}
			
			// Cierre de los elementos
			rs.close();
			s.close();
			conexion.close();
			
		} catch (ClassNotFoundException ex) {
			System.out.println("Imposible acceder al driver Mysql");
		} catch (SQLException ex) {
			System.out.println("Error en la ejecución SQL: " + ex.getMessage());
		}
	}
	
	
	
	

	public static void main(String[] args) {
		pruebaConsultaBasica();
		pruebaConsultaBasicaProp();

	}

}
