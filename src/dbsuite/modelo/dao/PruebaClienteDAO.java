package dbsuite.modelo.dao;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.dao.interfaces.ClienteDAO;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class PruebaClienteDAO {

    public static void main(String[] args) {

        ClienteDAO dao = new ClienteDAOMySQL();

        try {

            List<Cliente> clientes = dao.listarClientes();

            for (Cliente cliente : clientes) {
                System.out.println(cliente);
            }

        } catch (SQLException e) {

            System.out.println("Error de base de datos:");
            System.out.println(e.getMessage());

        } catch (IOException e) {

            System.out.println("Error al leer la configuración:");
            System.out.println(e.getMessage());
        }
    }
}