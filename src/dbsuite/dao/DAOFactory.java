package dbsuite.dao;

import dbsuite.dao.implementaciones.ClientesDAO;
import dbsuite.dao.implementaciones.HotelesDAO;
import dbsuite.dao.interfaces.IClientesDAO;
import dbsuite.dao.interfaces.IHotelesDAO;

public class DAOFactory {
    public static IClientesDAO getClienteDAO() {
        return new ClientesDAO();
    }

    public static IHotelesDAO getHotelesDAO() {
        return new HotelesDAO();
    }

    public static IHabitacionesDAO getHabitacionesDAO() {
        return new HabitacionesDAO();
    }

    public static IReservasDAO getReservasDAO() {
        return new ReservasDAO();
    }
}

