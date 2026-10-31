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
        return datos.obtenerClientePorId(idCliente);
    }

    public boolean eliminarCliente(int idCliente)
    {
        return datos.eliminarCliente(idCliente);
    }

    public boolean modificarCliente(Cliente nuevosDatos)
    {
       return datos.actualizarCliente(nuevosDatos);
    }
public List<Cliente> buscarClientePorNombreApellido(String texto)
    {
        return datos.obtenerClientePorNombreApellido(texto);
    }

}
