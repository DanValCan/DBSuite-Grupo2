package dbsuite.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Almacén en memoria compartido por los controladores. Sus colecciones se
 * exponen como vistas de solo lectura y se modifican mediante métodos propios.
 */
public class Datos {

    private final List<Cliente> clientes;
    private final List<Hotel> hoteles;
    private final List<Reserva> reservas;

    public Datos() {
        clientes = new ArrayList<>();
        hoteles = new ArrayList<>();
        reservas = new ArrayList<>();
    }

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
    }
}
