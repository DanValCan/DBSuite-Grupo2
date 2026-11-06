package dbsuite.controlador;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.dao.ClienteDAO;
import dbsuite.modelo.dao.DAOException;
import dbsuite.modelo.dao.ReservaDAO;

import java.util.List;

public class ClienteController
{
    // El tipo es la interfaz y no ClienteDAOMySQL ya que asi el controlador no sabe que hay MySQL
    // detras
    private final ClienteDAO clienteDAO;
    private final ReservaDAO reservaDAO;

    public ClienteController(ClienteDAO clienteDAO, ReservaDAO reservaDAO)
    {
        this.clienteDAO = clienteDAO;
        this.reservaDAO = reservaDAO;
    }

    // Solo delega en el DAO porque el controlador no sabe ni de SQL ni de conexiones
    public boolean agregarCliente(Cliente cliente) throws DAOException
    {
        clienteDAO.insertar(cliente);
        return true;
    }

    public List<Cliente> listarClientes() throws DAOException
    {
        return clienteDAO.listar();
    }

    public Cliente buscarClientePorId(int idCliente) throws DAOException
    {
        return clienteDAO.buscarPorId(idCliente);
    }

    // Unico metodo con logica propia ya que no dejamos borrar un cliente que tenga reservas y eso es
    // una regla de negocio y no de almacenamiento
    public boolean eliminarCliente(int idCliente) throws DAOException
    {
        if (clienteDAO.buscarPorId(idCliente) == null)
        {
            return false;
        }

        if (!reservaDAO.buscarPorCliente(idCliente).isEmpty())
        {
            return false;
        }

        return clienteDAO.eliminar(idCliente);
    }

    // Le forzamos el id al objeto por si la vista nos lo paso con otro distinto
    public boolean modificarCliente(int idCliente, Cliente nuevosDatos)
            throws DAOException
    {
        nuevosDatos.setIdCliente(idCliente);

        return clienteDAO.actualizar(nuevosDatos);
    }

    public List<Cliente> buscarClientePorNombreApellido(String texto)
            throws DAOException
    {
        return clienteDAO.buscarPorNombreApellido(texto);
    }
}
