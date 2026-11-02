package dbsuite.dao;

import dbsuite.dao.implementaciones.*;
import dbsuite.dao.interfaces.*;

public class DAOFactory {
    public static IClientesDAO getClientesDAO() {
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

