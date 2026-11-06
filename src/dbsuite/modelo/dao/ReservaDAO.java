package dbsuite.modelo.dao;

import dbsuite.modelo.EstadoReserva;
import dbsuite.modelo.Reserva;

import java.time.LocalDate;
import java.util.List;

// No hay eliminar sino cancelar ya que borrar una reserva perderia el historial y el hotel
// necesita saber que existio
public interface ReservaDAO {

    void insertar(Reserva reserva) throws DAOException;

    boolean actualizar(Reserva reserva) throws DAOException;

    boolean cancelar(int idReserva) throws DAOException;

    Reserva buscarPorId(int idReserva) throws DAOException;

    List<Reserva> listar() throws DAOException;

    List<Reserva> buscarPorCliente(int idCliente) throws DAOException;

    List<Reserva> buscarPorHotel(int idHotel) throws DAOException;

    List<Reserva> buscarPorEstado(EstadoReserva estado) throws DAOException;

    List<Reserva> buscarPorFechaEntrada(LocalDate fechaEntrada) throws DAOException;

    List<Reserva> buscarPorFechaSalida(LocalDate fechaSalida) throws DAOException;
}
