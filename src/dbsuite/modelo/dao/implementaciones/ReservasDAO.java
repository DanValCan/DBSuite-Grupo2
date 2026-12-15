package dbsuite.modelo.dao.implementaciones;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.EstadoReserva;
import dbsuite.modelo.Habitacion;
import dbsuite.modelo.Reserva;
import dbsuite.modelo.dao.interfaces.IReservasDAO;
import dbsuite.utilidad.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservasDAO implements IReservasDAO {

    @Override
    public Reserva agregarReserva(Reserva reserva, List<Habitacion> habitaciones) {

        try (EntityManager em = JPAUtil.getEntityManager()) {
            EntityTransaction tx = em.getTransaction();

            try {

                tx.begin();
                List<Habitacion> habitacionesGestionadas = new ArrayList<>();

                for (Habitacion habitacion : habitaciones) {

                    Habitacion gestionada = em.getReference(Habitacion.class, habitacion.getIdHabitacion());

                    habitacionesGestionadas.add(gestionada);
                }
                reserva.setHabitaciones(habitacionesGestionadas);

                Cliente clienteGestionado = em.getReference(Cliente.class, reserva.getIdCliente());
                reserva.setCliente(clienteGestionado);

                em.persist(reserva);
                tx.commit();

                return reserva;
            } catch (RuntimeException e) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                return null;
            }
        }
    }

    @Override
    public boolean habitacionOcupada(int idHabitacion, LocalDate fechaEntrada, LocalDate fechaSalida, Integer idReservaIgnorar) {

        try (EntityManager em = JPAUtil.getEntityManager()) {
            Long cantidad = em.createQuery("SELECT COUNT(r) FROM Reserva r " + "JOIN r.habitaciones h " + "WHERE h.idHabitacion = :idHabitacion " + "AND r.estado <> :estadoCancelado " + "AND r.fechaEntrada < :fechaSalida " + "AND r.fechaSalida > :fechaEntrada " + "AND (:idReservaIgnorar IS NULL OR r.idReserva <> :idReservaIgnorar)", Long.class).setParameter("idHabitacion", idHabitacion).setParameter("fechaEntrada", fechaEntrada).setParameter("fechaSalida", fechaSalida).setParameter("idReservaIgnorar", idReservaIgnorar).setParameter("estadoCancelado", EstadoReserva.CANCELADA).getSingleResult();

            return cantidad > 0;
        }
    }


    @Override
    public List<Reserva> getReservas() {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.createQuery("SELECT r FROM Reserva r", Reserva.class).getResultList();
        }
    }

    @Override
    public Reserva buscarReservaPorId(int idReserva) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            return em.find(Reserva.class, idReserva);
        }
    }

    @Override
    public List<Reserva> obtenerReservasPorCliente(int idCliente) {
        try (EntityManager em = JPAUtil.getEntityManager()) {

            return em.createQuery("SELECT r FROM Reserva r WHERE r.cliente.idCliente = :idCliente", Reserva.class).setParameter("idCliente", idCliente).getResultList();
        }
    }

    @Override
    public Reserva modificarReserva(int idReserva, Reserva nuevosDatos, List<Habitacion> habitaciones) {

        try (EntityManager em = JPAUtil.getEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();

                Reserva existente = em.find(Reserva.class, idReserva);
                if (existente == null) {
                    tx.rollback();
                    return null;
                }
                existente.setFechaEntrada(nuevosDatos.getFechaEntrada());
                existente.setFechaSalida(nuevosDatos.getFechaSalida());
                existente.setNumeroPersonas(nuevosDatos.getNumeroPersonas());
                existente.setImporteTotal(nuevosDatos.getImporteTotal());
                existente.setEstado(nuevosDatos.getEstado());
                Cliente clienteExistente = em.getReference(Cliente.class, nuevosDatos.getIdCliente());

                existente.setCliente(clienteExistente);

                List<Habitacion> habitacionesExistentes = new ArrayList<>();

                for (Habitacion habitacion : habitaciones) {
                    Habitacion gestionada = em.getReference(Habitacion.class, habitacion.getIdHabitacion());

                    habitacionesExistentes.add(gestionada);
                }

                existente.setHabitaciones(habitacionesExistentes);
                tx.commit();
                return existente;

            } catch (RuntimeException e) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                return null;
            }
        }
    }

    @Override
    public List<Reserva> buscarReservasPorHotel(int idHotel) {

        try (EntityManager em = JPAUtil.getEntityManager()) {

            return em.createQuery("SELECT DISTINCT r FROM Reserva r JOIN r.habitaciones h WHERE h.hotel.idHotel = :idHotel", Reserva.class).setParameter("idHotel", idHotel).getResultList();

        }
    }

    @Override
    public List<Reserva> buscarReservasPorFechaEntrada(LocalDate fechaEntrada) {

        try (EntityManager em = JPAUtil.getEntityManager()) {

            return em.createQuery("SELECT r FROM Reserva r WHERE r.fechaEntrada = :fechaEntrada", Reserva.class).setParameter("fechaEntrada", fechaEntrada).getResultList();
        }
    }

    @Override
    public List<Reserva> buscarReservasPorFechaSalida(LocalDate fechaSalida) {
        try (EntityManager em = JPAUtil.getEntityManager()) {

            return em.createQuery("SELECT r FROM Reserva r WHERE r.fechaSalida = :fechaSalida", Reserva.class).setParameter("fechaSalida", fechaSalida).getResultList();
        }
    }

    @Override
    public List<Reserva> buscarReservasPorEstado(EstadoReserva estado) {
        try (EntityManager em = JPAUtil.getEntityManager()) {

            return em.createQuery("SELECT r FROM Reserva r WHERE r.estado = :estado", Reserva.class).setParameter("estado", estado).getResultList();
        }
    }

    @Override
    public boolean cambiarEstadoReserva(int idReserva, EstadoReserva estado) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();

                Reserva existente = em.find(Reserva.class, idReserva);

                if (existente == null) {
                    tx.rollback();
                    return false;
                }

                existente.setEstado(estado);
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
    public boolean eliminarReserva(int idReserva) {

        try (EntityManager em = JPAUtil.getEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();

                Reserva existente = em.find(Reserva.class, idReserva);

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
}
