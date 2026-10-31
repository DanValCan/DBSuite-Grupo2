package dbsuite.modelo;

import dbsuite.dao.ClientesDAO;
import dbsuite.dao.HotelesDAO;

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

    private final ClientesDAO clientesDAO = new ClientesDAO();
    private final HotelesDAO hotelesDAO = new HotelesDAO();

    public Datos() {
        hoteles = new ArrayList<>();
        reservas = new ArrayList<>();
    }

    //CLIENTES
    public List<Cliente> getClientes() {
        return clientesDAO.listarClientes();
    }
    public Cliente obtenerClientePorId(int idCliente) {
        return clientesDAO.buscarPorId(idCliente);
    }
    public List<Cliente> obtenerClientePorNombreApellido(String texto) {
        return clientesDAO.buscarClientePorNombreApellido(texto);
    }
    public boolean agregarCliente(Cliente cliente) {
        Objects.requireNonNull(cliente);
        //ya no hace falta comprobar cliente duplicado, lo obtenemos del agregar cliente
        return clientesDAO.agregarCliente(cliente);
    }
    public boolean eliminarCliente(int idCliente) {
        return clientesDAO.eliminarCliente(idCliente);
    }
    public boolean actualizarCliente(Cliente cliente) {
        return clientesDAO.actualizarCliente(cliente);
    }

    //HOTELES
    public List<Hotel> getHoteles() {
        return Collections.unmodifiableList(hoteles);
    }
    public void agregarHotel(Hotel hotel) {
        hoteles.add(Objects.requireNonNull(hotel));
    }
    public List<Hotel> getHotelesPorCiudad(String ciudad) {
        return hotelesDAO.getHotelesPorCiudad(ciudad);
    }
    public Hotel buscarHotelPorId(int idHotel) {
        return hotelesDAO.buscarHotelPorId(idHotel);
    }

    //RESERVAS
    public List<Reserva> getReservas() {
        return Collections.unmodifiableList(reservas);
    }
    public void agregarReserva(Reserva reserva) {
        reservas.add(Objects.requireNonNull(reserva));
    }
}
