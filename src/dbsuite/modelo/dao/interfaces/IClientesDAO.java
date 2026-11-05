package dbsuite.modelo.dao.interfaces;

import dbsuite.modelo.Cliente;

import java.util.List;

public interface IClientesDAO {
    boolean agregarCliente(Cliente cliente);
    Cliente buscarPorId(int idCliente);
    List<Cliente> buscarClientePorNombreApellido(String texto);
    List<Cliente> listarClientes();
    boolean actualizarCliente(Cliente cliente);
    boolean eliminarCliente(int idCliente);
}
