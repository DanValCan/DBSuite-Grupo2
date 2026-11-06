package dbsuite.modelo.dao;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionBD {

    // Los datos de conexion viven fuera del codigo en config.properties ya que cada uno tiene su
    // clave de MySQL y asi no acaba ninguna subida a GitHub
    private static final String ARCHIVO = "config.properties";

    private static Properties config;

    // Constructor privado para que nadie pueda hacer new ConexionBD ya que esta clase no guarda
    // nada y solo presta un servicio
    private ConexionBD() {
    }

    // Abrimos una conexion nueva en cada llamada ya que cada transaccion necesita la suya y si la
    // compartieramos un rollback afectaria a las demas
    public static Connection getConexion() throws SQLException {
        if (config == null) {
            config = cargar();
        }

        return DriverManager.getConnection(
                config.getProperty("url"),
                config.getProperty("usuario"),
                config.getProperty("clave")
        );
    }

    // Leemos el archivo una sola vez y lo guardamos ya que no cambia mientras el programa corre y
    // si no existe avisamos con un mensaje que diga exactamente que hay que hacer
    private static Properties cargar() throws SQLException {
        Properties propiedades = new Properties();

        try (InputStream entrada = Files.newInputStream(Path.of(ARCHIVO))) {
            propiedades.load(entrada);
        } catch (IOException e) {
            throw new SQLException(
                    "No se pudo leer " + ARCHIVO
                            + ". Copia config.properties.ejemplo como config.properties"
                            + " y pon dentro tus datos de MySQL.",
                    e
            );
        }

        return propiedades;
    }
}
