package dbsuite.modelo.dao;

import dbsuite.modelo.dao.mysql.MySQLDAOFactory;

// Clase abstracta y no interfaz ya que necesitamos un metodo static que devuelva
// fabricas y una interfaz no puede tener uno asi
public abstract class DAOFactory {

    public static final int MYSQL = 1;

    public abstract ClienteDAO getClienteDAO();

    public abstract HotelDAO getHotelDAO();

    public abstract HabitacionDAO getHabitacionDAO();

    public abstract ReservaDAO getReservaDAO();

    // Este es el unico sitio fuera del paquete mysql donde se nombra MySQL asi que para cambiar de
    // motor solo habria que anadir un case aqui
    public static DAOFactory getDAOFactory(int tipo) {
        switch (tipo) {
            case MYSQL:
                return new MySQLDAOFactory();
            default:
                throw new IllegalArgumentException("Tipo de base de datos no soportado: " + tipo);
        }
    }
}
