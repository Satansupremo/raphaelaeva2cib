package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySqlConexion {
    private static final String URL =
            "jdbc:mysql://localhost:3306/bembos_sucursales?useSSL=false&serverTimezone=America/Lima";
    private static final String USUARIO = "root";
    private static final String CLAVE = "dada1234";

    private MySqlConexion() {
    }

    public static Connection obtenerConexion() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontro el driver MySQL en WEB-INF/lib.", e);
        }
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
