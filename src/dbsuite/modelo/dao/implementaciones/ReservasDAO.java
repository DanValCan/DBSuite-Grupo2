package dbsuite.modelo.dao.implementaciones;

import dbsuite.modelo.EstadoReserva;
import dbsuite.modelo.Habitacion;
import dbsuite.modelo.Reserva;
import dbsuite.modelo.dao.interfaces.IReservasDAO;
import dbsuite.utilidad.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

import java.sql.*;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

public class ReservasDAO implements IReservasDAO {

    private void reemplazarDetalleReserva(EntityManager em, int idReserva, List<Habitacion> habitaciones) {
        Query deleteQuery = em.createNativeQuery("DELETE FROM detalleReservas WHERE idReserva = :idReserva");
        deleteQuery.setParameter("idReserva", idReserva);
        deleteQuery.executeUpdate();

        if (habitaciones == null || habitaciones.isEmpty()) {
            return;
        }

        Query insertQuery = em.createNativeQuery(
                "INSERT INTO detalleReservas (idReserva, idHabitacion) VALUES (:idReserva, :idHabitacion)"
        );
        for (Habitacion habitacion : habitaciones) {
            if (habitacion != null && habitacion.getIdHabitacion() > 0) {
                insertQuery.setParameter("idReserva", idReserva);
                insertQuery.setParameter("idHabitacion", habitacion.getIdHabitacion());
                insertQuery.executeUpdate();
            }
        }
    }

    /*private Reserva crearReserva(ResultSet resultado) throws SQLException { //metodo interno
        int idReserva = resultado.getInt("idReserva");
        int idCliente = resultado.getInt("idCliente");

        LocalDate fechaEntrada = resultado.getObject("fechaEntrada", LocalDate.class);
        LocalDate fechaSalida = resultado.getObject("fechaSalida", LocalDate.class);

        int numeroPersonas = resultado.getInt("numeroPersonas");
        double importeTotal = resultado.getDouble("importeTotal");
        EstadoReserva estadoReserva = EstadoReserva.valueOf(resultado.getString("estadoReserva"));

        return new Reserva(idReserva, idCliente, fechaEntrada, fechaSalida, numeroPersonas, importeTotal, estadoReserva);
    }*/

    @Override
    public Reserva agregarReserva(
            Reserva reserva,
            List<Habitacion> habitaciones) {

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            if (reserva.getIdReserva() == 0) {
                em.persist(reserva);
                em.flush();
            } else {
                Reserva gestionada = em.merge(reserva);
                reserva.setIdReserva(gestionada.getIdReserva());
                em.flush();
            }

            reemplazarDetalleReserva(em, reserva.getIdReserva(), habitaciones);
            tx.commit();
            return reserva;
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
        /*String sql = "{CALL sp_agregarReserva(?,?,?,?,?,?,?,?)}";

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
        }*/
    }

    @Override
    public boolean habitacionOcupada(int idHabitacion, String fechaEntrada, String fechaSalida, Integer idReservaIgnorar) {
        LocalDate entrada = LocalDate.parse(fechaEntrada);
        LocalDate salida = LocalDate.parse(fechaSalida);

        EntityManager em = JPAUtil.getEntityManager();
        try {
            String sql = """
                    SELECT COUNT(*)
                    FROM reservas r
                    INNER JOIN detalleReservas dr ON r.idReserva = dr.idReserva
                    WHERE dr.idHabitacion = :idHabitacion
                      AND r.estado <> :estadoCancelada
                      AND :fechaEntrada < r.fechaSalida
                      AND :fechaSalida > r.fechaEntrada
                      AND (:idReservaIgnorar IS NULL OR r.idReserva <> :idReservaIgnorar)
                    """;
            Query query = em.createNativeQuery(sql);
            query.setParameter("idHabitacion", idHabitacion);
            query.setParameter("estadoCancelada", EstadoReserva.CANCELADA.name());
            query.setParameter("fechaEntrada", entrada);
            query.setParameter("fechaSalida", salida);
            query.setParameter("idReservaIgnorar", idReservaIgnorar);

            Object resultado = query.getSingleResult();
            return resultado instanceof Number numero && numero.longValue() > 0;
        } catch (Exception e) {
            throw new RuntimeException("Error al comprobar disponibilidad", e);
        } finally {
            em.close();
        }
        /*String sql = """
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
        return false;*/
    }

    @Override
    public List<Reserva> getReservas() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Reserva> query = em.createQuery(
                    "SELECT r FROM Reserva r ORDER BY r.idReserva",
                    Reserva.class
            );
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        } finally {
            em.close();
        }
        /*String sql = "SELECT * FROM reservas";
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
        return reservas;*/
    }

    @Override
    public Reserva buscarReservaPorId(int idReserva) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Reserva.class, idReserva);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
        /*String sql = "SELECT * FROM reservas WHERE idReserva = ?";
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
        return reserva;*/
    }

    @Override
    public List<Reserva> obtenerReservasPorCliente(int idCliente) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Reserva> query = em.createQuery(
                    "SELECT r FROM Reserva r WHERE r.idCliente = :idCliente ORDER BY r.fechaEntrada DESC",
                    Reserva.class
            );
            query.setParameter("idCliente", idCliente);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        } finally {
            em.close();
        }
        /*String sql = "SELECT * FROM reservas WHERE idCliente = ?";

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
        return reservas;*/
    }

    @Override
    public Reserva modificarReserva(int idReserva, Reserva nuevosDatos, List<Habitacion> habitaciones) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Reserva existente = em.find(Reserva.class, idReserva);
            if (existente == null) {
                tx.rollback();
                return null;
            }

            existente.setIdCliente(nuevosDatos.getIdCliente());
            existente.setFechaEntrada(nuevosDatos.getFechaEntrada());
            existente.setFechaSalida(nuevosDatos.getFechaSalida());
            existente.setNumeroPersonas(nuevosDatos.getNumeroPersonas());
            existente.setImporteTotal(nuevosDatos.getImporteTotal());
            existente.setEstado(nuevosDatos.getEstado());
            nuevosDatos.setIdReserva(idReserva);

            reemplazarDetalleReserva(em, idReserva, habitaciones);
            tx.commit();
            return existente;
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
        /*String sql = "{CALL sp_modificarReserva(?, ?, ?, ?, ?, ?, ?, ?)}";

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
        }*/
    }

    @Override
    public List<Reserva> buscarReservasPorHotel(int idHotel) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            String sql = """
                    SELECT DISTINCT r.*
                    FROM reservas r
                    JOIN detalleReservas dr ON r.idReserva = dr.idReserva
                    JOIN habitaciones h ON dr.idHabitacion = h.idHabitacion
                    WHERE h.idHotel = :idHotel
                    ORDER BY r.fechaEntrada DESC
                    """;
            Query query = em.createNativeQuery(sql, Reserva.class);
            query.setParameter("idHotel", idHotel);

            @SuppressWarnings("unchecked")
            List<Reserva> resultado = query.getResultList();
            return resultado;
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        } finally {
            em.close();
        }
        /*String sql = """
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
        return reservas;*/
    }

    @Override
    public List<Reserva> buscarReservasPorFechaEntrada(LocalDate fechaEntrada) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Reserva> query = em.createQuery(
                    "SELECT r FROM Reserva r WHERE r.fechaEntrada = :fechaEntrada ORDER BY r.idReserva",
                    Reserva.class
            );
            query.setParameter("fechaEntrada", fechaEntrada);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        } finally {
            em.close();
        }
        /*String sql = "SELECT * FROM reservas WHERE fechaEntrada = ?";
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
        return reservas;*/
    }

    @Override
    public List<Reserva> buscarReservasPorFechaSalida(LocalDate fechaSalida) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Reserva> query = em.createQuery(
                    "SELECT r FROM Reserva r WHERE r.fechaSalida = :fechaSalida ORDER BY r.idReserva",
                    Reserva.class
            );
            query.setParameter("fechaSalida", fechaSalida);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        } finally {
            em.close();
        }
        /*String sql = "SELECT * FROM reservas WHERE fechaSalida = ?";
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
        return reservas;*/
    }

    @Override
    public List<Reserva> buscarReservasPorEstado(EstadoReserva estado) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Reserva> query = em.createQuery(
                    "SELECT r FROM Reserva r WHERE r.estado = :estado ORDER BY r.idReserva",
                    Reserva.class
            );
            query.setParameter("estado", estado);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        } finally {
            em.close();
        }
        /*String sql = "SELECT * FROM reservas WHERE estadoReserva = ?";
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
        return reservas;*/
    }

    @Override
    public boolean cambiarEstadoReserva(int idReserva, EstadoReserva estado) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Reserva reserva = em.find(Reserva.class, idReserva);
            if (reserva == null) {
                tx.rollback();
                return false;
            }
            reserva.setEstado(estado);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
        /*String sql = "{CALL sp_cambiarEstadoReserva(?, ?)}";
        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql)) {
            sentencia.setString(1, estado.name());
            sentencia.setInt(2, idReserva);
            sentencia.execute();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }*/
    }

    @Override
    public boolean eliminarReserva(int idReserva) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Reserva reserva = em.find(Reserva.class, idReserva);
            if (reserva == null) {
                tx.rollback();
                return false;
            }

            Query deleteDetalle = em.createNativeQuery("DELETE FROM detalleReservas WHERE idReserva = :idReserva");
            deleteDetalle.setParameter("idReserva", idReserva);
            deleteDetalle.executeUpdate();

            em.remove(reserva);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
        /*String sql = "{CALL sp_eliminarReserva(?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql)) {
            sentencia.setInt(1, idReserva);
            sentencia.execute();

            return true;

        } catch (SQLException e) {
            return false;
        }*/
    }

}
