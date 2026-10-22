package dbsuite.controlador;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.Datos;
import dbsuite.modelo.Reserva;

import java.util.ArrayList;
import java.util.List;

public class ClienteController
{
    private Datos datos;

    public ClienteController(Datos datos)
    {
        this.datos = datos;
    }

    public boolean agregarCliente(Cliente cliente)
    {
        return datos.agregarCliente(cliente);
    }
    public List<Cliente> listarClientes()
    {
        return datos.getClientes();
    }

    public Cliente buscarClientePorId(int idCliente)
    {
        for(Cliente cliente : datos.getClientes())
        {
            if(cliente.getIdCliente() == idCliente)
            {
                return cliente;
            }
        }
        return null;
    }

    public boolean eliminarCliente(int idCliente)
    {
        Cliente cliente = buscarClientePorId(idCliente);

        if (cliente == null)
        {
            return false;
        }

        for (Reserva reserva : datos.getReservas())
        {
            if (reserva.getCliente() == cliente)
            {
                return false;
            }
        }

        return datos.eliminarCliente(cliente);
    }

    public boolean modificarCliente(int idCliente, Cliente nuevosDatos)
    {
        Cliente cliente = buscarClientePorId(idCliente);

        if(cliente != null)
        {
            cliente.setNombre(nuevosDatos.getNombre());
            cliente.setApellido(nuevosDatos.getApellido());
            cliente.setTelefono(nuevosDatos.getTelefono());
            cliente.setEmail(nuevosDatos.getEmail());
            cliente.setCodigoPostal(nuevosDatos.getCodigoPostal());
            cliente.setTipoDocumento(nuevosDatos.getTipoDocumento());
            cliente.setNumeroDocumento(nuevosDatos.getNumeroDocumento());

            return true;
        }
        return false;
    }

    public List<Cliente> buscarClientePorNombreApellido(String texto)
    {
        List<Cliente> encontrados = new ArrayList<>();

        for(Cliente cliente : datos.getClientes())
        {
            if(cliente.getNombre().equalsIgnoreCase(texto) || cliente.getApellido().equalsIgnoreCase(texto))
            {
                encontrados.add(cliente);
            }
        }
        return encontrados;
    }
}
