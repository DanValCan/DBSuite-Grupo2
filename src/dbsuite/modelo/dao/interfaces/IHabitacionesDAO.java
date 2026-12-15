package dbsuite.modelo.dao.interfaces;

import dbsuite.modelo.Habitacion;

import java.time.LocalDate;
import java.util.List;

public interface IHabitacionesDAO {

    List<Habitacion> obtenerListaHabitaciones();

    List<Habitacion> obtenerHabitacionesHotel(int idHotel);

    boolean agregarHabitacion(Habitacion habitacion, int idHotel);

    Habitacion obtenerHabitacionPorId(int idHabitacion);

    boolean eliminarHabitacion(int idHabitacion);

    List<Habitacion> obtenerHabitacionesCapacidad(int idHotel, int capacidad);

    List<Habitacion> filtrarHabitacionesPorTipo(int idHotel, String tipo);

    List<Habitacion> buscarHabitacionesDisponibles(int idHotel, LocalDate fEntrada, LocalDate fSalida);

    List<Habitacion> buscarHabitacionesDisponiblesPorTipo(int idHotel, String tipo, LocalDate fEntrada, LocalDate fSalida);

    List<Habitacion> obtenerHabitacionesPorReserva(int idReserva);

    int obtenerCapacidadListaHabitaciones(int idReserva);
}
