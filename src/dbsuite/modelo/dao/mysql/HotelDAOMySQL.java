package dbsuite.modelo.dao.mysql;

import dbsuite.modelo.Hotel;
import dbsuite.modelo.dao.ConexionBD;
import dbsuite.modelo.dao.DAOException;
import dbsuite.modelo.dao.HotelDAO;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class HotelDAOMySQL implements HotelDAO {

    // Mismo molde que el de cliente con transaccion y procedimiento ya que todas las escrituras del
    // proyecto siguen la misma estructura
    @Override
    public void insertar(Hotel hotel) throws DAOException {
        String sql = "{CALL sp_insertar_hotel(?, ?, ?, ?)}";

        try (Connection con = ConexionBD.getConexion()) {
            con.setAutoCommit(false);

            try (CallableStatement cs = con.prepareCall(sql)) {
                cs.setString(1, hotel.getNombre());
                cs.setString(2, hotel.getCiudad());
                cs.setString(3, hotel.getCodigoPostal());
                cs.registerOutParameter(4, Types.INTEGER);

                cs.execute();
                con.commit();

                hotel.setIdHotel(cs.getInt(4));
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new DAOException("Error al insertar el hotel: " + e.getMessage(), e);
        }
    }

    // Trae el hotel con todas sus habitaciones dentro ya que los menus siempre las necesitan y asi no
    // hay que pedirlas aparte
    @Override
    public Hotel buscarPorId(int idHotel) throws DAOException {
        try (Connection con = ConexionBD.getConexion()) {
            return cargarConHabitaciones(con, idHotel);
        } catch (SQLException e) {
            throw new DAOException("Error al buscar el hotel: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Hotel> listar() throws DAOException {
        return consultar("SELECT idHotel FROM hotel ORDER BY idHotel", null);
    }

    @Override
    public List<Hotel> buscarPorCiudad(String ciudad) throws DAOException {
        return consultar(
                "SELECT idHotel FROM hotel WHERE ciudad LIKE ? ORDER BY idHotel",
                "%" + ciudad + "%"
        );
    }

    // Sacamos primero los ids y luego cargamos cada hotel entero reutilizando la misma conexion para
    // no abrir una conexion por hotel
    private List<Hotel> consultar(String sql, String parametro) throws DAOException {
        try (Connection con = ConexionBD.getConexion()) {
            List<Integer> ids = new ArrayList<>();

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                if (parametro != null) {
                    ps.setString(1, parametro);
                }

                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        ids.add(rs.getInt(1));
                    }
                }
            }

            List<Hotel> hoteles = new ArrayList<>();

            for (int id : ids) {
                hoteles.add(cargarConHabitaciones(con, id));
            }

            return hoteles;
        } catch (SQLException e) {
            throw new DAOException("Error al consultar hoteles: " + e.getMessage(), e);
        }
    }

    // Dos consultas seguidas una para el hotel y otra para sus habitaciones y agregarHabitacion ademas
    // enlaza los objetos en los dos sentidos
    static Hotel cargarConHabitaciones(Connection con, int idHotel) throws SQLException {
        Hotel hotel = null;

        String sqlHotel = "SELECT idHotel, nombre, ciudad, codigoPostal FROM hotel WHERE idHotel = ?";

        try (PreparedStatement ps = con.prepareStatement(sqlHotel)) {
            ps.setInt(1, idHotel);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    hotel = new Hotel(
                            rs.getInt("idHotel"),
                            rs.getString("nombre"),
                            rs.getString("ciudad"),
                            rs.getString("codigoPostal")
                    );
                }
            }
        }

        if (hotel == null) {
            return null;
        }

        String sqlHabitaciones = HabitacionDAOMySQL.SELECT_HABITACIONES
                + " WHERE idHotel = ? ORDER BY numeroHabitacion";

        try (PreparedStatement ps = con.prepareStatement(sqlHabitaciones)) {
            ps.setInt(1, idHotel);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hotel.agregarHabitacion(HabitacionDAOMySQL.mapear(rs));
                }
            }
        }

        return hotel;
    }
}
