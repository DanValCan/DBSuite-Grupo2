package dbsuite.dao.interfaces;

import dbsuite.modelo.Habitacion;
import dbsuite.modelo.Reserva;

import java.util.List;

public interface IReservasDAO {
    boolean habitacionOcupada(int idHabitacion, String fechaEntrada, String fechaSalida, Integer idReservaIgnorar);
    List<Reserva> getReservas();
    Reserva buscarReservaPorId(int idReserva);
    Reserva agregarReserva(Reserva reserva, List<Habitacion> habitaciones);
    List<Reserva> obtenerReservasPorCliente(int idCliente);
   Reserva modificarReserva(int idReserva, Reserva nuevosDatos, List<Habitacion> habitaciones);
}
