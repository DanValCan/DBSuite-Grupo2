package dbsuite.dao;

import dbsuite.modelo.Reserva;
import java.util.List;

public interface ReservaDAO {
    boolean insertarReserva(Reserva reserva);
    boolean actualizarReserva(Reserva reserva);
    boolean eliminarReserva(Reserva reserva);
    List<Reserva> listarReservas();
    Reserva buscarReserva(Reserva reserva);
}
