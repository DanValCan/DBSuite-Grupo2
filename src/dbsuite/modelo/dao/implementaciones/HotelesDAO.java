package dbsuite.modelo.dao.implementaciones;

import dbsuite.modelo.Hotel;
import dbsuite.modelo.dao.interfaces.IHotelesDAO;
import dbsuite.utilidad.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

import java.sql.*;
import java.util.Collections;
import java.util.List;

public class HotelesDAO implements IHotelesDAO {

    //CREATE
    @Override
    public boolean agregarHotel(Hotel hotel) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            if (hotel.getIdHotel() == 0) {
                em.persist(hotel);
            } else {
                Hotel gestionado = em.merge(hotel);
                hotel.setIdHotel(gestionado.getIdHotel());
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
        /*String sql = "{CALL sp_agregarHotel(?, ?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql)) {

            sentencia.setString(1, hotel.getNombre());
            sentencia.setString(2, hotel.getCiudad());
            sentencia.setString(3, hotel.getCodigoPostal());
            sentencia.registerOutParameter(4, Types.INTEGER);

            sentencia.execute();

            int idHotel = sentencia.getInt(4);
            hotel.setIdHotel(idHotel);

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }*/
    }

    //READ
    @Override
    public List<Hotel> listarHoteles() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Hotel> query = em.createQuery(
                    "SELECT h FROM Hotel h ORDER BY h.idHotel",
                    Hotel.class
            );
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        } finally {
            em.close();
        }
        /*String sql = "SELECT * FROM hoteles";
        List<Hotel> hoteles = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) { //dos condiciones en el try

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    int id = resultado.getInt("idHotel");
                    String nombre = resultado.getString("nombre");
                    String ciudad = resultado.getString("ciudad");
                    String codigoPostal = resultado.getString("codigoPostal");

                    Hotel h = new Hotel(id, nombre, ciudad, codigoPostal);
                    hoteles.add(h);
                }

            }
        } catch (SQLException e) {
            e.printStackTrace(); //TODO
            return hoteles;
        }
        return hoteles;*/
    }

    @Override
    public Hotel buscarHotelPorId(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Hotel.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
        /*String sql = "SELECT * FROM hoteles WHERE idHotel = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) { //dos condiciones en el try

            sentencia.setInt(1, id);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    String nombre = resultado.getString("nombre");
                    String ciudad = resultado.getString("ciudad");
                    String codigoPostal = resultado.getString("codigoPostal");


                    Hotel h = new Hotel(id, nombre, ciudad, codigoPostal);
                    return h;
                }
                return null;
            }
        } catch (SQLException e) {
            e.printStackTrace(); //TODO
            return null;
        }*/
    }

    @Override
    public List<Hotel> getHotelesPorCiudad(String ciudad) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            String patron = "%" + ciudad.trim().toLowerCase() + "%";
            TypedQuery<Hotel> query = em.createQuery(
                    "SELECT h FROM Hotel h WHERE LOWER(h.ciudad) LIKE :patron ORDER BY h.nombre",
                    Hotel.class
            );
            query.setParameter("patron", patron);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        } finally {
            em.close();
        }
        /*String sql = "SELECT * FROM hoteles WHERE LOWER(ciudad) LIKE ?";
        List<Hotel> hoteles = new ArrayList<>();
        ciudad = ciudad.toLowerCase();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) { //dos condiciones en el try

            sentencia.setString(1, "%" + ciudad + "%");

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    int id = resultado.getInt("idHotel");
                    String nombre = resultado.getString("nombre");
                    String codigoPostal = resultado.getString("codigoPostal");
                    ciudad = resultado.getString("ciudad");

                    Hotel h = new Hotel(id, nombre, ciudad, codigoPostal);
                    hoteles.add(h);
                }

            }
        } catch (SQLException e) {
            e.printStackTrace(); //TODO
            return hoteles;
        }
        return hoteles;*/
    }

    @Override
    public boolean actualizarHotel(Hotel hotel) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.merge(hotel);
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
        /*String sql = "{CALL sp_actualizarHotel(?, ?, ?, ?)}";

        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql)) { //dos condiciones en el try

            sentencia.setString(1, hotel.getNombre());
            sentencia.setString(2, hotel.getCiudad());
            sentencia.setString(3, hotel.getCodigoPostal());
            sentencia.setInt(4, hotel.getIdHotel());

            sentencia.execute();
            return true;

        } catch (SQLException e) {
            e.printStackTrace(); //TODO
            return false;
        }*/
    }

    @Override
    public boolean eliminarHotel(int idHotel) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Hotel hotel = em.find(Hotel.class, idHotel);
            if (hotel == null) {
                tx.rollback();
                return false;
            }
            em.remove(hotel);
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
        /*String sql = "{CALL sp_eliminarHotel(?)}";
        try (Connection conexion = Conexion.conectar();
             CallableStatement sentencia = conexion.prepareCall(sql)) { //dos condiciones en el try

            sentencia.setInt(1, idHotel);
            sentencia.execute();
            return true;

        } catch (SQLException e) {
            e.printStackTrace(); //TODO
            return false;
        }*/
    }

}
