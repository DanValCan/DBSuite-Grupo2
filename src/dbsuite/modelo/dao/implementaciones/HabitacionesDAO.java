package dbsuite.modelo.dao.implementaciones;

import dbsuite.modelo.*;
import dbsuite.modelo.dao.interfaces.IHabitacionesDAO;
import dbsuite.utilidad.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.time.LocalDate;
import java.util.List;

public class HabitacionesDAO implements IHabitacionesDAO {

    @Override
    public boolean agregarHabitacion(Habitacion habitacion, int idHotel) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            EntityTransaction tx = em.getTransaction();

            try {

                tx.begin();
                Hotel hotel = em.getReference(Hotel.class, idHotel);

                habitacion.setHotel(hotel);
                em.persist(habitacion);
                tx.commit();
            } catch (RuntimeException e) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                return false;
            }
            return true;
        }
    }

    @Override
    public List<Habitacion> obtenerListaHabitaciones() {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("SELECT h FROM Habitacion h", Habitacion.class).getResultList();
        }
    }

    @Override
    public List<Habitacion> obtenerHabitacionesHotel(int idHotel) {
        try (EntityManager em = JPAUtil.getEntityManager()) {

            return em.createQuery("SELECT h FROM Habitacion h WHERE h.hotel.idHotel = :idHotel", Habitacion.class).setParameter("idHotel", idHotel).getResultList();
        }
    }

    @Override
    public Habitacion obtenerHabitacionPorId(int idHabitacion) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.find(Habitacion.class, idHabitacion);
        }
    }

    @Override
    public List<Habitacion> obtenerHabitacionesCapacidad(int idHotel, int capacidad) {

        try (EntityManager em = JPAUtil.getEntityManager()) {

            return em.createQuery("SELECT h FROM Habitacion h WHERE h.hotel.idHotel = :idHotel AND h.capacidad >= :capacidad", Habitacion.class).setParameter("idHotel", idHotel).setParameter("capacidad", capacidad).getResultList();
        }
    }

    @Override
    public List<Habitacion> filtrarHabitacionesPorTipo(int idHotel, String tipoHabitacion) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            Class<? extends Habitacion> tipo;
            switch (tipoHabitacion) {
                case "Suite":
                    tipo = Suite.class;
                    break;

                case "DobleTerraza":
                    tipo = DobleTerraza.class;
                    break;

                case "DobleVistaMar":
                    tipo = DobleVistaMar.class;
                    break;

                default:
                    return List.of();
            }
            return em.createQuery("SELECT h FROM Habitacion h " + "WHERE TYPE(h) = :tipo " + "AND h.hotel.idHotel = :idHotel", Habitacion.class).setParameter("tipo", tipo).setParameter("idHotel", idHotel).getResultList();
        }
    }

    @Override
    public boolean eliminarHabitacion(int idHabitacion) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();

                Habitacion existente = em.find(Habitacion.class, idHabitacion);

                if (existente == null) {
                    tx.rollback();
                    return false;
                }
                em.remove(existente);
                tx.commit();
                return true;
            } catch (RuntimeException e) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                return false;
            }

        }
    }

    @Override
    public List<Habitacion> buscarHabitacionesDisponibles(int idHotel, LocalDate fechaEntrada, LocalDate fechaSalida) {

        try (EntityManager em = JPAUtil.getEntityManager()) {

            return em.createQuery("SELECT h FROM Habitacion h WHERE h.hotel.idHotel = :idHotel AND h.idHabitacion NOT IN ( SELECT ho.idHabitacion FROM Reserva r JOIN r.habitaciones ho WHERE r.estado <> :estadoCancelado AND r.fechaEntrada < :fechaSalida AND r.fechaSalida > :fechaEntrada)", Habitacion.class).setParameter("estadoCancelado", EstadoReserva.CANCELADA).setParameter("idHotel", idHotel).setParameter("fechaEntrada", fechaEntrada).setParameter("fechaSalida", fechaSalida).getResultList();

        }
    }

    @Override
    public List<Habitacion> buscarHabitacionesDisponiblesPorTipo(int idHotel, String tipoHabitacion, LocalDate fechaEntrada, LocalDate fechaSalida) {

        Class<? extends Habitacion> tipo;

        switch (tipoHabitacion) {
            case "Suite":
                tipo = Suite.class;
                break;

            case "DobleTerraza":
                tipo = DobleTerraza.class;
                break;

            case "DobleVistaMar":
                tipo = DobleVistaMar.class;
                break;

            default:
                return List.of();
        }

        try (EntityManager em = JPAUtil.getEntityManager()) {

            return em.createQuery("""
                    SELECT h FROM Habitacion h
                    WHERE h.hotel.idHotel = :idHotel
                    AND TYPE(h) = :tipo
                    AND h.idHabitacion NOT IN (
                        SELECT ho.idHabitacion
                        FROM Reserva r
                        JOIN r.habitaciones ho
                        WHERE r.estado <> :estadoCancelado
                        AND r.fechaEntrada < :fechaSalida
                        AND r.fechaSalida > :fechaEntrada
                    )
                    """, Habitacion.class).setParameter("idHotel", idHotel).setParameter("tipo", tipo).setParameter("estadoCancelado", EstadoReserva.CANCELADA).setParameter("fechaEntrada", fechaEntrada).setParameter("fechaSalida", fechaSalida).getResultList();
        }
    }

    @Override
    public List<Habitacion> obtenerHabitacionesPorReserva(int idReserva) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("SELECT h FROM Reserva r JOIN r.habitaciones h WHERE r.idReserva = :idReserva", Habitacion.class).setParameter("idReserva", idReserva).getResultList();
        }
    }

    @Override
    public int obtenerCapacidadListaHabitaciones(int idReserva) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            Long capacidadTotal = em.createQuery("SELECT SUM(h.capacidad) FROM Reserva r JOIN r.habitaciones h WHERE r.idReserva = :idReserva", Long.class).setParameter("idReserva", idReserva).getSingleResult();
            return capacidadTotal == null ? 0 : Math.toIntExact(capacidadTotal);
        }
    }
}
