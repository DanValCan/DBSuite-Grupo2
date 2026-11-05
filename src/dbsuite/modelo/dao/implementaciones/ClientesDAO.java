package dbsuite.modelo.dao.implementaciones;

import dbsuite.database.Conexion;
import dbsuite.modelo.Cliente;
import dbsuite.modelo.TipoDocumento;
import dbsuite.modelo.dao.interfaces.IClientesDAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientesDAO implements IClientesDAO {

    // CRUD: Create    Read    Update    Delete

    /*  Métodos JDBC
        Insertar        --> executeUpdate()
        Actualizar      --> executeUpdate()
        Eliminar        --> executeUpdate()
        Obtener lista   --> executeQuery()
        Buscar por ID   --> executeQuery()

    */

    @Override
    public boolean agregarCliente(Cliente c) {
        String sql = "INSERT INTO clientes(nombre, apellido, telefono, email, codigoPostal, tipoDocumento, numeroDocumento) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            sentencia.setString(1, c.getNombre());
            sentencia.setString(2, c.getApellido());
            sentencia.setString(3, c.getTelefono());
            sentencia.setString(4, c.getEmail());
            sentencia.setString(5, c.getCodigoPostal());
            sentencia.setString(6, c.getTipoDocumento().name());
            sentencia.setString(7, c.getNumeroDocumento());

            int filas = sentencia.executeUpdate();

            if (filas > 0) {
                try (ResultSet resultado = sentencia.getGeneratedKeys()) {
                    if (resultado.next()) {
                        c.setIdCliente(resultado.getInt(1));
                        return true;
                    }
                }
            }

            return false;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Cliente buscarPorId(int idCliente) {
        String sql = "SELECT * FROM clientes WHERE idCliente = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idCliente);//dos condiciones en el try

            try (ResultSet resultado = sentencia.executeQuery()) { //este try se usa para CERRAR el proceso de resultset al obtener resultados
                if (resultado.next()) {
                    String nombre = resultado.getString("nombre");
                    String apellido = resultado.getString("apellido");
                    String telefono = resultado.getString("telefono");
                    String email = resultado.getString("email");
                    String codigoPostal = resultado.getString("codigoPostal");
                    TipoDocumento tipoDocumento = TipoDocumento.valueOf(resultado.getString("tipoDocumento"));
                    String numeroDocumento = resultado.getString("numeroDocumento");

                    Cliente c = new Cliente(idCliente, nombre, apellido, telefono, email, codigoPostal, tipoDocumento, numeroDocumento);
                    return c;
                }
                return null;
            }
        } catch (SQLException e) {
            e.printStackTrace(); //TODO
            return null;
        }
    }

    @Override
    public List<Cliente> buscarClientePorNombreApellido(String texto) {
        String sql = "SELECT * FROM clientes WHERE LOWER(apellido) LIKE ? OR LOWER(nombre) LIKE ?";
        List<Cliente> clientes = new ArrayList<>();
        texto = texto.toLowerCase();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, texto + "%");
            sentencia.setString(2, texto + "%");

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    int idCliente = resultado.getInt("idCliente");
                    String nombre = resultado.getString("nombre");
                    String apellido = resultado.getString("apellido");
                    String telefono = resultado.getString("telefono");
                    String email = resultado.getString("email");
                    String codigoPostal = resultado.getString("codigoPostal");
                    TipoDocumento tipoDocumento = TipoDocumento.valueOf(resultado.getString("tipoDocumento"));
                    String numeroDocumento = resultado.getString("numeroDocumento");

                    Cliente c = new Cliente(idCliente, nombre, apellido, telefono, email, codigoPostal, tipoDocumento, numeroDocumento);
                    clientes.add(c);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace(); //TODO
            return clientes; //devuelve lista vacia si da error

        }
        return clientes;
    }

    @Override
    public List<Cliente> listarClientes() {
        String sql = "SELECT * FROM clientes";
        List<Cliente> clientes = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    int idCliente = resultado.getInt("idCliente");
                    String nombre = resultado.getString("nombre");
                    String apellido = resultado.getString("apellido");
                    String telefono = resultado.getString("telefono");
                    String email = resultado.getString("email");
                    String codigoPostal = resultado.getString("codigoPostal");
                    TipoDocumento tipoDocumento = TipoDocumento.valueOf(resultado.getString("tipoDocumento"));
                    String numeroDocumento = resultado.getString("numeroDocumento");

                    Cliente c = new Cliente(idCliente, nombre, apellido, telefono, email, codigoPostal, tipoDocumento, numeroDocumento);
                    clientes.add(c);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace(); //TODO
            return clientes;
        }
        return clientes;
    }

    @Override
    public boolean actualizarCliente(Cliente c) {
        String sql = "UPDATE clientes SET nombre = ?, apellido = ?, telefono = ?, email = ?, codigoPostal = ?, tipoDocumento = ?, numeroDocumento = ? WHERE idCliente = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) { //dos condiciones en el try

            sentencia.setString(1, c.getNombre());
            sentencia.setString(2, c.getApellido());
            sentencia.setString(3, c.getTelefono());
            sentencia.setString(4, c.getEmail());
            sentencia.setString(5, c.getCodigoPostal());
            sentencia.setString(6, c.getTipoDocumento().name());
            sentencia.setString(7, c.getNumeroDocumento());
            sentencia.setInt(8, c.getIdCliente());

            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(); //TODO
            return false;
        }

    }

    @Override
    public boolean eliminarCliente(int idCliente) {
        String sql = "DELETE FROM clientes WHERE idCliente = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) { //dos condiciones en el try

            sentencia.setInt(1, idCliente);
            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(); //TODO
            return false;
            //AA


        }

    }

}
