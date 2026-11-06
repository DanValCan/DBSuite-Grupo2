package dbsuite.modelo.dao.mysql;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.EstadoReserva;
import dbsuite.modelo.Habitacion;
import dbsuite.modelo.Hotel;
import dbsuite.modelo.Reserva;
import dbsuite.modelo.dao.ConexionBD;
import dbsuite.modelo.dao.DAOException;
import dbsuite.modelo.dao.ReservaDAO;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAOMySQL implements ReservaDAO {

    private static final String SELECT_IDS = "SELECT idReserva FROM reserva";

    // Dos pasos dentro de una sola transaccion la reserva y luego cada habitacion porque si falla la
    // tercera el rollback borra tambien la reserva
    @Override
    public void insertar(Reserva reserva) throws DAOException {
        String sql = "{CALL sp_insertar_reserva(?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection con = ConexionBD.getConexion()) {
            con.setAutoCommit(false);

            try {
                int idReserva;

                try (CallableStatement cs = con.prepareCall(sql)) {
                    cs.setInt(1, reserva.getCliente().getIdCliente());
                    cs.setInt(2, reserva.getHotel().getIdHotel());
                    cs.setDate(3, Date.valueOf(reserva.getFechaEntrada()));
                    cs.setDate(4, Date.valueOf(reserva.getFechaSalida()));
                    cs.setInt(5, reserva.getNumeroPersonas());
                    cs.setBigDecimal(6, dinero(reserva.getImporteTotal()));
                    cs.setString(7, reserva.getEstado().name());
                    cs.registerOutParameter(8, Types.INTEGER);

                    cs.execute();
                    idReserva = cs.getInt(8);
                }

                agregarHabitaciones(con, idReserva, reserva.getHabitaciones());

                con.commit();
                reserva.setIdReserva(idReserva);
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new DAOException("Error al insertar la reserva: " + e.getMessage(), e);
        }
    }

    // Borramos todas las habitaciones y las volvemos a meter ya que es mas simple que comparar cual
    // sobra y cual falta y todo va dentro de la transaccion
    @Override
    public boolean actualizar(Reserva reserva) throws DAOException {
        String sql = "{CALL sp_actualizar_reserva(?, ?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection con = ConexionBD.getConexion()) {
            con.setAutoCommit(false);

            try {
                int filas;

                try (CallableStatement cs = con.prepareCall(sql)) {
                    cs.setInt(1, reserva.getIdReserva());
                    cs.setInt(2, reserva.getCliente().getIdCliente());
                    cs.setInt(3, reserva.getHotel().getIdHotel());
                    cs.setDate(4, Date.valueOf(reserva.getFechaEntrada()));
                    cs.setDate(5, Date.valueOf(reserva.getFechaSalida()));
                    cs.setInt(6, reserva.getNumeroPersonas());
                    cs.setBigDecimal(7, dinero(reserva.getImporteTotal()));
                    cs.setString(8, reserva.getEstado().name());
                    cs.registerOutParameter(9, Types.INTEGER);

                    cs.execute();
                    filas = cs.getInt(9);
                }

                if (filas == 0) {
                    con.rollback();
                    return false;
                }

                try (CallableStatement cs = con.prepareCall("{CALL sp_eliminar_habitaciones_reserva(?)}")) {
                    cs.setInt(1, reserva.getIdReserva());
                    cs.execute();
                }

                agregarHabitaciones(con, reserva.getIdReserva(), reserva.getHabitaciones());

                con.commit();
                return true;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new DAOException("Error al actualizar la reserva: " + e.getMessage(), e);
        }
    }

    // Cancelar cambia el estado y no borra la fila ya que asi no se pierde el historial de la reserva
    @Override
    public boolean cancelar(int idReserva) throws DAOException {
        String sql = "{CALL sp_cambiar_estado_reserva(?, ?, ?)}";

        try (Connection con = ConexionBD.getConexion()) {
            con.setAutoCommit(false);

            try (CallableStatement cs = con.prepareCall(sql)) {
                cs.setInt(1, idReserva);
                cs.setString(2, EstadoReserva.CANCELADA.name());
                cs.registerOutParameter(3, Types.INTEGER);

                cs.execute();
                con.commit();

                return cs.getInt(3) > 0;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new DAOException("Error al cancelar la reserva: " + e.getMessage(), e);
        }
    }

    @Override
    public Reserva buscarPorId(int idReserva) throws DAOException {
        try (Connection con = ConexionBD.getConexion()) {
            return cargarReserva(con, idReserva);
        } catch (SQLException e) {
            throw new DAOException("Error al buscar la reserva: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Reserva> listar() throws DAOException {
        return consultar(SELECT_IDS + " ORDER BY idReserva");
    }

    @Override
    public List<Reserva> buscarPorCliente(int idCliente) throws DAOException {
        return consultar(SELECT_IDS + " WHERE idCliente = ? ORDER BY idReserva", idCliente);
    }

    @Override
    public List<Reserva> buscarPorHotel(int idHotel) throws DAOException {
        return consultar(SELECT_IDS + " WHERE idHotel = ? ORDER BY idReserva", idHotel);
    }

    @Override
    public List<Reserva> buscarPorEstado(EstadoReserva estado) throws DAOException {
        return consultar(SELECT_IDS + " WHERE estado = ? ORDER BY idReserva", estado.name());
    }

    @Override
    public List<Reserva> buscarPorFechaEntrada(LocalDate fechaEntrada) throws DAOException {
        return consultar(
                SELECT_IDS + " WHERE fechaEntrada = ? ORDER BY idReserva",
                Date.valueOf(fechaEntrada)
        );
    }

    @Override
    public List<Reserva> buscarPorFechaSalida(LocalDate fechaSalida) throws DAOException {
        return consultar(
                SELECT_IDS + " WHERE fechaSalida = ? ORDER BY idReserva",
                Date.valueOf(fechaSalida)
        );
    }

    // Metodo comun para las seis busquedas con parametros variables para no repetir el mismo bucle
    // seis veces
    private List<Reserva> consultar(String sql, Object... parametros) throws DAOException {
        try (Connection con = ConexionBD.getConexion()) {
            List<Integer> ids = new ArrayList<>();

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                for (int i = 0; i < parametros.length; i++) {
                    ps.setObject(i + 1, parametros[i]);
                }

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        ids.add(rs.getInt(1));
                    }
                }
            }

            List<Reserva> reservas = new ArrayList<>();

            for (int id : ids) {
                reservas.add(cargarReserva(con, id));
            }

            return reservas;
        } catch (SQLException e) {
            throw new DAOException("Error al consultar reservas: " + e.getMessage(), e);
        }
    }

    // Recibe la conexion abierta para seguir dentro de la misma transaccion y prepara el
    // CallableStatement fuera del bucle para no prepararlo una vez por habitacion
    private void agregarHabitaciones(Connection con, int idReserva, List<Habitacion> habitaciones)
            throws SQLException {
        try (CallableStatement cs = con.prepareCall("{CALL sp_agregar_habitacion_reserva(?, ?)}")) {
            for (Habitacion habitacion : habitaciones) {
                cs.setInt(1, idReserva);
                cs.setInt(2, habitacion.getIdHabitacion());
                cs.execute();
            }
        }
    }

    // Reconstruye la reserva entera con su cliente su hotel y sus habitaciones y filtramos de las del
    // hotel para que sean los mismos objetos
    private Reserva cargarReserva(Connection con, int idReserva) throws SQLException {
        String sql = "SELECT idCliente, idHotel, fechaEntrada, fechaSalida, numeroPersonas, "
                + "importeTotal, estado FROM reserva WHERE idReserva = ?";

        int idCliente;
        int idHotel;
        LocalDate fechaEntrada;
        LocalDate fechaSalida;
        int numeroPersonas;
        double importeTotal;
        EstadoReserva estado;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idReserva);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }

                idCliente = rs.getInt("idCliente");
                idHotel = rs.getInt("idHotel");
                fechaEntrada = rs.getDate("fechaEntrada").toLocalDate();
                fechaSalida = rs.getDate("fechaSalida").toLocalDate();
                numeroPersonas = rs.getInt("numeroPersonas");
                importeTotal = rs.getDouble("importeTotal");
                estado = EstadoReserva.valueOf(rs.getString("estado"));
            }
        }

        Cliente cliente = ClienteDAOMySQL.buscarPorId(con, idCliente);
        Hotel hotel = HotelDAOMySQL.cargarConHabitaciones(con, idHotel);

        List<Integer> idsHabitaciones = new ArrayList<>();

        String sqlHabitaciones = "SELECT idHabitacion FROM reserva_habitacion "
                + "WHERE idReserva = ? ORDER BY idHabitacion";

        try (PreparedStatement ps = con.prepareStatement(sqlHabitaciones)) {
            ps.setInt(1, idReserva);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    idsHabitaciones.add(rs.getInt("idHabitacion"));
                }
            }
        }

        List<Habitacion> habitaciones = new ArrayList<>();

        if (hotel != null) {
            for (Habitacion habitacion : hotel.getHabitaciones()) {
                if (idsHabitaciones.contains(habitacion.getIdHabitacion())) {
                    habitaciones.add(habitacion);
                }
            }
        }

        Reserva reserva = new Reserva(
                idReserva, cliente, hotel, fechaEntrada, fechaSalida,
                numeroPersonas, importeTotal, estado);
        reserva.setHabitaciones(habitaciones);

        return reserva;
    }

    private BigDecimal dinero(double importe) {
        return BigDecimal.valueOf(importe).setScale(2, RoundingMode.HALF_UP);
    }
}
