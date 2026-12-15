package dbsuite.modelo.dao.implementaciones;


import dbsuite.modelo.Hotel;
import dbsuite.modelo.dao.interfaces.IHotelesDAO;
import dbsuite.utilidad.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class HotelesDAO implements IHotelesDAO {

    //CREATE
    @Override
    public boolean agregarHotel(Hotel hotel) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            EntityTransaction tx = em.getTransaction();

            try {
                tx.begin();
                em.persist(hotel);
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

    //READ
    @Override
    public List<Hotel> listarHoteles() {
        try (EntityManager em = JPAUtil.getEntityManager()) {

            return em.createQuery("SELECT h FROM Hotel h", Hotel.class).getResultList();
        }
    }

    @Override
    public Hotel buscarHotelPorId(int id) {
        try (EntityManager em = JPAUtil.getEntityManager()) {

            return em.find(Hotel.class, id);

        }
    }

    @Override
    public List<Hotel> getHotelesPorCiudad(String ciudad) {
        try (EntityManager em = JPAUtil.getEntityManager()) {

            String patron = "%" + ciudad.toLowerCase() + "%";

            return em.createQuery("SELECT h FROM Hotel h " + "WHERE LOWER(h.ciudad) LIKE :texto", Hotel.class).setParameter("texto", patron).getResultList();
        }
    }

    @Override
    public boolean actualizarHotel(Hotel hotel) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();

                Hotel existente = em.find(Hotel.class, hotel.getIdHotel());

                if (existente == null) {
                    tx.rollback();
                    return false;
                }
                em.merge(hotel);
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
    public boolean eliminarHotel(int idHotel) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();

                Hotel existente = em.find(Hotel.class, idHotel);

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
