package dbsuite.modelo.dao.mysql;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.TipoDocumento;
import dbsuite.modelo.dao.ClienteDAO;
import dbsuite.modelo.dao.ConexionBD;
import dbsuite.modelo.dao.DAOException;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAOMySQL implements ClienteDAO {

    // Las columnas en un solo sitio ya que tres metodos usan el mismo SELECT y si anadimos una columna
    // solo hay que cambiarla aqui
    private static final String SELECT_CLIENTES =
            "SELECT idCliente, nombre, apellido, telefono, email, codigoPostal, "
                    + "tipoDocumento, numeroDocumento FROM cliente";

    // Abrimos transaccion y recogemos el id por el parametro OUT ya que lo genera MySQL y el objeto
    // Java entra con el id a cero
    @Override
    public void insertar(Cliente cliente) throws DAOException {
        String sql = "{CALL sp_insertar_cliente(?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection con = ConexionBD.getConexion()) {
            con.setAutoCommit(false);

            try (CallableStatement cs = con.prepareCall(sql)) {
                cs.setString(1, cliente.getNombre());
                cs.setString(2, cliente.getApellido());
                cs.setString(3, cliente.getTelefono());
                cs.setString(4, cliente.getEmail());
                cs.setString(5, cliente.getCodigoPostal());
                cs.setString(6, cliente.getTipoDocumento().name());
                cs.setString(7, cliente.getNumeroDocumento());
                cs.registerOutParameter(8, Types.INTEGER);

                cs.execute();
                con.commit();

                cliente.setIdCliente(cs.getInt(8));
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new DAOException("Error al insertar el cliente: " + e.getMessage(), e);
        }
    }

    // Igual que insertar pero con el id en el hueco 1 ya que ese le dice a MySQL a que cliente hay que
    // cambiarle los datos
    @Override
    public boolean actualizar(Cliente cliente) throws DAOException {
        String sql = "{CALL sp_actualizar_cliente(?, ?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection con = ConexionBD.getConexion()) {
            con.setAutoCommit(false);

            try (CallableStatement cs = con.prepareCall(sql)) {
                cs.setInt(1, cliente.getIdCliente());
                cs.setString(2, cliente.getNombre());
                cs.setString(3, cliente.getApellido());
                cs.setString(4, cliente.getTelefono());
                cs.setString(5, cliente.getEmail());
                cs.setString(6, cliente.getCodigoPostal());
                cs.setString(7, cliente.getTipoDocumento().name());
                cs.setString(8, cliente.getNumeroDocumento());
                cs.registerOutParameter(9, Types.INTEGER);

                cs.execute();
                con.commit();

                return cs.getInt(9) > 0;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new DAOException("Error al actualizar el cliente: " + e.getMessage(), e);
        }
    }

    // Recibe solo el id ya que para borrar no hacen falta los demas campos y pedir el objeto entero
    // obligaria a buscarlo antes
    @Override
    public boolean eliminar(int idCliente) throws DAOException {
        String sql = "{CALL sp_eliminar_cliente(?, ?)}";

        try (Connection con = ConexionBD.getConexion()) {
            con.setAutoCommit(false);

            try (CallableStatement cs = con.prepareCall(sql)) {
                cs.setInt(1, idCliente);
                cs.registerOutParameter(2, Types.INTEGER);

                cs.execute();
                con.commit();

                return cs.getInt(2) > 0;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new DAOException("Error al eliminar el cliente: " + e.getMessage(), e);
        }
    }

    // Abre su propia conexion y delega en la version interna de mas abajo ya que esa misma la
    // reutiliza ReservaDAOMySQL sin abrir otra
    @Override
    public Cliente buscarPorId(int idCliente) throws DAOException {
        try (Connection con = ConexionBD.getConexion()) {
            return buscarPorId(con, idCliente);
        } catch (SQLException e) {
            throw new DAOException("Error al buscar el cliente: " + e.getMessage(), e);
        }
    }

    // Sin transiccion ni procedimento ya que es una lectura y no escribe en la base de datos y
    // ordenamos porque asi siempre nos devuelve la lista ordenada aunque anadamos nuevos clientes
    @Override
    public List<Cliente> listar() throws DAOException {
        String sql = SELECT_CLIENTES + " ORDER BY idCliente";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            List<Cliente> clientes = new ArrayList<>();

            while (rs.next()) {
                clientes.add(mapear(rs));
            }

            return clientes;
        } catch (SQLException e) {
            throw new DAOException("Error al listar los clientes: " + e.getMessage(), e);
        }
    }

    // El texto del usuario se concatena en el valor y no en la consulta ya que el signo de
    // interrogacion va puesto antes y por eso esto no es SQL Injection
    @Override
    public List<Cliente> buscarPorNombreApellido(String texto) throws DAOException {
        String sql = SELECT_CLIENTES
                + " WHERE CONCAT(nombre, ' ', apellido) LIKE ? ORDER BY idCliente";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + texto + "%");

            try (ResultSet rs = ps.executeQuery()) {
                List<Cliente> clientes = new ArrayList<>();

                while (rs.next()) {
                    clientes.add(mapear(rs));
                }

                return clientes;
            }
        } catch (SQLException e) {
            throw new DAOException("Error al buscar clientes: " + e.getMessage(), e);
        }
    }

    // Recibe la conexion ya abierta en vez de abrir otra ya que la llama ReservaDAOMySQL cuando esta
    // montando una reserva entera
    static Cliente buscarPorId(Connection con, int idCliente) throws SQLException {
        String sql = SELECT_CLIENTES + " WHERE idCliente = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCliente);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    // Aqui pasamos de filas a objetos y el orden tiene que ser el del constructor de Cliente ya que si
    // cambiamos dos Strings de sitio compila igual y no avisa
    static Cliente mapear(ResultSet rs) throws SQLException {
        return new Cliente(
                rs.getInt("idCliente"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getString("telefono"),
                rs.getString("email"),
                rs.getString("codigoPostal"),
                TipoDocumento.valueOf(rs.getString("tipoDocumento")),
                rs.getString("numeroDocumento")
        );
    }
}
