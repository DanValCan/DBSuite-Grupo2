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

    public void agregarHabitacion(Hotel hotel, Habitacion habitacion) {
        datos.agregarHabitacion(habitacion, hotel.getIdHotel());
    }

    public Habitacion buscarHabitacionPorId(Hotel hotel, int idHabitacion) {
        return datos.obtenerHabitacionPorId(hotel.getIdHotel(), idHabitacion);
    }

    public boolean eliminarHabitacion(Hotel hotel, int idHabitacion)
    {
        Habitacion habitacion =
                buscarHabitacionPorId(hotel, idHabitacion); //TODO esto podemos eliminarlo a menos que quiera comprobar que la hab pertenece al hotel

        if (habitacion == null)
        {
            return false;
        }

        return datos.eliminarHabitacion(habitacion.getIdHabitacion());
    }

    public List<Habitacion> filtrarHabitacionesPorCapacidad(Hotel hotel, int numeroPersonas) {
        return datos.obtenerHabitacionesCapacidad(hotel, numeroPersonas);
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
    public boolean estaHabitacionDisponible( //TODO cuando haga reservas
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
        String tipoHabitacion = tipo.getSimpleName();
        return datos.filtrarHabitacionesPorTipo(hotel.getIdHotel(), tipoHabitacion);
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
