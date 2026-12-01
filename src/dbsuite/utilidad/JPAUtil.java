package dbsuite.utilidad;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.logging.Level;
import java.util.logging.Logger;

public class JPAUtil {

    private static final String PERSISTENCE_UNIT_NAME = "DBSuitePU";
    private static final EntityManagerFactory emf = buildEntityManagerFactory();

    private JPAUtil() {
    }

    private static EntityManagerFactory buildEntityManagerFactory() {

        Logger.getLogger("org.hibernate").setLevel(Level.WARNING);

        try {
            return Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
        } catch (Throwable ex) {
            System.err.println("Error al inicializar EntityManagerFactory: " + ex.getMessage());
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public static void cerrar() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
