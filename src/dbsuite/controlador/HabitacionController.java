package dbsuite.controlador;

import dbsuite.modelo.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HabitacionController
{
    private Datos datos;

    public HabitacionController(Datos datos)
    {
        this.datos = datos;
    }
    public List<Habitacion> listarHabitaciones(Hotel hotel)
    {
        return datos.obtenerHabitacionesHotel(hotel);
    }

    public void agregarHabitacion(Hotel hotel, Habitacion habitacion)
    {
        hotel.agregarHabitacion(habitacion);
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

    public boolean eliminarHabitacion(Hotel hotel, int idHabitacion)
    {
        Habitacion habitacion =
                buscarHabitacionPorId(hotel, idHabitacion);

        if (habitacion == null)
        {
            return false;
        }

        for (Reserva reserva : datos.getReservas())
        {
            if (reserva.getHabitaciones().contains(habitacion))
            {
                return false;
            }
        }

        return hotel.eliminarHabitacion(habitacion);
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

    /**
     * Comprueba la disponibilidad usando intervalos de estancia semiabiertos:
     * la fecha de salida de una reserva no bloquea una nueva entrada ese día.
     * Las reservas canceladas no ocupan la habitación.
     */
    public boolean estaHabitacionDisponible(
            Habitacion habitacion,
            LocalDate fechaEntrada,
            LocalDate fechaSalida)
    {
        return estaHabitacionDisponible(
                habitacion,
                fechaEntrada,
                fechaSalida,
                null
        );
    }

    /**
     * Comprueba la disponibilidad excluyendo, si se indica, la reserva que se
     * está modificando.
     */
    public boolean estaHabitacionDisponible(
            Habitacion habitacion,
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            Integer idReservaIgnorar)
    {
        for (Reserva reserva : datos.getReservas())
        {
            if (idReservaIgnorar != null
                    && reserva.getIdReserva() == idReservaIgnorar)
            {
                continue;
            }

            if (reserva.getHabitaciones().contains(habitacion))
            {
                if (reserva.getEstado() != EstadoReserva.CANCELADA)
                {
                    if (fechaEntrada.isBefore(reserva.getFechaSalida())
                            && fechaSalida.isAfter(reserva.getFechaEntrada()))
                    {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    public List<Habitacion> buscarHabitacionesDisponibles(
            Hotel hotel,
            LocalDate fechaEntrada,
            LocalDate fechaSalida)
    {
        List<Habitacion> disponibles = new ArrayList<>();

        for (Habitacion habitacion : hotel.getHabitaciones())
        {
            if (estaHabitacionDisponible(
                    habitacion,
                    fechaEntrada,
                    fechaSalida))
            {
                disponibles.add(habitacion);
            }
        }

        return disponibles;
    }

    public int contarHabitacionesDisponibles(
            Hotel hotel,
            LocalDate fechaEntrada,
            LocalDate fechaSalida)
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
