package dbsuite.modelo;

import dbsuite.modelo.dao.DAOFactory;
import dbsuite.modelo.dao.interfaces.IClientesDAO;
import dbsuite.modelo.dao.interfaces.IHabitacionesDAO;
import dbsuite.modelo.dao.interfaces.IHotelesDAO;
import dbsuite.modelo.dao.interfaces.IReservasDAO;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

/**
 * Almacén en memoria compartido por los controladores. Sus colecciones se
 * exponen como vistas de solo lectura y se modifican mediante métodos propios.
 */
public class Datos {

    private final IClientesDAO clientesDAO = DAOFactory.getClientesDAO();
    private final IHotelesDAO hotelesDAO = DAOFactory.getHotelesDAO();
    private final IHabitacionesDAO habitacionesDAO = DAOFactory.getHabitacionesDAO();
    private final IReservasDAO reservasDAO = DAOFactory.getReservasDAO();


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
        return hotelesDAO.listarHoteles();
    }

    public void agregarHotel(Hotel hotel) {
        hotelesDAO.agregarHotel(hotel);
    }

    public List<Hotel> getHotelesPorCiudad(String ciudad) {
        return hotelesDAO.getHotelesPorCiudad(ciudad);
    }

    public Hotel buscarHotelPorId(int idHotel) {
        return hotelesDAO.buscarHotelPorId(idHotel);
    }

    //HABITACIONES
    public List<Habitacion> obtenerListaHabitaciones() {
        return habitacionesDAO.obtenerListaHabitaciones();
    }

    public List<Habitacion> obtenerHabitacionesHotel(Hotel hotel) {
        return habitacionesDAO.obtenerHabitacionesHotel(hotel.getIdHotel());
    }

    public boolean agregarHabitacion(Habitacion habitacion, int idHotel) {
        return habitacionesDAO.agregarHabitacion(habitacion, idHotel);
    }

    public Habitacion obtenerHabitacionPorId(int idHabitacion) {
        return habitacionesDAO.obtenerHabitacionPorId(idHabitacion);
    }

    public boolean eliminarHabitacion(int idHabitacion) {
        return habitacionesDAO.eliminarHabitacion(idHabitacion);
    }

    public List<Habitacion> obtenerHabitacionesCapacidad(Hotel hotel, int capacidad) {
        return habitacionesDAO.obtenerHabitacionesCapacidad(hotel.getIdHotel(), capacidad);
    }

    public List<Habitacion> filtrarHabitacionesPorTipo(int idHotel, String tipo) {
        return habitacionesDAO.filtrarHabitacionesPorTipo(idHotel, tipo);
    }

    public boolean estaHabitacionDisponible(Habitacion habitacion, LocalDate fechaEntrada, LocalDate fechaSalida, Integer idReservaIgnorar) {
        boolean ocupada = reservasDAO.habitacionOcupada(habitacion.getIdHabitacion(), fechaEntrada, fechaSalida, idReservaIgnorar);

        return (!ocupada); //ergo, disponible
    }

    public List<Habitacion> buscarHabitacionesDisponibles(Hotel hotel, LocalDate fEntrada, LocalDate fSalida) {
        return habitacionesDAO.buscarHabitacionesDisponibles(hotel.getIdHotel(), fEntrada, fSalida);
    }

    public List<Habitacion> buscarHabitacionesDisponiblesPorTipo(Hotel hotel, String tipo, LocalDate fEntrada, LocalDate fSalida) {
        return habitacionesDAO.buscarHabitacionesDisponiblesPorTipo(hotel.getIdHotel(), tipo, fEntrada, fSalida);
    }

    public List<Habitacion> obtenerHabitacionesPorReserva(Reserva reserva) {
        return habitacionesDAO.obtenerHabitacionesPorReserva(reserva.getIdReserva());
    }

    public int obtenerCapacidadListaHabitaciones(Reserva reserva) {
        return habitacionesDAO.obtenerCapacidadListaHabitaciones(reserva.getIdReserva());
    }

    //RESERVAS
    public boolean eliminarReserva(int idReserva) {
        return reservasDAO.eliminarReserva(idReserva);
    }

    public List<Reserva> buscarReservasPorCliente(int idCliente) {
        return reservasDAO.obtenerReservasPorCliente(idCliente);
    }

    public List<Reserva> getReservas() {
        return reservasDAO.getReservas();
    }

    public Reserva agregarReserva(Reserva reserva, List<Habitacion> habitaciones) {
        return reservasDAO.agregarReserva(reserva, habitaciones);
    }

    public Reserva buscarReservaPorId(int idReserva) {
        return reservasDAO.buscarReservaPorId(idReserva);
    }

    public Reserva modificarReserva(int idReserva, Reserva nuevosDatos, List<Habitacion> habitaciones) {
        return reservasDAO.modificarReserva(idReserva, nuevosDatos, habitaciones);
    }

    public List<Reserva> buscarReservasPorHotel(int idHotel) {
        return reservasDAO.buscarReservasPorHotel(idHotel);
    }

    public List<Reserva> buscarReservasPorFechaEntrada(LocalDate fechaEntrada) {
        return reservasDAO.buscarReservasPorFechaEntrada(fechaEntrada);
    }

    public List<Reserva> buscarReservasPorFechaSalida(LocalDate fechaSalida) {
        return reservasDAO.buscarReservasPorFechaSalida(fechaSalida);
    }

    public List<Reserva> buscarReservasPorEstado(EstadoReserva estado) {
        return reservasDAO.buscarReservasPorEstado(estado);
    }

    public boolean cambiarEstadoReserva(int idReserva, EstadoReserva estado) {
        return reservasDAO.cambiarEstadoReserva(idReserva, estado);
    }
}
