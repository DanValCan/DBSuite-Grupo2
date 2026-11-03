package dbsuite.modelo.dao.interfaces;

import dbsuite.modelo.Cliente;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public interface ClienteDAO
{
    List<Cliente> listarClientes()
        throws SQLException, IOException;
}
