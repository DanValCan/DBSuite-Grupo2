package dbsuite.modelo.dao.implementaciones;

import dbsuite.modelo.DobleTerraza;
import dbsuite.modelo.DobleVistaMar;
import dbsuite.modelo.EstadoReserva;
import dbsuite.modelo.Habitacion;
import dbsuite.modelo.Suite;
import dbsuite.modelo.dao.interfaces.IHabitacionesDAO;
import dbsuite.utilidad.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

import java.sql.*;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

public class HabitacionesDAO implements IHabitacionesDAO {

    private Class<? extends Habitacion> resolverClaseTipo(String tipoHabitacion) {
        if (tipoHabitacion == null) {
            return null;
        }
        return switch (tipoHabitacion) {
            case "Suite", "SUITE" -> Suite.class;
            case "DobleTerraza", "DOBLE_TERRAZA" -> DobleTerraza.class;
            case "DobleVistaMar", "DOBLE_VISTA_MAR" -> DobleVistaMar.class;
            default -> null;
        };
    }

    //MÉTODO AUXILIAR
    /*private Habitacion crearHabitacion(ResultSet resultado) throws SQLException {
        Habitacion h;

        int idHabitacion = resultado.getInt("idHabitacion");
        int numeroHabitacion = resultado.getInt("numeroHabitacion");
        int capacidad = resultado.getInt("capacidad");
        double precioPorNoche = resultado.getDouble("precioPorNoche");
        String tipoHabitacion = resultado.getString("tipoHabitacion");
        int idHotel = resultado.getInt("idHotel");

        switch (tipoHabitacion) {
            case "Suite":
                boolean kingBed = resultado.getBoolean("kingBed");
                boolean twinBed = resultado.getBoolean("twinBed");
                h = new Suite(kingBed, twinBed, idHabitacion, numeroHabitacion, capacidad, precioPorNoche, idHotel);
                break;

            case "DobleTerraza":
                boolean balcon = resultado.getBoolean("balcon");
                boolean terraza = resultado.getBoolean("terraza");
                h = new DobleTerraza(balcon, terraza, idHabitacion, numeroHabitacion, capacidad, precioPorNoche, idHotel);
                break;

            case "DobleVistaMar":
                boolean playaGrande = resultado.getBoolean("playaGrande");
                boolean playaPequena = resultado.getBoolean("playaPequena");
                h = new DobleVistaMar(playaGrande, playaPequena, idHabitacion, numeroHabitacion, capacidad, precioPorNoche, idHotel);
                break;

            default:
                throw new SQLException("Tipo de habitación desconocido: " + tipoHabitacion);
        }
        return h;

    }*/

    @Override
    public boolean agregarHabitacion(Habitacion habitacion, int idHotel) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            if (habitacion.getIdHabitacion() == 0) {
                em.persist(habitacion);
            } else {
                Habitacion gestionada = em.merge(habitacion);
                habitacion.setIdHabitacion(gestionada.getIdHabitacion());
            }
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
        /*String sql = "{CALL sp_agregarHabitacion (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql)) {
            sentencia.setInt(1, habitacion.getNumeroHabitacion());
            sentencia.setInt(2, habitacion.getCapacidad());
            sentencia.setDouble(3, habitacion.getPrecioPorNoche());
            sentencia.setInt(4, idHotel);

            if (habitacion instanceof Suite) {
                sentencia.setString(5, "Suite");
                sentencia.setBoolean(6, ((Suite) habitacion).isKingBed());
                sentencia.setBoolean(7, ((Suite) habitacion).isTwinBed());
                sentencia.setNull(8, java.sql.Types.BOOLEAN);
                sentencia.setNull(9, java.sql.Types.BOOLEAN);
                sentencia.setNull(10, java.sql.Types.BOOLEAN);
                sentencia.setNull(11, java.sql.Types.BOOLEAN);

            } else if (habitacion instanceof DobleTerraza) {
                sentencia.setString(5, "DobleTerraza");
                sentencia.setNull(6, java.sql.Types.BOOLEAN);
                sentencia.setNull(7, java.sql.Types.BOOLEAN);
                sentencia.setBoolean(8, ((DobleTerraza) habitacion).isBalcon());
                sentencia.setBoolean(9, ((DobleTerraza) habitacion).isTerraza());
                sentencia.setNull(10, java.sql.Types.BOOLEAN);
                sentencia.setNull(11, java.sql.Types.BOOLEAN);
            } else if (habitacion instanceof DobleVistaMar) {
                sentencia.setString(5, "DobleVistaMar");
                sentencia.setNull(6, java.sql.Types.BOOLEAN);
                sentencia.setNull(7, java.sql.Types.BOOLEAN);
                sentencia.setNull(8, java.sql.Types.BOOLEAN);
                sentencia.setNull(9, java.sql.Types.BOOLEAN);
                sentencia.setBoolean(10, ((DobleVistaMar) habitacion).isPlayaGrande());
                sentencia.setBoolean(11, ((DobleVistaMar) habitacion).isPlayaPequena());
            }
            sentencia.execute();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }*/
    }

    @Override
    public List<Habitacion> obtenerListaHabitaciones() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Habitacion> query = em.createQuery(
                    "SELECT h FROM Habitacion h ORDER BY h.idHabitacion",
                    Habitacion.class
            );
            return query.getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Error al obtener las habitaciones", e);
        } finally {
            em.close();
        }
        /*String sql = "SELECT * FROM habitaciones";
        List<Habitacion> listaHabitaciones = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    Habitacion h = crearHabitacion(resultado);
                    listaHabitaciones.add(h);

                }
            }
            return listaHabitaciones;

        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener las habitaciones", e);
        }*/
    }

    @Override
    public List<Habitacion> obtenerHabitacionesHotel(int idHotel) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Habitacion> query = em.createQuery(
                    "SELECT h FROM Habitacion h WHERE h.idHotel = :idHotel ORDER BY h.numeroHabitacion",
                    Habitacion.class
            );
            query.setParameter("idHotel", idHotel);
            return query.getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Error al obtener las habitaciones", e);
        } finally {
            em.close();
        }
        /*String sql = "SELECT * FROM habitaciones WHERE idHotel = ?";
        List<Habitacion> listaHabitaciones = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idHotel);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    Habitacion h = crearHabitacion(resultado);
                    listaHabitaciones.add(h);

                }
            }
            return listaHabitaciones;

        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener las habitaciones", e);
        }*/
    }

    @Override
    public Habitacion obtenerHabitacionPorId(int idHabitacion) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Habitacion.class, idHabitacion);
        } catch (Exception e) {
            throw new RuntimeException("Error al obtener las habitaciones", e);
        } finally {
            em.close();
        }
        /*String sql = "SELECT * FROM habitaciones WHERE idHabitacion = ?";

        Habitacion h = null;

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idHabitacion);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    h = crearHabitacion(resultado);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener las habitaciones", e);
        }
        return h;*/
    }

    @Override
    public List<Habitacion> obtenerHabitacionesCapacidad(int idHotel, int capacidad) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Habitacion> query = em.createQuery(
                    "SELECT h FROM Habitacion h WHERE h.idHotel = :idHotel AND h.capacidad >= :capacidad ORDER BY h.numeroHabitacion",
                    Habitacion.class
            );
            query.setParameter("idHotel", idHotel);
            query.setParameter("capacidad", capacidad);
            return query.getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Error al obtener las habitaciones", e);
        } finally {
            em.close();
        }
        /*String sql = "SELECT * FROM habitaciones WHERE idHotel = ? AND capacidad >= ?";
        List<Habitacion> listaHabitaciones = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idHotel);
            sentencia.setInt(2, capacidad);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    Habitacion h = crearHabitacion(resultado);
                    listaHabitaciones.add(h);

                }
            }
            return listaHabitaciones;

        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener las habitaciones", e);
        }*/
    }

    @Override
    public List<Habitacion> filtrarHabitacionesPorTipo(int idHotel, String tipoHabitacion) {
        Class<? extends Habitacion> subclase = resolverClaseTipo(tipoHabitacion);
        if (subclase == null) {
            return Collections.emptyList();
        }

        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Habitacion> query = em.createQuery(
                    "SELECT h FROM Habitacion h WHERE h.idHotel = :idHotel AND TYPE(h) = :subclase ORDER BY h.numeroHabitacion",
                    Habitacion.class
            );
            query.setParameter("idHotel", idHotel);
            query.setParameter("subclase", subclase);
            return query.getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Error al obtener las habitaciones", e);
        } finally {
            em.close();
        }
        /*String sql = "SELECT * FROM habitaciones WHERE idHotel = ? AND tipoHabitacion = ?";
        List<Habitacion> listaHabitaciones = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idHotel);
            sentencia.setString(2, tipoHabitacion);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    Habitacion h = crearHabitacion(resultado);
                    listaHabitaciones.add(h);

                }
            }
            return listaHabitaciones;

        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener las habitaciones", e);
        }*/
    }

    @Override
    public boolean eliminarHabitacion(int idHabitacion) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Habitacion habitacion = em.find(Habitacion.class, idHabitacion);
            if (habitacion == null) {
                tx.rollback();
                return false;
            }
            // Impide eliminar habitaciones con reservas asociadas
            Number reservasAsociadas = (Number) em.createNativeQuery(
                    "SELECT COUNT(*) FROM detalleReservas WHERE idHabitacion = :idHabitacion"
            ).setParameter("idHabitacion", idHabitacion).getSingleResult();

            if (reservasAsociadas.longValue() > 0) {
                tx.rollback();
                return false;
            }

            em.remove(habitacion);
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
        /*String sql = "{CALL sp_eliminarHabitacion(?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql)) {

            sentencia.setInt(1, idHabitacion);
            sentencia.execute();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }*/
    }

    @Override
    public List<Habitacion> buscarHabitacionesDisponibles(int idHotel, String fechaEntrada, String fechaSalida) {
        LocalDate fEntrada = LocalDate.parse(fechaEntrada);
        LocalDate fSalida = LocalDate.parse(fechaSalida);

        EntityManager em = JPAUtil.getEntityManager();
        try {
            String sql = """
                    SELECT h.*
                    FROM habitaciones h
                    WHERE h.idHotel = :idHotel
                      AND h.idHabitacion NOT IN (
                          SELECT dr.idHabitacion
                          FROM detalleReservas dr
                          JOIN reservas r ON dr.idReserva = r.idReserva
                          WHERE r.estado <> :estadoCancelada
                            AND r.fechaEntrada < :fechaSalida
                            AND r.fechaSalida > :fechaEntrada
                      )
                    ORDER BY h.numeroHabitacion
                    """;
            Query query = em.createNativeQuery(sql, Habitacion.class);
            query.setParameter("idHotel", idHotel);
            query.setParameter("estadoCancelada", EstadoReserva.CANCELADA.name());
            query.setParameter("fechaSalida", fSalida);
            query.setParameter("fechaEntrada", fEntrada);

            @SuppressWarnings("unchecked")
            List<Habitacion> resultado = query.getResultList();
            return resultado;
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        } finally {
            em.close();
        }
        /*String sql = """
                SELECT *
                FROM habitaciones
                WHERE idHotel = ?
                    AND habitaciones.idHabitacion NOT IN (
                        SELECT detallereservas.idHabitacion
                        FROM detalleReservas
                        JOIN reservas ON detallereservas.idReserva = reservas.idReserva
                        WHERE reservas.estadoReserva <> 'CANCELADA'
                            AND reservas.fechaEntrada < ?
                            AND reservas.fechaSalida > ?
                        );
                """;
        List<Habitacion> habitacionesDisponibles = new ArrayList<>();
        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idHotel);
            sentencia.setString(2, fechaSalida);
            sentencia.setString(3, fechaEntrada);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    Habitacion h = crearHabitacion(resultado);
                    habitacionesDisponibles.add(h);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return habitacionesDisponibles;*/
    }

    public List<Habitacion> buscarHabitacionesDisponiblesPorTipo(int idHotel, String tipo, String fEntrada, String fSalida) {
        String discriminador = switch (tipo) {
            case "Suite", "SUITE" -> "Suite";
            case "DobleTerraza", "DOBLE_TERRAZA" -> "DobleTerraza";
            case "DobleVistaMar", "DOBLE_VISTA_MAR" -> "DobleVistaMar";
            default -> tipo;
        };

        LocalDate entrada = LocalDate.parse(fEntrada);
        LocalDate salida = LocalDate.parse(fSalida);

        EntityManager em = JPAUtil.getEntityManager();
        try {
            String sql = """
                    SELECT h.*
                    FROM habitaciones h
                    WHERE h.idHotel = :idHotel
                      AND h.tipoHabitacion = :tipoHabitacion
                      AND h.idHabitacion NOT IN (
                          SELECT dr.idHabitacion
                          FROM detalleReservas dr
                          JOIN reservas r ON dr.idReserva = r.idReserva
                          WHERE r.estado <> :estadoCancelada
                            AND r.fechaEntrada < :fechaSalida
                            AND r.fechaSalida > :fechaEntrada
                      )
                    ORDER BY h.numeroHabitacion
                    """;
            Query query = em.createNativeQuery(sql, Habitacion.class);
            query.setParameter("idHotel", idHotel);
            query.setParameter("tipoHabitacion", discriminador);
            query.setParameter("estadoCancelada", EstadoReserva.CANCELADA.name());
            query.setParameter("fechaSalida", salida);
            query.setParameter("fechaEntrada", entrada);

            @SuppressWarnings("unchecked")
            List<Habitacion> resultado = query.getResultList();
            return resultado;
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        } finally {
            em.close();
        }
        /*String sql = """
                SELECT *
                FROM habitaciones
                WHERE idHotel = ?
                    AND habitaciones.tipoHabitacion = ?
                    AND habitaciones.idHabitacion NOT IN (
                        SELECT detallereservas.idHabitacion
                        FROM detalleReservas
                        JOIN reservas ON detallereservas.idReserva = reservas.idReserva
                        WHERE reservas.estadoReserva <> 'CANCELADA'
                            AND reservas.fechaEntrada < ?
                            AND reservas.fechaSalida > ?
                        );""";

        List<Habitacion> habitacionesDisponibles = new ArrayList<>();
        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idHotel);
            sentencia.setString(2, tipo);
            sentencia.setString(3, fSalida);
            sentencia.setString(4, fEntrada);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    Habitacion h = crearHabitacion(resultado);
                    habitacionesDisponibles.add(h);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return habitacionesDisponibles;*/
    }

    @Override
    public List<Habitacion> obtenerHabitacionesPorReserva(int idReserva) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            String sql = """
                    SELECT h.*
                    FROM habitaciones h
                    JOIN detalleReservas dr ON h.idHabitacion = dr.idHabitacion
                    WHERE dr.idReserva = :idReserva
                    """;
            Query query = em.createNativeQuery(sql, Habitacion.class);
            query.setParameter("idReserva", idReserva);

            @SuppressWarnings("unchecked")
            List<Habitacion> resultado = query.getResultList();
            return resultado;
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        } finally {
            em.close();
        }
        /*String sql = """
                SELECT *
                FROM habitaciones
                JOIN detalleReservas ON habitaciones.idHabitacion = detalleReservas.idHabitacion
                WHERE detalleReservas.idReserva = ?
                """;
        List<Habitacion> habitaciones = new ArrayList<>();
        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idReserva);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    Habitacion h = crearHabitacion(resultado);
                    habitaciones.add(h);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return habitaciones;*/
    }

    @Override
    public int obtenerCapacidadListaHabitaciones(int idReserva) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            String sql = """
                    SELECT COALESCE(SUM(h.capacidad), 0)
                    FROM habitaciones h
                    JOIN detalleReservas dr ON h.idHabitacion = dr.idHabitacion
                    WHERE dr.idReserva = :idReserva
                    """;
            Query query = em.createNativeQuery(sql);
            query.setParameter("idReserva", idReserva);
            Object resultado = query.getSingleResult();
            return resultado instanceof Number numero ? numero.intValue() : 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            em.close();
        }
        /*String sql = """
                SELECT
                    SUM(habitaciones.capacidad)
                    FROM habitaciones
                    JOIN detalleReservas ON habitaciones.idHabitacion = detalleReservas.idHabitacion
                    WHERE
                        detalleReservas.idReserva = ?
                """;
        int capacidadTotal = 0;
        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idReserva);
            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                capacidadTotal = resultado.getInt(1);//si la consulta no diese resultados obtendriamos un 0 igualmente
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return capacidadTotal;*/
    }
}
