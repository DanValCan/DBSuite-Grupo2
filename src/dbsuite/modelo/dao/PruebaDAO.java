package dbsuite.modelo.dao;

import dbsuite.modelo.Cliente;

public class PruebaDAO {

    public static void main(String[] args) {
        DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.MYSQL);
        ClienteDAO clienteDAO = fabrica.getClienteDAO();

        try {
            for (Cliente cliente : clienteDAO.listar()) {
                System.out.println(cliente);
            }
        } catch (DAOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}