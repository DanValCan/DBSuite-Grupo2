package dbsuite.controlador;

import dbsuite.modelo.EstadoReserva;
import dbsuite.modelo.Habitacion;
import dbsuite.modelo.Hotel;
import dbsuite.modelo.Reserva;
import dbsuite.modelo.dao.HabitacionDAO;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class HabitacionDAOEnMemoria implements HabitacionDAO
{
    private final List<Reserva> reservas;
    private int siguienteId = 1;

    HabitacionDAOEnMemoria(List<Reserva> reservas)
    {
        this.reservas = reservas;
    }

    @Override
    public void insertar(Hotel hotel, Habitacion habitacion)
    {
        if (habitacion.getIdHabitacion() == 0)
        {
            habitacion.setIdHabitacion(siguienteId++);
        }

        hotel.agregarHabitacion(habitacion);
    }

    @Override
    public boolean eliminar(Hotel hotel, int idHabitacion)
    {
        for (Habitacion habitacion : new ArrayList<>(hotel.getHabitaciones()))
        {
            if (habitacion.getIdHabitacion() == idHabitacion)
            {
                return hotel.eliminarHabitacion(habitacion);
            }
        }

        return false;
    }

    @Override
    public List<Habitacion> buscarDisponibles(
            Hotel hotel, LocalDate fechaEntrada, LocalDate fechaSalida)
    {
        List<Habitacion> disponibles = new ArrayList<>();

        for (Habitacion habitacion : hotel.getHabitaciones())
        {
            if (estaDisponible(habitacion.getIdHabitacion(), fechaEntrada, fechaSalida, null))
            {
                disponibles.add(habitacion);
            }
        }

        return disponibles;
    }

    @Override
    public boolean estaDisponible(
            int idHabitacion,
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            Integer idReservaIgnorar)
    {
        for (Reserva reserva : reservas)
        {
            if (idReservaIgnorar != null
                    && reserva.getIdReserva() == idReservaIgnorar)
            {
                continue;
            }

            if (reserva.getEstado() == EstadoReserva.CANCELADA)
            {
                continue;
            }

            for (Habitacion habitacion : reserva.getHabitaciones())
            {
                if (habitacion.getIdHabitacion() != idHabitacion)
                {
                    continue;
                }

                if (fechaEntrada.isBefore(reserva.getFechaSalida())
                        && fechaSalida.isAfter(reserva.getFechaEntrada()))
                {
                    return false;
                }
            }
        }

        return true;
    }
}
