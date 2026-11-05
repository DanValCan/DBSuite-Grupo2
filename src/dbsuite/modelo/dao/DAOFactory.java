package dbsuite.modelo.dao;

import dbsuite.modelo.dao.implementaciones.*;
import dbsuite.modelo.dao.interfaces.*;
import dbsuite.modelo.dao.implementaciones.ClientesDAO;
import dbsuite.modelo.dao.implementaciones.HabitacionesDAO;
import dbsuite.modelo.dao.implementaciones.HotelesDAO;
import dbsuite.modelo.dao.implementaciones.ReservasDAO;
import dbsuite.modelo.dao.interfaces.IClientesDAO;
import dbsuite.modelo.dao.interfaces.IHabitacionesDAO;
import dbsuite.modelo.dao.interfaces.IHotelesDAO;
import dbsuite.modelo.dao.interfaces.IReservasDAO;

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

