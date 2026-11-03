package dbsuite.modelo.dao;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.ConexionBD;
import dbsuite.modelo.TipoDocumento;
import dbsuite.modelo.dao.interfaces.ClienteDAO;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAOMySQL implements ClienteDAO
{
    @Override
    public List<Cliente> listarClientes() throws SQLException, IOException
    {
        List<Cliente> clientes = new ArrayList<>();

        String sql = "SELECT * FROM cliente";

        Connection conexion = ConexionBD.getConnection();

        PreparedStatement statement = conexion.prepareStatement(sql);

        ResultSet resultado = statement.executeQuery();

        while (resultado.next())
        {
            Cliente cliente = new Cliente(
                    resultado.getInt("idCliente"),
                    resultado.getString("nombre"),
                    resultado.getString("apellido"),
                    resultado.getString("telefono"),
                    resultado.getString("email"),
                    resultado.getString("codigoPostal"),
                    TipoDocumento.valueOf(
                            resultado.getString("tipoDocumento")
                    ),
                    resultado.getString("numeroDocumento")
            );

            clientes.add(cliente);
        }

        return clientes;
    }
}
