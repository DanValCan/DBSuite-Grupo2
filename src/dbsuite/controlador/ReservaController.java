package dbsuite.controlador;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.EstadoReserva;
import dbsuite.modelo.FechaReservaInvalidaException;
import dbsuite.modelo.Habitacion;
import dbsuite.modelo.HabitacionNoDisponibleException;
import dbsuite.modelo.Hotel;
import dbsuite.modelo.Reserva;
import dbsuite.modelo.ReservaNoEncontradaException;
import dbsuite.modelo.dao.ClienteDAO;
import dbsuite.modelo.dao.DAOException;
import dbsuite.modelo.dao.HotelDAO;
import dbsuite.modelo.dao.ReservaDAO;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ReservaController
{
    private final ReservaDAO reservaDAO;
    private final ClienteDAO clienteDAO;
    private final HotelDAO hotelDAO;
    private final HabitacionController habitacionController;

    // Recibe cuatro cosas ya que una reserva toca clientes hoteles y habitaciones y necesita comprobar
    // que todo existe
    public ReservaController(
            ReservaDAO reservaDAO,
            ClienteDAO clienteDAO,
            HotelDAO hotelDAO,
            HabitacionController habitacionController)
    {
        this.reservaDAO = reservaDAO;
        this.clienteDAO = clienteDAO;
        this.hotelDAO = hotelDAO;
        this.habitacionController = habitacionController;
    }

    public List<Reserva> listarReservas() throws DAOException
    {
        return reservaDAO.listar();
    }

    public Reserva buscarReservaPorId(int idReserva) throws DAOException
    {
        return reservaDAO.buscarPorId(idReserva);
    }

    // Logica pura que ni toca la base ni lanza DAOException y por eso es la mas facil de testear
    public double calcularImporte(
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            List<Habitacion> habitaciones)
    {
        long noches = ChronoUnit.DAYS.between(
                fechaEntrada,
                fechaSalida
        );

        double precioPorNocheTotal = 0;

        for (Habitacion habitacion : habitaciones)
        {
            precioPorNocheTotal += habitacion.getPrecioPorNoche();
        }

        return noches * precioPorNocheTotal;
    }

    public boolean validarFechas(
            LocalDate fechaEntrada,
            LocalDate fechaSalida)
    {
        return fechaSalida.isAfter(fechaEntrada);
    }

    // Valida todo antes de insertar y devuelve la reserva ya con el id que le ha puesto MySQL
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
        if (numeroPersonas <= 0)
        {
            return null;
        }

        if (cliente == null || hotel == null)
        {
            return null;
        }

        if (clienteDAO.buscarPorId(cliente.getIdCliente()) == null
                || hotelDAO.buscarPorId(hotel.getIdHotel()) == null)
        {
            return null;
        }

        if (habitaciones == null
                || habitaciones.isEmpty()
                || hayHabitacionesNulas(habitaciones))
        {
            return null;
        }

        if (hayHabitacionesDuplicadas(habitaciones))
        {
            return null;
        }

        if (!validarCapacidad(habitaciones, numeroPersonas))
        {
            return null;
        }

        if (fechaEntrada == null || fechaSalida == null)
        {
            throw new FechaReservaInvalidaException(
                    "Las fechas de entrada y salida son obligatorias."
            );
        }

        if (!validarFechas(fechaEntrada, fechaSalida))
        {
            throw new FechaReservaInvalidaException(
                    "Fechas inválidas. Entrada: "
                            + fechaEntrada
                            + ", salida: "
                            + fechaSalida
            );
        }

        for (Habitacion habitacion : habitaciones)
        {
            if (!perteneceAlHotel(habitacion, hotel))
            {
                return null;
            }

            if (!habitacionController.estaHabitacionDisponible(
                    habitacion,
                    fechaEntrada,
                    fechaSalida))
            {
                throw new HabitacionNoDisponibleException(
                        "La habitación "
                                + habitacion.getNumeroHabitacion()
                                + " no está disponible para las fechas seleccionadas."
                );
            }
        }

        double importeTotal = calcularImporte(
                fechaEntrada,
                fechaSalida,
                habitaciones
        );

        Reserva reserva = new Reserva(
                0,
                cliente,
                hotel,
                fechaEntrada,
                fechaSalida,
                numeroPersonas,
                importeTotal,
                EstadoReserva.CONFIRMADA
        );

        reserva.setHabitaciones(habitaciones);

        reservaDAO.insertar(reserva);

        return reserva;
    }

    // Cancelar cambia el estado y si ya estaba cancelada devuelve false para no hacer lo mismo dos
    // veces
    public boolean cancelarReserva(int idReserva)
            throws ReservaNoEncontradaException, DAOException
    {
        Reserva reserva = reservaDAO.buscarPorId(idReserva);

        if (reserva == null)
        {
            throw new ReservaNoEncontradaException(
                    "No se ha encontrado una reserva con el ID "
                            + idReserva
            );
        }

        if (reserva.getEstado() == EstadoReserva.CANCELADA)
        {
            return false;
        }

        return reservaDAO.cancelar(idReserva);
    }

    // Al comprobar disponibilidad le pasamos el id para que la reserva no choque consigo misma al
    // cambiarle las fechas
    public boolean modificarReserva(
            int idReserva,
            Reserva nuevosDatos)
            throws ReservaNoEncontradaException,
            FechaReservaInvalidaException,
            HabitacionNoDisponibleException,
            DAOException
    {
        Reserva reserva = reservaDAO.buscarPorId(idReserva);

        if (reserva == null)
        {
            throw new ReservaNoEncontradaException(
                    "No se ha encontrado una reserva con el ID "
                            + idReserva
            );
        }

        if (nuevosDatos == null)
        {
            return false;
        }

        if (nuevosDatos.getNumeroPersonas() <= 0)
        {
            return false;
        }

        if (nuevosDatos.getCliente() == null
                || nuevosDatos.getHotel() == null)
        {
            return false;
        }

        if (clienteDAO.buscarPorId(nuevosDatos.getCliente().getIdCliente()) == null
                || hotelDAO.buscarPorId(nuevosDatos.getHotel().getIdHotel()) == null)
        {
            return false;
        }

        if (nuevosDatos.getHabitaciones() == null
                || nuevosDatos.getHabitaciones().isEmpty()
                || hayHabitacionesNulas(
                        nuevosDatos.getHabitaciones()))
        {
            return false;
        }

        if (hayHabitacionesDuplicadas(
                nuevosDatos.getHabitaciones()))
        {
            return false;
        }

        if (!validarCapacidad(
                nuevosDatos.getHabitaciones(),
                nuevosDatos.getNumeroPersonas()))
        {
            return false;
        }

        if (nuevosDatos.getFechaEntrada() == null
                || nuevosDatos.getFechaSalida() == null)
        {
            throw new FechaReservaInvalidaException(
                    "Las fechas de entrada y salida son obligatorias."
            );
        }

        if (!validarFechas(
                nuevosDatos.getFechaEntrada(),
                nuevosDatos.getFechaSalida()))
        {
            throw new FechaReservaInvalidaException(
                    "Fechas inválidas. Entrada: "
                            + nuevosDatos.getFechaEntrada()
                            + ", salida: "
                            + nuevosDatos.getFechaSalida()
            );
        }

        for (Habitacion habitacion
                : nuevosDatos.getHabitaciones())
        {
            if (!perteneceAlHotel(habitacion, nuevosDatos.getHotel()))
            {
                return false;
            }

            if (!habitacionController.estaHabitacionDisponible(
                    habitacion,
                    nuevosDatos.getFechaEntrada(),
                    nuevosDatos.getFechaSalida(),
                    idReserva))
            {
                throw new HabitacionNoDisponibleException(
                        "La habitación "
                                + habitacion.getNumeroHabitacion()
                                + " no está disponible para las fechas seleccionadas."
                );
            }
        }

        double nuevoImporte = calcularImporte(
                nuevosDatos.getFechaEntrada(),
                nuevosDatos.getFechaSalida(),
                nuevosDatos.getHabitaciones()
        );

        nuevosDatos.setIdReserva(idReserva);
        nuevosDatos.setImporteTotal(nuevoImporte);
        nuevosDatos.setEstado(reserva.getEstado());

        return reservaDAO.actualizar(nuevosDatos);
    }

    public List<Reserva> buscarReservasPorCliente(int idCliente)
            throws DAOException
    {
        return reservaDAO.buscarPorCliente(idCliente);
    }

    public List<Reserva> buscarReservasPorHotel(int idHotel)
            throws DAOException
    {
        return reservaDAO.buscarPorHotel(idHotel);
    }

    public List<Reserva> buscarReservasPorFechaEntrada(LocalDate fechaEntrada)
            throws DAOException
    {
        return reservaDAO.buscarPorFechaEntrada(fechaEntrada);
    }

    public List<Reserva> buscarReservasPorFechaSalida(LocalDate fechaSalida)
            throws DAOException
    {
        return reservaDAO.buscarPorFechaSalida(fechaSalida);
    }

    public List<Reserva> buscarReservasPorEstado(EstadoReserva estado)
            throws DAOException
    {
        return reservaDAO.buscarPorEstado(estado);
    }

    private boolean perteneceAlHotel(
            Habitacion habitacion,
            Hotel hotel)
    {
        return habitacion.getHotel() != null
                && habitacion.getHotel().getIdHotel() == hotel.getIdHotel();
    }

    private boolean validarCapacidad(
            List<Habitacion> habitaciones,
            int numeroPersonas)
    {
        int capacidadTotal = 0;

        for (Habitacion habitacion : habitaciones)
        {
            capacidadTotal += habitacion.getCapacidad();
        }

        return capacidadTotal >= numeroPersonas;
    }

    private boolean hayHabitacionesDuplicadas(
            List<Habitacion> habitaciones)
    {
        Set<Integer> idsHabitaciones = new HashSet<>();

        for (Habitacion habitacion : habitaciones)
        {
            if (!idsHabitaciones.add(
                    habitacion.getIdHabitacion()))
            {
                return true;
            }
        }

        return false;
    }

    private boolean hayHabitacionesNulas(
            List<Habitacion> habitaciones)
    {
        for (Habitacion habitacion : habitaciones)
        {
            if (habitacion == null)
            {
                return true;
            }
        }

        return false;
    }
}
