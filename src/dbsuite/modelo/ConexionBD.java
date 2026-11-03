package dbsuite.modelo;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionBD {

    public static Connection getConnection()
            throws SQLException, IOException {

        Properties propiedades = new Properties();

        try (InputStream input =
                     Files.newInputStream(
                             Path.of("resources", "db.properties")
                     )) {

            propiedades.load(input);
        }

        String url =
                propiedades.getProperty("db.url");

        String usuario =
                propiedades.getProperty("db.user");

        String password =
                propiedades.getProperty("db.password");

        return DriverManager.getConnection(
                url,
                usuario,
                password
        );
    }
}