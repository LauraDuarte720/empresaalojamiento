package co.edu.uniquindio.empresaalojamiento.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    public static Connection getConexion() throws SQLException {
        String url = leerVariable("ALOJAMIENTO_DB_URL");
        String usuario = leerVariable("ALOJAMIENTO_DB_USER");
        String contrasena = leerVariable("ALOJAMIENTO_DB_PASSWORD");
        return DriverManager.getConnection(url, usuario, contrasena);
    }

    private static String leerVariable(String nombre) throws SQLException {
        String valor = System.getenv(nombre);
        if (valor == null || valor.isBlank()) {
            throw new SQLException("Falta configurar la variable de entorno " + nombre);
        }
        return valor;
    }
}
