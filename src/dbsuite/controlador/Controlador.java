package dbsuite.controlador;

import dbsuite.modelo.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;

public class Controlador {

    private final Datos datos;

    public Controlador() {
        datos = new Datos();
    }

    public void agregarCliente(int idCliente, String nombre, String apellido, String telefono, String email, String codigoPostal, TipoDocumento tipoDocumento, String numeroDocumento) throws ClienteDuplicadoException {

        if (datos.getClientes().containsKey(idCliente)) {
            throw new ClienteDuplicadoException("Ya existe un cliente con el ID " + idCliente);
        }

        Cliente cliente = new Cliente(idCliente, nombre, apellido, telefono, email, codigoPostal, tipoDocumento, numeroDocumento);

        datos.getClientes().put(idCliente, cliente);
    }

    public void agregarHotel(int idHotel, String nombre, String ciudad, String codigoPostal) throws HotelDuplicadoException {

        if (datos.getHoteles().containsKey(idHotel)) {
            throw new HotelDuplicadoException("Ya existe un hotel con el ID " + idHotel);
        }

        Hotel hotel = new Hotel(idHotel, nombre, ciudad, codigoPostal);

        datos.getHoteles().put(idHotel, hotel);
    }

    public void agregarHabitacion(int idHabitacion, int idHotel, TipoHabitacion tipo, int numeroHabitacion, int capacidad, double precioPorNoche, boolean opcion1, boolean opcion2) throws HabitacionDuplicadaException, EntidadNoEncontradaException {

        if (datos.getHabitaciones().containsKey(idHabitacion)) {
            throw new HabitacionDuplicadaException("Ya existe una habitación con el ID " + idHabitacion);
        }

        Hotel hotel = datos.getHoteles().get(idHotel);
        if (hotel == null) {
            throw new EntidadNoEncontradaException("No existe un hotel con el ID " + idHotel);
        }

        Habitacion habitacion;
        switch (tipo) {
            case SUITE:
                habitacion = new Suite(opcion1, opcion2, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                break;
            case DOBLE_TERRAZA:
                habitacion = new DobleTerraza(opcion1, opcion2, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                break;
            default:
                habitacion = new DobleVistaMar(opcion1, opcion2, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
        }

        habitacion.setHotel(hotel);
        hotel.getHabitaciones().add(habitacion);
        datos.getHabitaciones().put(idHabitacion, habitacion);
    }

    public double agregarReserva(int idReserva, int idCliente, int idHotel, List<Integer> idsHabitaciones, LocalDate fechaEntrada, LocalDate fechaSalida, int numeroPersonas, EstadoReserva estado) throws ReservaDuplicadaException, EntidadNoEncontradaException, ReservaInvalidaException {

        if (datos.getReservas().containsKey(idReserva)) {
            throw new ReservaDuplicadaException("Ya existe una reserva con el ID " + idReserva);
        }

        Cliente cliente = datos.getClientes().get(idCliente);
        if (cliente == null) {
            throw new EntidadNoEncontradaException("No existe un cliente con el ID " + idCliente);
        }

        Hotel hotel = datos.getHoteles().get(idHotel);
        if (hotel == null) {
            throw new EntidadNoEncontradaException("No existe un hotel con el ID " + idHotel);
        }

        if (fechaEntrada == null || fechaSalida == null || !fechaSalida.isAfter(fechaEntrada)) {
            throw new ReservaInvalidaException("La fecha de salida debe ser posterior a la de entrada");
        }

        if (numeroPersonas <= 0) {
            throw new ReservaInvalidaException("El número de personas debe ser mayor que 0");
        }

        if (idsHabitaciones == null || idsHabitaciones.isEmpty()) {
            throw new ReservaInvalidaException("La reserva necesita al menos una habitación");
        }

        List<Habitacion> habitaciones = new ArrayList<>();
        int capacidadTotal = 0;
        double precioNocheTotal = 0;

        for (int idHabitacion : new LinkedHashSet<>(idsHabitaciones)) {
            Habitacion habitacion = datos.getHabitaciones().get(idHabitacion);
            if (habitacion == null) {
                throw new EntidadNoEncontradaException("No existe una habitación con el ID " + idHabitacion);
            }
            if (habitacion.getHotel() != hotel) {
                throw new ReservaInvalidaException("La habitación " + idHabitacion + " no pertenece al hotel " + hotel.getNombre());
            }
            habitaciones.add(habitacion);
            capacidadTotal += habitacion.getCapacidad();
            precioNocheTotal += habitacion.getPrecioPorNoche();
        }

        if (numeroPersonas > capacidadTotal) {
            throw new ReservaInvalidaException("Las habitaciones elegidas solo tienen capacidad para " + capacidadTotal + " personas");
        }

        if (estado != EstadoReserva.CANCELADA) {
            for (Habitacion habitacion : habitaciones) {
                if (estaOcupada(habitacion, fechaEntrada, fechaSalida)) {
                    throw new ReservaInvalidaException("La habitación " + habitacion.getIdHabitacion() + " ya está reservada en esas fechas");
                }
            }
        }

        long noches = ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
        double importeTotal = noches * precioNocheTotal;

        Reserva reserva = new Reserva(idReserva, fechaEntrada, fechaSalida, numeroPersonas, importeTotal, estado);
        reserva.setCliente(cliente);
        reserva.setHotel(hotel);

        for (Habitacion habitacion : habitaciones) {
            reserva.addHabitacion(habitacion);
            habitacion.addReserva(reserva);
        }

        cliente.addReserva(reserva);
        hotel.getReservas().add(reserva);
        datos.getReservas().put(idReserva, reserva);

        return importeTotal;
    }

    private boolean estaOcupada(Habitacion habitacion, LocalDate fechaEntrada, LocalDate fechaSalida) {
        for (Reserva existente : habitacion.getReservas()) {
            boolean activa = existente.getEstado() != EstadoReserva.CANCELADA;
            boolean seSolapan = fechaEntrada.isBefore(existente.getFechaSalida())
                    && fechaSalida.isAfter(existente.getFechaEntrada());
            if (activa && seSolapan) {
                return true;
            }
        }
        return false;
    }

    public boolean existeCliente(int idCliente) {
        return datos.getClientes().containsKey(idCliente);
    }

    public boolean existeHotel(int idHotel) {
        return datos.getHoteles().containsKey(idHotel);
    }

    public boolean existeHabitacion(int idHabitacion) {
        return datos.getHabitaciones().containsKey(idHabitacion);
    }

    public boolean existeReserva(int idReserva) {
        return datos.getReservas().containsKey(idReserva);
    }

    public Collection<Cliente> listarClientes() {
        return Collections.unmodifiableCollection(datos.getClientes().values());
    }

    public Collection<Hotel> listarHoteles() {
        return Collections.unmodifiableCollection(datos.getHoteles().values());
    }

    public Collection<Habitacion> listarHabitaciones() {
        return Collections.unmodifiableCollection(datos.getHabitaciones().values());
    }

    public Collection<Reserva> listarReservas() {
        return Collections.unmodifiableCollection(datos.getReservas().values());
    }
}