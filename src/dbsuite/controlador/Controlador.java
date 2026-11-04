package dbsuite.controlador;

import dbsuite.modelo.*;
import dbsuite.modelo.dao.DAOException;
import dbsuite.modelo.dao.DAOFactory;

import java.time.LocalDate;
import java.util.List;

/**
 * Fachada de la aplicación: coordina los controladores, que acceden a los
 * datos a través de los DAO entregados por la factoría.
 */
public class Controlador
{
    private ClienteController clienteController;
    private HotelController hotelController;
    private HabitacionController habitacionController;
    private ReservaController reservaController;

    public Controlador()
    {
        // Esta es la unica linea de todo el programa que elige la base de datos asi que para cambiar de
        // motor solo habria que tocarla a ella
        DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.MYSQL);

        // Les pasamos los DAO ya hechos en vez de que se los fabriquen ellos ya que asi en los tests les
        // podemos dar unos falsos
        clienteController = new ClienteController(
                fabrica.getClienteDAO(),
                fabrica.getReservaDAO()
        );

        hotelController = new HotelController(
                fabrica.getHotelDAO()
        );

        habitacionController = new HabitacionController(
                fabrica.getHabitacionDAO(),
                fabrica.getReservaDAO()
        );

        reservaController = new ReservaController(
                fabrica.getReservaDAO(),
                fabrica.getClienteDAO(),
                fabrica.getHotelDAO(),
                habitacionController
        );
    }

    public List<Cliente> listarClientes() throws DAOException
    {
        return clienteController.listarClientes();
    }

    public Cliente buscarClientePorId(int idCliente) throws DAOException
    {
        return clienteController.buscarClientePorId(idCliente);
    }

    public List<Cliente> buscarClientePorNombreApellido(String texto) throws DAOException
    {
        return clienteController.buscarClientePorNombreApellido(texto);
    }

    public boolean agregarCliente(Cliente cliente) throws DAOException
    {
        return clienteController.agregarCliente(cliente);
    }

    public boolean modificarCliente(int idCliente, Cliente nuevosDatos) throws DAOException
    {
        return clienteController.modificarCliente(idCliente, nuevosDatos);
    }

    public boolean eliminarCliente(int idCliente) throws DAOException
    {
        return clienteController.eliminarCliente(idCliente);
    }

    public List<Hotel> listarHoteles() throws DAOException
    {
        return hotelController.listarHoteles();
    }

    public Hotel buscarHotelPorId(int idHotel) throws DAOException
    {
        return hotelController.buscarHotelPorId(idHotel);
    }

    public List<Hotel> buscarHotelesPorCiudad(String ciudad) throws DAOException
    {
        return hotelController.buscarHotelesPorCiudad(ciudad);
    }

    public void agregarHotel(Hotel hotel) throws DAOException
    {
        hotelController.agregarHotel(hotel);
    }

    public List<Habitacion> listarHabitaciones(Hotel hotel) throws DAOException
    {
        return habitacionController.listarHabitaciones(hotel);
    }

    public void agregarHabitacion(Hotel hotel, Habitacion habitacion) throws DAOException
    {
        habitacionController.agregarHabitacion(hotel, habitacion);
    }

    public Habitacion buscarHabitacionPorId(Hotel hotel, int idHabitacion) throws DAOException
    {
        return habitacionController.buscarHabitacionPorId(
                hotel,
                idHabitacion
        );
    }

    public boolean eliminarHabitacion(Hotel hotel, int idHabitacion) throws DAOException
    {
        return habitacionController.eliminarHabitacion(
                hotel,
                idHabitacion
        );
    }

    public List<Habitacion> filtrarHabitacionesPorCapacidad(
            Hotel hotel,
            int numeroPersonas)
            throws DAOException
    {
        return habitacionController.filtrarHabitacionesPorCapacidad(
                hotel,
                numeroPersonas
        );
    }

    public List<Habitacion> buscarHabitacionesDisponibles(
            Hotel hotel,
            LocalDate fechaEntrada,
            LocalDate fechaSalida)
            throws DAOException
    {
        return habitacionController.buscarHabitacionesDisponibles(
                hotel,
                fechaEntrada,
                fechaSalida
        );
    }

    public int contarHabitacionesDisponibles(
            Hotel hotel,
            LocalDate fechaEntrada,
            LocalDate fechaSalida)
            throws DAOException
    {
        return habitacionController.contarHabitacionesDisponibles(
                hotel,
                fechaEntrada,
                fechaSalida
        );
    }

    public List<Habitacion> filtrarHabitacionesPorTipo(
            Hotel hotel,
            Class<? extends Habitacion> tipo)
            throws DAOException
    {
        return habitacionController.filtrarHabitacionesPorTipo(
                hotel,
                tipo
        );
    }

    public List<Habitacion> buscarHabitacionesDisponiblesPorTipo(
            Hotel hotel,
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            Class<? extends Habitacion> tipo)
            throws DAOException
    {
        return habitacionController.buscarHabitacionesDisponiblesPorTipo(
                hotel,
                fechaEntrada,
                fechaSalida,
                tipo
        );
    }

    public List<Reserva> listarReservas() throws DAOException
    {
        return reservaController.listarReservas();
    }

    public Reserva buscarReservaPorId(int idReserva) throws DAOException
    {
        return reservaController.buscarReservaPorId(idReserva);
    }

    public Reserva crearReserva(
            Cliente cliente,
            Hotel hotel,
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            int numeroPersonas,
            List<Habitacion> habitaciones)
            throws FechaReservaInvalidaException,
            HabitacionNoDisponibleException,
            DAOException
    {
        return reservaController.crearReserva(
                cliente,
                hotel,
                fechaEntrada,
                fechaSalida,
                numeroPersonas,
                habitaciones
        );
    }

    public boolean cancelarReserva(int idReserva)
            throws ReservaNoEncontradaException, DAOException
    {
        return reservaController.cancelarReserva(idReserva);
    }

    public boolean modificarReserva(
            int idReserva,
            Reserva nuevosDatos)
            throws ReservaNoEncontradaException,
            FechaReservaInvalidaException,
            HabitacionNoDisponibleException,
            DAOException
    {
        return reservaController.modificarReserva(
                idReserva,
                nuevosDatos
        );
    }

    public List<Reserva> buscarReservasPorCliente(int idCliente) throws DAOException
    {
        return reservaController.buscarReservasPorCliente(idCliente);
    }

    public List<Reserva> buscarReservasPorHotel(int idHotel) throws DAOException
    {
        return reservaController.buscarReservasPorHotel(idHotel);
    }

    public List<Reserva> buscarReservasPorFechaEntrada(
            LocalDate fechaEntrada)
            throws DAOException
    {
        return reservaController.buscarReservasPorFechaEntrada(
                fechaEntrada
        );
    }

    public List<Reserva> buscarReservasPorFechaSalida(
            LocalDate fechaSalida)
            throws DAOException
    {
        return reservaController.buscarReservasPorFechaSalida(
                fechaSalida
        );
    }

    public List<Reserva> buscarReservasPorEstado(
            EstadoReserva estado)
            throws DAOException
    {
        return reservaController.buscarReservasPorEstado(
                estado
        );
    }

}
