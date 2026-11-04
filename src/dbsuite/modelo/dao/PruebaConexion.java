package dbsuite.modelo.dao;

import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {

    public static void main(String[] args) {
        try (Connection conexion = ConexionBD.getConexion()) {
            System.out.println("Conexión correcta: " + conexion.getCatalog());
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}