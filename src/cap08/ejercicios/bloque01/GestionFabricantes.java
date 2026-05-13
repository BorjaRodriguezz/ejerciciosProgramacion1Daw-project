package cap08.ejercicios.bloque01;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class GestionFabricantes {

    private static void ConsultaFabricantes() {
        try {
            // Comprueba el acceso al driver MySQL.
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connection para obtener acceso a la BBDD.
            Connection conexion = (Connection) DriverManager
                    .getConnection("jdbc:mysql://localhost:3330/tutorialjavacoches?serverTimezone=UTC", "root", "1234");

            // Statement para poder ejecutar una consulta.
            Statement s = (Statement) conexion.createStatement();

            // Se realiza a través de Statement a traves de ResultSet, que funciona como
            // consulta.
            ResultSet rs = s.executeQuery("select * from fabricante");

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " " + rs.getString(2) + " " + rs.getString(3));
            }

            // Cierre de los elementos.
            rs.close();
            s.close();
            conexion.close();

        } catch (ClassNotFoundException e) {
            System.out.println("No se encontró el driver MySQL");
        } catch (SQLException e) {
            System.out.println("Error en la conexión MySQL " + e.getMessage());
        }
    }

    @SuppressWarnings("unused")
    private static void ConsultaFabricantePropiedades() {

        String driver = JDBCPropiedades.getProperty("JDBC_DRIVER_CLASS");
        String user = JDBCPropiedades.getProperty("JDBC_USER");
        String password = JDBCPropiedades.getProperty("JDBC_PASSWORD");
        String host = JDBCPropiedades.getProperty("JDBC_HOST");
        String schema = JDBCPropiedades.getProperty("JDBC_SCHEMA");

        try {
            // Comprueba el acceso al driver MySQL.
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connection para obtener acceso a la BBDD.
            Connection conexion = (Connection) DriverManager
                    .getConnection("jdbc:mysql://localhost:3330/tutorialjavacoches?serverTimezone=UTC", "root", "1234");

            // Statement para poder ejecutar una consulta.
            Statement s = (Statement) conexion.createStatement();

            // Se realiza a través de Statement a traves de ResultSet, que funciona como
            // consulta.
            ResultSet rs = s.executeQuery("select * from fabricante");

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " " + rs.getString(2) + " " + rs.getString(3));
            }

            // Cierre de los elementos.
            rs.close();
            s.close();
            conexion.close();

        } catch (ClassNotFoundException e) {
            System.out.println("No se encontró el driver MySQL");
        } catch (SQLException e) {
            System.out.println("Error en la conexión MySQL " + e.getMessage());
        }
    }

    public static void Menu() {
        System.out.println("---Menú principal---"
                + "\n0- Salir del programa."
                + "\n1- Mostrar fabricantes."
                + "\n2- Crear nuevo fabricante."
                + "\n3- Modificar fabricante."
                + "\n4- Eliminar fabricante.");
    }

    private static Connection getConexion()
            throws ClassNotFoundException, SQLException {

        String driver = JDBCPropiedades.getProperty("JDBC_DRIVER_CLASS");
        String user = JDBCPropiedades.getProperty("JDBC_USER");
        String password = JDBCPropiedades.getProperty("JDBC_PASSWORD");
        String host = JDBCPropiedades.getProperty("JDBC_HOST");
        String schema = JDBCPropiedades.getProperty("JDBC_SCHEMA_NAME");
        String properties = JDBCPropiedades.getProperty("JDBC_PROPERTIES");

        Class.forName(driver);

        return (Connection) DriverManager.getConnection("jdbc:mysql://" + host + "/" + schema + properties, user,
                password);
    }

    private static int getSiguienteIdValidoFabricante(Connection conn) throws SQLException {
        Statement s = conn.createStatement();
        ResultSet rs = s.executeQuery("select max(id) as maximoId "
                + "from tutorialjavacoches.fabricante");

        if (rs.next()) {
            return rs.getInt(1) + 1;
        }

        return 1;
    }

    private static void realizaInsert(Connection conn) throws SQLException {

        Statement s = (Statement) conn.createStatement();

        int filasAfectadas = s.executeUpdate(
                "insert into tutorialjavacoches.fabricante "
                        + "(id, cif, nombre) values ("
                        + getSiguienteIdValidoFabricante(conn)
                        + ", '111111A', 'Fabricante nuevo')");

        System.out.println("Filas afectadas: " + filasAfectadas);

        s.close();
    }

    private static void realizaUpdate(Connection conn, String cif,
            String nomFabri, int id) throws SQLException {

        Statement s = (Statement) conn.createStatement();

        int filasAfectadas = s.executeUpdate(
                "update tutorialjavacoches.fabricante "
                        + "set nombre = '" + cif + "', "
                        + "localidad = '" + nomFabri + "'\r\n"
                        + "where id = " + id);

        System.out.println("Filas afectadas: " + filasAfectadas);

        s.close();
    }

    private static void realizaDelete(Connection conn, int id) throws SQLException {

        Statement s = (Statement) conn.createStatement();

        int filasAfectadas = s.executeUpdate("Delete from "
                + "tutorialjavacoches.fabricante "
                + "where id = " + id);

        System.out.println("Filas afectadas: " + filasAfectadas);

        s.close();
    }

    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        Connection conn = getConexion();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            Menu();
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    System.out.println("FABRICANTES COCHES" + "\nID, CIF, NOMBRE");
                    ConsultaFabricantes();
                    break;
                case 2:
                    realizaInsert(conn);
                    break;
                case 3:
                    realizaUpdate(conn, "11112222A", "RenaultFeo", 1);
                    break;
                case 4:
                    realizaDelete(conn, 1);
            }
        } while (opcion != 0);

        sc.close();
        conn.close();
    }

}