package dbsuite.dao;

import dbsuite.dao.implementaciones.ClientesDAO;
import dbsuite.dao.interfaces.IClientesDAO;

public class DAOFactory {
    public static IClientesDAO getClienteDAO() {
        return new ClientesDAO();
    }
}

