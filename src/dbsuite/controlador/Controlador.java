package dbsuite.controlador;

import dbsuite.modelo.*;
import dbsuite.modelo.dao.DAOException;
import dbsuite.modelo.dao.DAOFactory;

import java.time.LocalDate;
<<<<<<< HEAD
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
=======
>>>>>>> e7d57bdf0004de695bf5f8b28c4ec6956399fd03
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

<<<<<<< HEAD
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
=======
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
>>>>>>> e7d57bdf0004de695bf5f8b28c4ec6956399fd03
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