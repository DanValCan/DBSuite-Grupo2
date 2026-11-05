package dbsuite.utilidad;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//DEBE LLAMARSE CONEXION
public class ConexionEjemplo {

    private static final String URL = "jdbc:mysql://localhost:3306/NOMBRE_DE_TU_BD";
    private static final String USER = "TU_USUARIO";
    private static final String PASSWORD = "TU_CONTRASEÑA";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);

    }
}
