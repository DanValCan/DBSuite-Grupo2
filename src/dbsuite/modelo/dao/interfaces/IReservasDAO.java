package dbsuite.modelo.dao.interfaces;

import dbsuite.modelo.EstadoReserva;
import dbsuite.modelo.Habitacion;
import dbsuite.modelo.Reserva;

import java.time.LocalDate;
import java.util.List;

public interface IReservasDAO {
    boolean habitacionOcupada(int idHabitacion, LocalDate fechaEntrada, LocalDate fechaSalida, Integer idReservaIgnorar);

    Reserva agregarReserva(Reserva reserva, List<Habitacion> habitaciones);

    Reserva modificarReserva(int idReserva, Reserva nuevosDatos, List<Habitacion> habitaciones);

    boolean cambiarEstadoReserva(int idReserva, EstadoReserva estado);

    List<Reserva> getReservas();

    Reserva buscarReservaPorId(int idReserva);

    List<Reserva> obtenerReservasPorCliente(int idCliente);

    List<Reserva> buscarReservasPorHotel(int idHotel);

    List<Reserva> buscarReservasPorFechaEntrada(LocalDate fechaEntrada);

    List<Reserva> buscarReservasPorFechaSalida(LocalDate fechaSalida);

    List<Reserva> buscarReservasPorEstado(EstadoReserva estado);

    boolean eliminarReserva(int idReserva);

}
