package dbsuite.dao.interfaces;

import dbsuite.modelo.Habitacion;
import java.util.List;

public interface IHabitacionesDAO {

    List<Habitacion> obtenerListaHabitaciones();
    List<Habitacion> obtenerHabitacionesHotel(int idHotel);

    boolean agregarHabitacion(Habitacion habitacion);
}
