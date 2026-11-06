package dbsuite.modelo;

<<<<<<< HEAD
import java.util.LinkedHashMap;
import java.util.Map;
=======
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
>>>>>>> e7d57bdf0004de695bf5f8b28c4ec6956399fd03

/**
 * Almacén en memoria compartido por los controladores. Sus colecciones se
 * exponen como vistas de solo lectura y se modifican mediante métodos propios.
 */
public class Datos {

<<<<<<< HEAD
    private final Map<Integer, Cliente> clientes;
    private final Map<Integer, Hotel> hoteles;
    private final Map<Integer, Habitacion> habitaciones;
    private final Map<Integer, Reserva> reservas;
=======
    private final List<Cliente> clientes;
    private final List<Hotel> hoteles;
    private final List<Reserva> reservas;
>>>>>>> e7d57bdf0004de695bf5f8b28c4ec6956399fd03

    public Datos() {
        clientes = new LinkedHashMap<>();
        hoteles = new LinkedHashMap<>();
        habitaciones = new LinkedHashMap<>();
        reservas = new LinkedHashMap<>();
    }

<<<<<<< HEAD
    public Map<Integer, Cliente> getClientes() {
        return clientes;
    }

    public Map<Integer, Hotel> getHoteles() {
        return hoteles;
    }

    public Map<Integer, Habitacion> getHabitaciones() {
        return habitaciones;
    }

    public Map<Integer, Reserva> getReservas() {
        return reservas;
=======
    public List<Cliente> getClientes() {
        return Collections.unmodifiableList(clientes);
    }

    public boolean agregarCliente(Cliente cliente) {
        Objects.requireNonNull(cliente);

        for (Cliente existente : clientes) {
            if (existente.getIdCliente() == cliente.getIdCliente()) {
                return false;
            }
        }

        clientes.add(cliente);
        return true;
    }

    public boolean eliminarCliente(Cliente cliente) {
        return clientes.remove(cliente);
    }

    public List<Hotel> getHoteles() {
        return Collections.unmodifiableList(hoteles);
    }

    public void agregarHotel(Hotel hotel) {
        hoteles.add(Objects.requireNonNull(hotel));
    }

    public List<Reserva> getReservas() {
        return Collections.unmodifiableList(reservas);
    }

    public void agregarReserva(Reserva reserva) {
        reservas.add(Objects.requireNonNull(reserva));
>>>>>>> e7d57bdf0004de695bf5f8b28c4ec6956399fd03
    }
}