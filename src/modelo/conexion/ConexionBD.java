package modelo.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase de conexión JDBC a MySQL.
 * Crea y cierra la conexión con la base de datos don_aparato.
 *
 * REQUISITO: agregar mysql-connector-j-x.x.x.jar al Build Path.
 *   1. Clic derecho en el proyecto → Build Path → Configure Build Path
 *   2. Pestaña Libraries → Add External JARs → seleccionar el .jar de la carpeta lib/
 */
public class ConexionBD {

    private final String nombreBd = "don_aparato";
    private final String usuario  = "root";
    private final String password = "";
    private final String url      =
            "jdbc:mysql://localhost:3306/" + nombreBd + "?useUnicode=true&serverTimezone=UTC";

    private Connection conn = null;

    public ConexionBD() {
        conectar();
    }

    private void conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, usuario, password);
            System.out.println("Conexion exitosa a: " + nombreBd);
        } catch (ClassNotFoundException e) {
            System.out.println("Driver JDBC no encontrado. Agregar el .jar al Build Path.");
        } catch (SQLException e) {
            System.out.println("Error de conexion: " + e.getMessage());
        }
    }

    public Connection getConnection() {
        return conn;
    }

    public void desconectar() {
        conn = null;
    }
}
