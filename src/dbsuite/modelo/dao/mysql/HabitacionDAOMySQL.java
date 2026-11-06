package dbsuite.modelo.dao.mysql;

import dbsuite.modelo.DobleTerraza;
import dbsuite.modelo.DobleVistaMar;
import dbsuite.modelo.Habitacion;
import dbsuite.modelo.Hotel;
import dbsuite.modelo.Suite;
import dbsuite.modelo.dao.ConexionBD;
import dbsuite.modelo.dao.DAOException;
import dbsuite.modelo.dao.HabitacionDAO;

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
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HabitacionDAOMySQL implements HabitacionDAO {

    // Trae las columnas de los tres tipos aunque cada fila solo use dos de los extras porque todas las
    // habitaciones viven en la misma tabla
    static final String SELECT_HABITACIONES =
            "SELECT idHabitacion, numeroHabitacion, capacidad, precioPorNoche, tipo, "
                    + "playaGrande, playaPequena, balcon, terraza, kingBed, twinBed, idHotel "
                    + "FROM habitacion";

    // El instanceof decide el tipo y que extras rellenar ya que una tabla no sabe de herencia y hay
    // que traducirla a una columna tipo
    @Override
    public void insertar(Hotel hotel, Habitacion habitacion) throws DAOException {
        String sql = "{CALL sp_insertar_habitacion(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";

        String tipo;
        Boolean playaGrande = null;
        Boolean playaPequena = null;
        Boolean balcon = null;
        Boolean terraza = null;
        Boolean kingBed = null;
        Boolean twinBed = null;

        if (habitacion instanceof DobleTerraza) {
            DobleTerraza doble = (DobleTerraza) habitacion;
            tipo = "DobleTerraza";
            balcon = doble.isBalcon();
            terraza = doble.isTerraza();
        } else if (habitacion instanceof DobleVistaMar) {
            DobleVistaMar vistaMar = (DobleVistaMar) habitacion;
            tipo = "DobleVistaMar";
            playaGrande = vistaMar.isPlayaGrande();
            playaPequena = vistaMar.isPlayaPequena();
        } else if (habitacion instanceof Suite) {
            Suite suite = (Suite) habitacion;
            tipo = "Suite";
            kingBed = suite.isKingBed();
            twinBed = suite.isTwinBed();
        } else {
            throw new DAOException("Tipo de habitacion no soportado: "
                    + habitacion.getClass().getSimpleName());
        }

        try (Connection con = ConexionBD.getConexion()) {
            con.setAutoCommit(false);

            try (CallableStatement cs = con.prepareCall(sql)) {
                cs.setInt(1, habitacion.getNumeroHabitacion());
                cs.setInt(2, habitacion.getCapacidad());
                cs.setBigDecimal(3, BigDecimal.valueOf(habitacion.getPrecioPorNoche())
                        .setScale(2, RoundingMode.HALF_UP));
                cs.setString(4, tipo);
                cs.setObject(5, playaGrande, Types.BOOLEAN);
                cs.setObject(6, playaPequena, Types.BOOLEAN);
                cs.setObject(7, balcon, Types.BOOLEAN);
                cs.setObject(8, terraza, Types.BOOLEAN);
                cs.setObject(9, kingBed, Types.BOOLEAN);
                cs.setObject(10, twinBed, Types.BOOLEAN);
                cs.setInt(11, hotel.getIdHotel());
                cs.registerOutParameter(12, Types.INTEGER);

                cs.execute();
                con.commit();

                habitacion.setIdHabitacion(cs.getInt(12));
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new DAOException("Error al insertar la habitacion: " + e.getMessage(), e);
        }

        hotel.agregarHabitacion(habitacion);
    }

    // Borra en la base y ademas la quita del objeto Hotel que tenemos en memoria porque si no el menu
    // la seguiria ensenando
    @Override
    public boolean eliminar(Hotel hotel, int idHabitacion) throws DAOException {
        String sql = "{CALL sp_eliminar_habitacion(?, ?)}";
        boolean eliminada;

        try (Connection con = ConexionBD.getConexion()) {
            con.setAutoCommit(false);

            try (CallableStatement cs = con.prepareCall(sql)) {
                cs.setInt(1, idHabitacion);
                cs.registerOutParameter(2, Types.INTEGER);

                cs.execute();
                con.commit();

                eliminada = cs.getInt(2) > 0;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new DAOException("Error al eliminar la habitacion: " + e.getMessage(), e);
        }

        if (eliminada) {
            for (Habitacion habitacion : new ArrayList<>(hotel.getHabitaciones())) {
                if (habitacion.getIdHabitacion() == idHabitacion) {
                    hotel.eliminarHabitacion(habitacion);
                }
            }
        }

        return eliminada;
    }

    // Pedimos a MySQL los ids libres y filtramos los objetos que ya tiene el hotel ya que asi la
    // reserva apunta a las mismas instancias
    @Override
    public List<Habitacion> buscarDisponibles(Hotel hotel, LocalDate fechaEntrada, LocalDate fechaSalida)
            throws DAOException {
        String sql = "SELECT h.idHabitacion FROM habitacion h "
                + "WHERE h.idHotel = ? AND h.idHabitacion NOT IN ("
                + "SELECT rh.idHabitacion FROM reserva_habitacion rh "
                + "JOIN reserva r ON r.idReserva = rh.idReserva "
                + "WHERE r.estado <> 'CANCELADA' AND r.fechaEntrada < ? AND r.fechaSalida > ?)";

        Set<Integer> idsDisponibles = new HashSet<>();

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, hotel.getIdHotel());
            ps.setDate(2, Date.valueOf(fechaSalida));
            ps.setDate(3, Date.valueOf(fechaEntrada));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    idsDisponibles.add(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new DAOException("Error al buscar habitaciones disponibles: " + e.getMessage(), e);
        }

        List<Habitacion> disponibles = new ArrayList<>();

        for (Habitacion habitacion : hotel.getHabitaciones()) {
            if (idsDisponibles.contains(habitacion.getIdHabitacion())) {
                disponibles.add(habitacion);
            }
        }

        return disponibles;
    }

    // Dos estancias chocan si una empieza antes de que acabe la otra y usamos menor y mayor estrictos
    // porque el dia de salida ya queda libre para el siguiente
    @Override
    public boolean estaDisponible(int idHabitacion, LocalDate fechaEntrada, LocalDate fechaSalida,
                                  Integer idReservaIgnorar) throws DAOException {
        String sql = "SELECT COUNT(*) FROM reserva_habitacion rh "
                + "JOIN reserva r ON r.idReserva = rh.idReserva "
                + "WHERE rh.idHabitacion = ? AND r.estado <> 'CANCELADA' "
                + "AND r.fechaEntrada < ? AND r.fechaSalida > ? AND r.idReserva <> ?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idHabitacion);
            ps.setDate(2, Date.valueOf(fechaSalida));
            ps.setDate(3, Date.valueOf(fechaEntrada));
            ps.setInt(4, idReservaIgnorar == null ? 0 : idReservaIgnorar);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) == 0;
            }
        } catch (SQLException e) {
            throw new DAOException("Error al comprobar la disponibilidad: " + e.getMessage(), e);
        }
    }

    // La columna tipo decide que hija de Habitacion creamos ya que es asi como recuperamos la herencia
    // que la tabla no guarda
    static Habitacion mapear(ResultSet rs) throws SQLException {
        int id = rs.getInt("idHabitacion");
        int numero = rs.getInt("numeroHabitacion");
        int capacidad = rs.getInt("capacidad");
        double precio = rs.getDouble("precioPorNoche");
        String tipo = rs.getString("tipo");

        switch (tipo) {
            case "DobleTerraza":
                return new DobleTerraza(
                        rs.getBoolean("balcon"), rs.getBoolean("terraza"),
                        id, numero, capacidad, precio);
            case "DobleVistaMar":
                return new DobleVistaMar(
                        rs.getBoolean("playaGrande"), rs.getBoolean("playaPequena"),
                        id, numero, capacidad, precio);
            case "Suite":
                return new Suite(
                        rs.getBoolean("kingBed"), rs.getBoolean("twinBed"),
                        id, numero, capacidad, precio);
            default:
                throw new SQLException("Tipo de habitacion desconocido: " + tipo);
        }
    }
}
