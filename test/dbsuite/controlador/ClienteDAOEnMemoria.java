package dbsuite.controlador;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.dao.ClienteDAO;
import dbsuite.modelo.dao.DAOException;

import java.util.ArrayList;
import java.util.List;

class ClienteDAOEnMemoria implements ClienteDAO
{
    private final List<Cliente> clientes = new ArrayList<>();
    private int siguienteId = 1;

    void agregar(Cliente cliente)
    {
        clientes.add(cliente);
    }

    @Override
    public void insertar(Cliente cliente) throws DAOException
    {
        for (Cliente existente : clientes)
        {
            if (existente.getNumeroDocumento().equals(cliente.getNumeroDocumento()))
            {
                throw new DAOException("Documento duplicado");
            }
        }

        cliente.setIdCliente(siguienteId++);
        clientes.add(cliente);
    }

    @Override
    public boolean actualizar(Cliente cliente)
    {
        for (int i = 0; i < clientes.size(); i++)
        {
            if (clientes.get(i).getIdCliente() == cliente.getIdCliente())
            {
                clientes.set(i, cliente);
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean eliminar(int idCliente)
    {
        return clientes.removeIf(c -> c.getIdCliente() == idCliente);
    }

    @Override
    public Cliente buscarPorId(int idCliente)
    {
        for (Cliente cliente : clientes)
        {
            if (cliente.getIdCliente() == idCliente)
            {
                return cliente;
            }
        }

        return null;
    }

    @Override
    public List<Cliente> listar()
    {
        return new ArrayList<>(clientes);
    }

    @Override
    public List<Cliente> buscarPorNombreApellido(String texto)
    {
        List<Cliente> encontrados = new ArrayList<>();

        for (Cliente cliente : clientes)
        {
            String completo = cliente.getNombre() + " " + cliente.getApellido();

            if (completo.toLowerCase().contains(texto.toLowerCase()))
            {
                encontrados.add(cliente);
            }
        }

        return encontrados;
    }
}
