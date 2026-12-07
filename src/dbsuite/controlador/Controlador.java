
package dbsuite.controlador;

import dbsuite.modelo.*;

import java.time.LocalDate;
import java.util.List;

public class Controlador {

    private Datos datos;

    private ClienteController clienteController;
    private HotelController hotelController;
    private HabitacionController habitacionController;
    private ReservaController reservaController;

    public Controlador() {

        datos = new Datos();

        clienteController = new ClienteController(datos);
        hotelController = new HotelController(datos);
        habitacionController = new HabitacionController(datos);
        reservaController = new ReservaController(datos);
    }

    // ==================== CLIENTES ====================

    public List<Cliente> listarClientes() {

        return clienteController.listarClientes();
    }

    public Cliente buscarClientePorId(int idCliente) {

        return clienteController.buscarClientePorId(idCliente);
    }

    public List<Cliente> buscarClientePorNombreApellido(String texto) {

        return clienteController.buscarClientePorNombreApellido(texto);
    }

    public boolean agregarCliente(Cliente cliente) {

        return clienteController.agregarCliente(cliente);
    }

    public boolean modificarCliente(Cliente cliente) {

        return clienteController.modificarCliente(cliente);
    }

    public boolean eliminarCliente(int idCliente) {

        return clienteController.eliminarCliente(idCliente);
    }

    // ==================== HOTELES ====================

    public List<Hotel> listarHoteles() {

        return hotelController.listarHoteles();
    }

    public Hotel buscarHotelPorId(int idHotel) {

        return hotelController.buscarHotelPorId(idHotel);
    }

    public List<Hotel> buscarHotelesPorCiudad(String ciudad) {

        return hotelController.buscarHotelesPorCiudad(ciudad);
    }

    public boolean agregarHotel(Hotel hotel) {

        return hotelController.agregarHotel(hotel);
    }

    // ==================== HABITACIONES ====================

    public List<Habitacion> listarHabitaciones(Hotel hotel) {

        return habitacionController.listarHabitaciones(hotel);
    }

    public boolean agregarHabitacion(
            Hotel hotel,
            Habitacion habitacion) {

        return habitacionController.agregarHabitacion(
                hotel,
                habitacion
        );
    }

    public Habitacion buscarHabitacionPorId(int idHabitacion) {

        return habitacionController.buscarHabitacionPorId(
                idHabitacion
        );
    }

    public boolean eliminarHabitacion(int idHabitacion) {

        return habitacionController.eliminarHabitacion(
                idHabitacion
        );
    }

    public List<Habitacion> filtrarHabitacionesPorCapacidad(
            Hotel hotel,
            int numeroPersonas) {

        return habitacionController.filtrarHabitacionesPorCapacidad(
                hotel,
                numeroPersonas
        );
    }

    public List<Habitacion> buscarHabitacionesDisponibles(
            Hotel hotel,
            LocalDate fechaEntrada,
            LocalDate fechaSalida) {

        return habitacionController.buscarHabitacionesDisponibles(
                hotel,
                fechaEntrada,
                fechaSalida
        );
    }

    public int contarHabitacionesDisponibles(
            Hotel hotel,
            LocalDate fechaEntrada,
            LocalDate fechaSalida) {

        return habitacionController.contarHabitacionesDisponibles(
                hotel,
                fechaEntrada,
                fechaSalida
        );
    }

    public List<Habitacion> filtrarHabitacionesPorTipo(
            Hotel hotel,
            Class<? extends Habitacion> tipo) {

        return habitacionController.filtrarHabitacionesPorTipo(
                hotel,
                tipo
        );
    }

    public List<Habitacion> buscarHabitacionesDisponiblesPorTipo(
            Hotel hotel,
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            Class<? extends Habitacion> tipo) {

        return habitacionController.buscarHabitacionesDisponiblesPorTipo(
                hotel,
                fechaEntrada,
                fechaSalida,
                tipo
        );
    }

    public List<Habitacion> obtenerHabitacionesPorReserva(
            Reserva reserva) {

        return habitacionController.obtenerHabitacionesPorReserva(
                reserva
        );
    }

    // Comprobar disponibilidad ignorando una reserva concreta
    public boolean estaHabitacionDisponible(
            Habitacion habitacion,
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            Integer idReservaIgnorar) {

        return habitacionController.estaHabitacionDisponible(
                habitacion,
                fechaEntrada,
                fechaSalida,
                idReservaIgnorar
        );
    }

    // ==================== RESERVAS ====================

    public List<Reserva> listarReservas() {

        return reservaController.listarReservas();
    }

    public Reserva buscarReservaPorId(int idReserva) {

        return reservaController.buscarReservaPorId(idReserva);
    }

    // Calcular el importe total de una estancia
    public double calcularImporte(
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            List<Habitacion> habitaciones) {

        return reservaController.calcularImporte(
                fechaEntrada,
                fechaSalida,
                habitaciones
        );
    }

    public Reserva crearReserva(
            Cliente cliente,
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            int numeroPersonas,
            List<Habitacion> habitaciones)
            throws FechaReservaInvalidaException,
            HabitacionNoDisponibleException {

        return reservaController.crearReserva(
                cliente,
                fechaEntrada,
                fechaSalida,
                numeroPersonas,
                habitaciones
        );
    }

    public boolean cancelarReserva(int idReserva)
            throws ReservaNoEncontradaException {

        return reservaController.cancelarReserva(idReserva);
    }

    public Reserva modificarReserva(
            int idReserva,
            Reserva nuevosDatos,
            List<Habitacion> habitaciones)
            throws ReservaNoEncontradaException,
            FechaReservaInvalidaException,
            HabitacionNoDisponibleException {

        return reservaController.modificarReserva(
                idReserva,
                nuevosDatos,
                habitaciones
        );
    }

    public List<Reserva> buscarReservasPorCliente(int idCliente) {

        return reservaController.buscarReservasPorCliente(idCliente);
    }

    public List<Reserva> buscarReservasPorHotel(int idHotel) {

        return reservaController.buscarReservasPorHotel(idHotel);
    }

    public List<Reserva> buscarReservasPorFechaEntrada(
            LocalDate fechaEntrada) {

        return reservaController.buscarReservasPorFechaEntrada(
                fechaEntrada
        );
    }

    public List<Reserva> buscarReservasPorFechaSalida(
            LocalDate fechaSalida) {

        return reservaController.buscarReservasPorFechaSalida(
                fechaSalida
        );
    }

    public List<Reserva> buscarReservasPorEstado(
            EstadoReserva estado) {

        return reservaController.buscarReservasPorEstado(estado);
    }
}
