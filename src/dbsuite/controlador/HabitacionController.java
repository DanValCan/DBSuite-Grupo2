package dbsuite.controlador;

import dbsuite.modelo.Habitacion;
import dbsuite.modelo.Hotel;
import dbsuite.modelo.Reserva;
import dbsuite.modelo.dao.DAOException;
import dbsuite.modelo.dao.HabitacionDAO;
import dbsuite.modelo.dao.ReservaDAO;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HabitacionController
{
    private final HabitacionDAO habitacionDAO;
    private final ReservaDAO reservaDAO;

    // Necesita el DAO de reservas ademas del suyo ya que antes de borrar una habitacion hay que mirar
    // si esta reservada
    public HabitacionController(HabitacionDAO habitacionDAO, ReservaDAO reservaDAO)
    {
        this.habitacionDAO = habitacionDAO;
        this.reservaDAO = reservaDAO;
    }

    // Sin throws porque no toca la base de datos ya que el hotel llega con sus habitaciones cargadas
    // dentro
    public List<Habitacion> listarHabitaciones(Hotel hotel)
    {
        return hotel.getHabitaciones();
    }

    public void agregarHabitacion(Hotel hotel, Habitacion habitacion)
            throws DAOException
    {
        habitacionDAO.insertar(hotel, habitacion);
    }

    public Habitacion buscarHabitacionPorId(Hotel hotel, int idHabitacion)
    {
        for (Habitacion habitacion : hotel.getHabitaciones())
        {
            if (habitacion.getIdHabitacion() == idHabitacion)
            {
                return habitacion;
            }
        }

        return null;
    }

    // Revisamos las reservas del hotel antes de borrar igual que hacemos con los clientes
    public boolean eliminarHabitacion(Hotel hotel, int idHabitacion)
            throws DAOException
    {
        Habitacion habitacion =
                buscarHabitacionPorId(hotel, idHabitacion);

        if (habitacion == null)
        {
            return false;
        }

        for (Reserva reserva : reservaDAO.buscarPorHotel(hotel.getIdHotel()))
        {
            for (Habitacion reservada : reserva.getHabitaciones())
            {
                if (reservada.getIdHabitacion() == idHabitacion)
                {
                    return false;
                }
            }
        }

        return habitacionDAO.eliminar(hotel, idHabitacion);
    }

    public List<Habitacion> filtrarHabitacionesPorCapacidad(
            Hotel hotel,
            int numeroPersonas)
    {
        List<Habitacion> encontradas = new ArrayList<>();

        for (Habitacion habitacion : hotel.getHabitaciones())
        {
            if (habitacion.getCapacidad() >= numeroPersonas)
            {
                encontradas.add(habitacion);
            }
        }

        return encontradas;
    }

    public boolean estaHabitacionDisponible(
            Habitacion habitacion,
            LocalDate fechaEntrada,
            LocalDate fechaSalida)
            throws DAOException
    {
        return estaHabitacionDisponible(
                habitacion,
                fechaEntrada,
                fechaSalida,
                null
        );
    }

    // El Integer va con mayuscula para poder pasar null cuando no hay que ignorar ninguna reserva ya
    // que un int no puede ser null
    public boolean estaHabitacionDisponible(
            Habitacion habitacion,
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            Integer idReservaIgnorar)
            throws DAOException
    {
        return habitacionDAO.estaDisponible(
                habitacion.getIdHabitacion(),
                fechaEntrada,
                fechaSalida,
                idReservaIgnorar
        );
    }

    public List<Habitacion> buscarHabitacionesDisponibles(
            Hotel hotel,
            LocalDate fechaEntrada,
            LocalDate fechaSalida)
            throws DAOException
    {
        return habitacionDAO.buscarDisponibles(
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
        return buscarHabitacionesDisponibles(
                hotel,
                fechaEntrada,
                fechaSalida
        ).size();
    }

    public List<Habitacion> filtrarHabitacionesPorTipo(
            Hotel hotel,
            Class<? extends Habitacion> tipo)
    {
        List<Habitacion> encontradas = new ArrayList<>();

        for (Habitacion habitacion : hotel.getHabitaciones())
        {
            if (tipo.isInstance(habitacion))
            {
                encontradas.add(habitacion);
            }
        }

        return encontradas;
    }

    public List<Habitacion> buscarHabitacionesDisponiblesPorTipo(
            Hotel hotel,
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            Class<? extends Habitacion> tipo)
            throws DAOException
    {
        List<Habitacion> encontradas = new ArrayList<>();

        List<Habitacion> disponibles =
                buscarHabitacionesDisponibles(
                        hotel,
                        fechaEntrada,
                        fechaSalida
                );

        for (Habitacion habitacion : disponibles)
        {
            if (tipo.isInstance(habitacion))
            {
                encontradas.add(habitacion);
            }
        }

        return encontradas;
    }
}
