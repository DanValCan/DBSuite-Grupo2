package dbsuite.dao.implementaciones;

import dbsuite.dao.interfaces.IHotelesDAO;
import dbsuite.database.Conexion;
import dbsuite.modelo.Hotel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HotelesDAO implements IHotelesDAO {

    //CREATE
    @Override
    public boolean agregarHotel(Hotel hotel) {
        String sql = "INSERT INTO hoteles(nombre, ciudad, codigoPostal) VALUES (?, ?, ?)";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)){ //dos condiciones en el try

            sentencia.setString(1, hotel.getNombre());
            sentencia.setString(2, hotel.getCiudad());
            sentencia.setString(3, hotel.getCodigoPostal());

            return sentencia.executeUpdate() > 0; //ejecuta la update y devuelve un booleano si se ha podido actualizar el cliente

        }
        catch (SQLException e){
            e.printStackTrace(); //TODO
            return false;
        }
    }

    //READ
    @Override
    public List<Hotel> listarHoteles(){
        String sql = "SELECT * FROM hoteles";
        List<Hotel> hoteles = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)){ //dos condiciones en el try

            try (ResultSet resultado = sentencia.executeQuery()){
                while (resultado.next()){
                    int id = resultado.getInt("idHotel");
                    String nombre = resultado.getString("nombre");
                    String ciudad = resultado.getString("ciudad");
                    String codigoPostal = resultado.getString("codigoPostal");

                    Hotel h = new Hotel(id, nombre, ciudad, codigoPostal);
                    hoteles.add(h);
                }

            }
        }
        catch (SQLException e){
            e.printStackTrace(); //TODO
            return hoteles;
        }
        return hoteles;
    }

    @Override
    public Hotel buscarHotelPorId(int id) {
        String sql = "SELECT * FROM hoteles WHERE idHotel = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)){ //dos condiciones en el try

            sentencia.setInt(1, id);

            try(ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    String nombre = resultado.getString("nombre");
                    String ciudad = resultado.getString("ciudad");
                    String codigoPostal = resultado.getString("codigoPostal");


                    Hotel h = new Hotel(id, nombre, ciudad, codigoPostal);
                    return h;
                }
                return null;
            }
        }
        catch (SQLException e){
            e.printStackTrace(); //TODO
            return null;
        }
    }

    @Override
    public List<Hotel> getHotelesPorCiudad(String ciudad) {
        String sql = "SELECT * FROM hoteles WHERE LOWER(ciudad) LIKE ?";
        List<Hotel> hoteles = new ArrayList<>();
        ciudad = ciudad.toLowerCase();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)){ //dos condiciones en el try

            sentencia.setString(1, "%" + ciudad + "%");

            try (ResultSet resultado = sentencia.executeQuery()){
                while (resultado.next()){
                    int id = resultado.getInt("idHotel");
                    String nombre = resultado.getString("nombre");
                    String codigoPostal = resultado.getString("codigoPostal");
                    ciudad = resultado.getString("ciudad");

                    Hotel h = new Hotel(id, nombre, ciudad, codigoPostal);
                    hoteles.add(h);
                }

            }
        }
        catch (SQLException e){
            e.printStackTrace(); //TODO
            return hoteles;
        }
        return hoteles;
    }

    @Override
    public boolean actualizarHotel(Hotel hotel) {
        String sql = "UPDATE hoteles SET nombre = ?, ciudad = ?, codigoPostal = ? WHERE idHotel = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) { //dos condiciones en el try

            sentencia.setString(1, hotel.getNombre());
            sentencia.setString(2, hotel.getCiudad());
            sentencia.setString(3, hotel.getCodigoPostal());

            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace(); //TODO
            return false;
        }
    }

    @Override
    public boolean eliminarHotel(int idHotel) {
        String sql = "DELETE FROM hoteles WHERE idHotel = ?";
        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)){ //dos condiciones en el try

            sentencia.setInt(1,idHotel);
            return sentencia.executeUpdate() > 0;
        }
        catch (SQLException e){
            e.printStackTrace(); //TODO
            return false;
        }

    }

}
