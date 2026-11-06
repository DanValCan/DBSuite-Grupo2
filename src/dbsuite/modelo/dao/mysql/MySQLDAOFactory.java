package dbsuite.modelo.dao.mysql;

import dbsuite.modelo.dao.ClienteDAO;
import dbsuite.modelo.dao.DAOFactory;
import dbsuite.modelo.dao.HabitacionDAO;
import dbsuite.modelo.dao.HotelDAO;
import dbsuite.modelo.dao.ReservaDAO;

// Promete devolver interfaces pero crea clases concretas ya que asi quien recibe el objeto solo ve
// la interfaz y no se entera de que hay MySQL
public class MySQLDAOFactory extends DAOFactory {

    @Override
    public ClienteDAO getClienteDAO() {
        return new ClienteDAOMySQL();
    }

    @Override
    public HotelDAO getHotelDAO() {
        return new HotelDAOMySQL();
    }

    @Override
    public HabitacionDAO getHabitacionDAO() {
        return new HabitacionDAOMySQL();
    }

    @Override
    public ReservaDAO getReservaDAO() {
        return new ReservaDAOMySQL();
    }
}
