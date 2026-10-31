package dbsuite.modelo;

import dbsuite.dao.ClienteDAO;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Almacén en memoria compartido por los controladores. Sus colecciones se
 * exponen como vistas de solo lectura y se modifican mediante métodos propios.
 */
public class Datos {

    private final List<Hotel> hoteles;
    private final List<Reserva> reservas;

    private final ClienteDAO clienteDAO = new ClienteDAO();

    public Datos() {
        hoteles = new ArrayList<>();
        reservas = new ArrayList<>();
    }

    //CLIENTES
    public List<Cliente> getClientes() {
        return clienteDAO.listarClientes();
    }

    public Cliente obtenerClientePorId(int idCliente) {
        return clienteDAO.buscarPorId(idCliente);
    }

    public List<Cliente> obtenerClientePorNombreApellido(String texto) {
        return clienteDAO.buscarClientePorNombreApellido(texto);
    }

    public boolean agregarCliente(Cliente cliente) {
        Objects.requireNonNull(cliente);
        //ya no hace falta comprobar cliente duplicado, lo obtenemos del agregar cliente
        return clienteDAO.agregarCliente(cliente);
    }

    public boolean eliminarCliente(int idCliente) {
        return clienteDAO.eliminarCliente(idCliente);
    }

    public boolean actualizarCliente(Cliente cliente) {
        return clienteDAO.actualizarCliente(cliente);
    }

    //HOTELES
    public List<Hotel> getHoteles() {
        return Collections.unmodifiableList(hoteles);
    }
    public void agregarHotel(Hotel hotel) {
        hoteles.add(Objects.requireNonNull(hotel));
    }

    //RESERVAS
    public List<Reserva> getReservas() {
        return Collections.unmodifiableList(reservas);
    }
    public void agregarReserva(Reserva reserva) {
        reservas.add(Objects.requireNonNull(reserva));
    }
}
