package dbsuite.modelo.dao.implementaciones;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.dao.interfaces.IClientesDAO;
import dbsuite.utilidad.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class ClientesDAO implements IClientesDAO {

    // CRUD: Create    Read    Update    Delete

    /*  Métodos JDBC
        Insertar        --> executeUpdate()
        Actualizar      --> executeUpdate()
        Eliminar        --> executeUpdate()
        Obtener lista   --> executeQuery()
        Buscar por ID   --> executeQuery()

    */

    @Override
    public boolean agregarCliente(Cliente c) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            EntityTransaction tx = em.getTransaction();

            try {
                tx.begin();
                em.persist(c);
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
    public Cliente buscarPorId(int idCliente) {
        try (EntityManager em = JPAUtil.getEntityManager()) {

            return em.find(Cliente.class, idCliente);

        }
    }

    @Override
    public List<Cliente> buscarClientePorNombreApellido(String texto) {
        try (EntityManager em = JPAUtil.getEntityManager()) {

            String patron = "%" + texto.toLowerCase() + "%";

            return em.createQuery("SELECT c FROM Cliente c " + "WHERE LOWER(c.nombre) LIKE :texto " + "OR LOWER(c.apellido) LIKE :texto", Cliente.class).setParameter("texto", patron).getResultList();
        }
    }

    @Override
    public List<Cliente> listarClientes() {

        try (EntityManager em = JPAUtil.getEntityManager()) {

            return em.createQuery("SELECT c FROM Cliente c", Cliente.class).getResultList();
        }
    }

    @Override
    public boolean actualizarCliente(Cliente c) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();

                Cliente existente = em.find(Cliente.class, c.getIdCliente());

                if (existente == null) {
                    tx.rollback();
                    return false;
                }
                em.merge(c);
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
    public boolean eliminarCliente(int idCliente) {
        try (EntityManager em = JPAUtil.getEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();

                Cliente existente = em.find(Cliente.class, idCliente);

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
