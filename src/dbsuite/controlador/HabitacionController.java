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
    public boolean agregarHabitacion(Hotel hotel, Habitacion habitacion) {
        return datos.agregarHabitacion(habitacion, hotel.getIdHotel());
    }
    public Habitacion buscarHabitacionPorId(int idHabitacion) {
        return datos.obtenerHabitacionPorId(idHabitacion);
    }

    public boolean eliminarHabitacion(int idHabitacion)
    {
        return datos.eliminarHabitacion(idHabitacion);
    }

    public List<Habitacion> filtrarHabitacionesPorCapacidad(Hotel hotel, int numeroPersonas) {
        return datos.obtenerHabitacionesCapacidad(hotel, numeroPersonas);
    }
    public List<Habitacion> obtenerHabitacionesPorReserva(Reserva reserva){
        return datos.obtenerHabitacionesPorReserva(reserva);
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
            Integer idReservaIgnorar) {

        String fEntrada = fechaEntrada.toString();
        String fSalida = fechaSalida.toString();
        return datos.estaHabitacionDisponible(habitacion, fEntrada, fSalida, idReservaIgnorar);
    }

    public List<Habitacion> buscarHabitacionesDisponibles(
            Hotel hotel,
            LocalDate fechaEntrada,
            LocalDate fechaSalida)
    {
        String fEntrada = fechaEntrada.toString();
        String fSalida = fechaSalida.toString();

        return datos.buscarHabitacionesDisponibles(hotel, fEntrada, fSalida);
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

    public List<Habitacion> filtrarHabitacionesPorTipo(Hotel hotel, Class<? extends Habitacion> tipo) {
        String tipoHabitacion = tipo.getSimpleName();
        return datos.filtrarHabitacionesPorTipo(hotel.getIdHotel(), tipoHabitacion);
    }

    public List<Habitacion> buscarHabitacionesDisponiblesPorTipo(
            Hotel hotel,
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            Class<? extends Habitacion> tipo)
    {
        
        String fEntrada = fechaEntrada.toString();
        String fSalida = fechaSalida.toString();
        String sTipo = tipo.getSimpleName();
        return datos.buscarHabitacionesDisponiblesPorTipo(hotel, sTipo, fEntrada, fSalida);
    }
}
