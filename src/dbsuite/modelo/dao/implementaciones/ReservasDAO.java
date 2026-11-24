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
import java.util.StringJoiner;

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

        String sql = "{CALL sp_agregarReserva(?,?,?,?,?,?,?,?)}";

        try (Connection conexion = Conexion.conectar()) {
            CallableStatement sentencia = conexion.prepareCall(sql);

            sentencia.setDate(1, java.sql.Date.valueOf(reserva.getFechaEntrada()));
            sentencia.setDate(2, java.sql.Date.valueOf(reserva.getFechaSalida()));
            sentencia.setInt(3, reserva.getNumeroPersonas());
            sentencia.setString(4, reserva.getEstado().name());
            sentencia.setDouble(5, reserva.getImporteTotal());
            sentencia.setInt(6, reserva.getIdCliente());

            // IDs de habitaciones en formato JSON
            StringJoiner idsHabitaciones = new StringJoiner(",", "[", "]");

            for (Habitacion habitacion : habitaciones) {
                idsHabitaciones.add(String.valueOf(habitacion.getIdHabitacion()));
            }

            sentencia.setString(7, idsHabitaciones.toString());

            //Salida
            sentencia.registerOutParameter(8, Types.INTEGER);

            sentencia.execute();

            int idReserva = sentencia.getInt(8);
            reserva.setIdReserva(idReserva);

            return reserva;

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

        String sql = "{CALL sp_modificarReserva(?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql)) {

            sentencia.setDate(1, java.sql.Date.valueOf(nuevosDatos.getFechaEntrada()));
            sentencia.setDate(2, java.sql.Date.valueOf(nuevosDatos.getFechaSalida()));
            sentencia.setInt(3, nuevosDatos.getNumeroPersonas());
            sentencia.setString(4, nuevosDatos.getEstado().name());
            sentencia.setDouble(5, nuevosDatos.getImporteTotal());
            sentencia.setInt(6, nuevosDatos.getIdCliente());
            sentencia.setInt(7, idReserva);
            // IDs de habitaciones en formato JSON
            StringJoiner idsHabitaciones = new StringJoiner(",", "[", "]");

            for (Habitacion habitacion : habitaciones) {
                idsHabitaciones.add(String.valueOf(habitacion.getIdHabitacion()));
            }

            sentencia.setString(8, idsHabitaciones.toString());
            sentencia.execute();

            return nuevosDatos;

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

        String sql = "{CALL sp_eliminarReserva(?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql)) {
            sentencia.setInt(1, idReserva);
            sentencia.execute();

            return true;

        } catch (SQLException e) {
            return false;
        }
    }

}
