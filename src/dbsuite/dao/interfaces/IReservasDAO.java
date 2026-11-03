package dbsuite.dao.interfaces;

import dbsuite.modelo.Habitacion;
import dbsuite.modelo.Reserva;

import java.util.List;

public interface IReservasDAO {
    boolean habitacionOcupada(int idHabitacion, String fechaEntrada, String fechaSalida, Integer idReservaIgnorar);
    List<Reserva> getReservas();
    Reserva buscarReservaPorId(int idReserva);
    boolean agregarReserva(Reserva reserva);
    List<Reserva> obtenerReservasPorCliente(int idCliente);
   
}
