package dbsuite.utilidad;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.logging.Level;
import java.util.logging.Logger;

public class JPAUtil {
    private static final EntityManagerFactory emf;

    static {
        Logger.getLogger("org.hibernate").setLevel(Level.WARNING);

        emf = Persistence.createEntityManagerFactory("DBSuitePU");

        System.out.println("[DBSuite] Persistencia inicializada correctamente.");
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public static void cerrar() {
        emf.close();
    }
}