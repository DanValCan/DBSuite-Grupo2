package dbsuite.modelo.dao;

import dbsuite.modelo.Cliente;

import java.util.List;

// Solo dice que se puede pedir y nunca como ya que aqui no aparece la palabra SQL y asi serviria
// igual con otra base de datos
public interface ClienteDAO {

    void insertar(Cliente cliente) throws DAOException;

    boolean actualizar(Cliente cliente) throws DAOException;

    boolean eliminar(int idCliente) throws DAOException;

    Cliente buscarPorId(int idCliente) throws DAOException;

    List<Cliente> listar() throws DAOException;

    List<Cliente> buscarPorNombreApellido(String texto) throws DAOException;
}
