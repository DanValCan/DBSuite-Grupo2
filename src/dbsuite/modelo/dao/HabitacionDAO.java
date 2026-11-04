package dbsuite.modelo.dao;

import dbsuite.modelo.Habitacion;
import dbsuite.modelo.Hotel;

import java.time.LocalDate;
import java.util.List;

// insertar recibe el hotel ademas de la habitacion ya que una habitacion no existe sola y asi el
// DAO mantiene enlazados los dos objetos
public interface HabitacionDAO {

    void insertar(Hotel hotel, Habitacion habitacion) throws DAOException;

    boolean eliminar(Hotel hotel, int idHabitacion) throws DAOException;

    List<Habitacion> buscarDisponibles(Hotel hotel, LocalDate fechaEntrada, LocalDate fechaSalida)
            throws DAOException;

    boolean estaDisponible(int idHabitacion, LocalDate fechaEntrada, LocalDate fechaSalida,
                           Integer idReservaIgnorar) throws DAOException;
}
