package dbsuite.modelo.dao.implementaciones;

import dbsuite.modelo.EstadoReserva;
import dbsuite.modelo.Habitacion;
import dbsuite.modelo.Reserva;
import dbsuite.modelo.dao.interfaces.IReservasDAO;
import dbsuite.utilidad.Conexion;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservasDAO implements IReservasDAO {

    private Reserva crearReserva(ResultSet resultado) throws SQLException { //metodo interno
        int idReserva = resultado.getInt("idReserva");
        int idCliente = resultado.getInt("idCliente");

        LocalDate fechaEntrada = resultado.getObject("fechaEntrada", LocalDate.class);
        LocalDate fechaSalida = resultado.getObject("fechaSalida", LocalDate.class);

        int numeroPersonas = resultado.getInt("numeroPersonas");
        double importeTotal = resultado.getDouble("importeTotal");
        EstadoReserva estadoReserva = EstadoReserva.valueOf(resultado.getString("estadoReserva"));

        return new Reserva(idReserva, idCliente, fechaEntrada, fechaSalida, numeroPersonas, importeTotal, estadoReserva);
    }

    @Override
    public Reserva agregarReserva(
            Reserva reserva,
            List<Habitacion> habitaciones) {

        String sqlReserva = "INSERT INTO reservas "
                + "(fechaEntrada, fechaSalida, numeroPersonas, estadoReserva, importeTotal, idCliente) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        String sqlDetalle = "INSERT INTO detalleReservas "
                + "(idReserva, idHabitacion) VALUES (?, ?)";

        try (Connection conexion = Conexion.conectar()) {
            conexion.setAutoCommit(false);

            try {
                // INSERT RESERVA
                try (PreparedStatement sentencia = conexion.prepareStatement(
                        sqlReserva, Statement.RETURN_GENERATED_KEYS)) {

                    sentencia.setObject(1, reserva.getFechaEntrada());
                    sentencia.setObject(2, reserva.getFechaSalida());
                    sentencia.setInt(3, reserva.getNumeroPersonas());
                    sentencia.setString(4, reserva.getEstado().name());
                    sentencia.setDouble(5, reserva.getImporteTotal());
                    sentencia.setInt(6, reserva.getIdCliente());

                    int filas = sentencia.executeUpdate();
                    if (filas == 0) {
                        throw new SQLException("No se ha podido crear la reserva.");
                    }
                    try (ResultSet rs = sentencia.getGeneratedKeys()) {
                        if (rs.next()) {
                            reserva.setIdReserva(rs.getInt(1));
                        } else {
                            throw new SQLException("No se ha generado el ID.");
                        }
                    }
                }

                // INSERT DETALLE RESERVAS
                try (PreparedStatement sentencia = conexion.prepareStatement(sqlDetalle)) {
                    for (Habitacion habitacion : habitaciones) {
                        sentencia.setInt(1, reserva.getIdReserva());
                        sentencia.setInt(2, habitacion.getIdHabitacion());
                        sentencia.addBatch();
                    }
                    sentencia.executeBatch();
                }

                // CONFIRMAR TRANSACCIÓN
                conexion.commit();
                return reserva;

            } catch (SQLException e) {
                conexion.rollback();
                throw e;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean habitacionOcupada(int idHabitacion, String fechaEntrada, String fechaSalida, Integer idReservaIgnorar) {
        String sql = """
                SELECT EXISTS (
                    SELECT 1
                    FROM reservas
                    INNER JOIN detallereservas ON reservas.idReserva = detallereservas.idReserva
                    WHERE detallereservas.idHabitacion = ?
                        AND reservas.estadoReserva <> 'CANCELADA'
                        AND ? < reservas.fechaSalida
                        AND ? > reservas.fechaEntrada
                        AND (? IS NULL OR reservas.idReserva <> ?)
                );
                """;
        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idHabitacion);
            sentencia.setString(2, fechaEntrada);
            sentencia.setString(3, fechaSalida);

            if (idReservaIgnorar == null) {
                sentencia.setNull(4, java.sql.Types.INTEGER);
                sentencia.setNull(5, java.sql.Types.INTEGER);
            } else {
                sentencia.setInt(4, idReservaIgnorar);
                sentencia.setInt(5, idReservaIgnorar);
            }

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return resultado.getBoolean(1);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al comprobar disponibilidad", e);
        }
        return false;
    }

    @Override
    public List<Reserva> getReservas() {
        String sql = "SELECT * FROM reservas";
        List<Reserva> reservas = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    Reserva reserva = crearReserva(resultado);
                    reservas.add(reserva);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return reservas;
    }

    @Override
    public Reserva buscarReservaPorId(int idReserva) {
        String sql = "SELECT * FROM reservas WHERE idReserva = ?";
        Reserva reserva = null;
        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idReserva);
            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    reserva = crearReserva(resultado);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return reserva;

    }

    @Override
    public List<Reserva> obtenerReservasPorCliente(int idCliente) {
        String sql = "SELECT * FROM reservas WHERE idCliente = ?";

        List<Reserva> reservas = new ArrayList<>();
        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idCliente);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    Reserva reserva = crearReserva(resultado);
                    reservas.add(reserva);
                }

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return reservas;

    }

    @Override
    public Reserva modificarReserva(int idReserva, Reserva nuevosDatos, List<Habitacion> habitaciones) {
        String sqlReserva = """
                UPDATE reservas
                SET fechaEntrada = ?,
                    fechaSalida = ?,
                    numeroPersonas = ?,
                    estadoReserva = ?,
                    importeTotal = ?,
                    idCliente = ?
                WHERE idReserva = ?""";

        String sqlDetalleReserva = "DELETE FROM detalleReservas WHERE idReserva = ?";
        String sqlUpdateDetalleReserva = "INSERT INTO detalleReservas (idReserva, idHabitacion) VALUES (?, ?)";

        try (Connection conexion = Conexion.conectar()) {
            conexion.setAutoCommit(false);

            try {
                try (PreparedStatement sentencia = conexion.prepareStatement(sqlReserva)) {
                    sentencia.setObject(1, nuevosDatos.getFechaEntrada());
                    sentencia.setObject(2, nuevosDatos.getFechaSalida());
                    sentencia.setInt(3, nuevosDatos.getNumeroPersonas());
                    sentencia.setString(4, nuevosDatos.getEstado().name());
                    sentencia.setDouble(5, nuevosDatos.getImporteTotal());
                    sentencia.setInt(6, nuevosDatos.getIdCliente());
                    sentencia.setInt(7, idReserva);
                    int filas = sentencia.executeUpdate();
                    if (filas == 0) {
                        throw new SQLException("No se ha podido modificar la reserva");
                    }
                }
                try (PreparedStatement sentencia = conexion.prepareStatement(sqlDetalleReserva)) {
                    sentencia.setInt(1, idReserva);
                    sentencia.executeUpdate();
                }
                try (PreparedStatement sentencia = conexion.prepareStatement(sqlUpdateDetalleReserva)) {
                    for (Habitacion habitacion : habitaciones) {
                        sentencia.setInt(1, idReserva);
                        sentencia.setInt(2, habitacion.getIdHabitacion());
                        sentencia.addBatch();
                    }
                    sentencia.executeBatch();
                }
                conexion.commit();
                return nuevosDatos;

            } catch (SQLException e) {
                conexion.rollback();
                throw e;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Reserva> buscarReservasPorHotel(int idHotel) {
        String sql = """
                SELECT DISTINCT reservas.*
                FROM reservas
                JOIN detallereservas ON reservas.idReserva = detallereservas.idReserva
                JOIN habitaciones ON detallereservas.idHabitacion = habitaciones.idHabitacion
                WHERE habitaciones.idHotel = ?;
                """;
        List<Reserva> reservas = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idHotel);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    Reserva reserva = crearReserva(resultado);
                    reservas.add(reserva);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return reservas;
    }

    @Override
    public List<Reserva> buscarReservasPorFechaEntrada(LocalDate fechaEntrada) {
        String sql = "SELECT * FROM reservas WHERE fechaEntrada = ?";
        List<Reserva> reservas = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setObject(1, fechaEntrada);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    Reserva reserva = crearReserva(resultado);
                    reservas.add(reserva);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return reservas;
    }

    @Override
    public List<Reserva> buscarReservasPorFechaSalida(LocalDate fechaSalida) {
        String sql = "SELECT * FROM reservas WHERE fechaSalida = ?";
        List<Reserva> reservas = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setObject(1, fechaSalida);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    Reserva reserva = crearReserva(resultado);
                    reservas.add(reserva);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return reservas;
    }

    @Override
    public List<Reserva> buscarReservasPorEstado(EstadoReserva estado) {
        String sql = "SELECT * FROM reservas WHERE estadoReserva = ?";
        List<Reserva> reservas = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, estado.name());

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    Reserva reserva = crearReserva(resultado);
                    reservas.add(reserva);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return reservas;
    }

    @Override
    public boolean cambiarEstadoReserva(int idReserva, EstadoReserva estado) {
        String sql = """
                            UPDATE reservas
                            SET estadoReserva = ?
                            WHERE idReserva = ?;
                """;
        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, estado.name());
            sentencia.setInt(2, idReserva);
            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }

    @Override
    public boolean eliminarReserva(int idReserva) {

        String sqlDetalle = "DELETE FROM detalleReservas WHERE idReserva = ?";
        String sqlReserva = "DELETE FROM reservas WHERE idReserva = ?";

        try (Connection conexion = Conexion.conectar()) {

            conexion.setAutoCommit(false);

            try (PreparedStatement sentenciaDetalle =
                         conexion.prepareStatement(sqlDetalle);
                 PreparedStatement sentenciaReserva =
                         conexion.prepareStatement(sqlReserva)) {

                // Primero eliminamos las habitaciones asociadas.
                sentenciaDetalle.setInt(1, idReserva);
                sentenciaDetalle.executeUpdate();

                // Después eliminamos la reserva.
                sentenciaReserva.setInt(1, idReserva);
                int filasEliminadas = sentenciaReserva.executeUpdate();

                conexion.commit();

                return filasEliminadas > 0;

            } catch (SQLException e) {
                conexion.rollback();
                return false;
            }

        } catch (SQLException e) {
            return false;
        }
    }

}
