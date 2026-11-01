package dbsuite.dao.implementaciones;

import com.mysql.cj.jdbc.StatementImpl;
import dbsuite.dao.interfaces.IHabitacionesDAO;
import dbsuite.database.Conexion;
import dbsuite.modelo.DobleTerraza;
import dbsuite.modelo.DobleVistaMar;
import dbsuite.modelo.Habitacion;
import dbsuite.modelo.Suite;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HabitacionesDAO implements IHabitacionesDAO {


    @Override
    public boolean agregarHabitacion (Habitacion habitacion, int idHotel){
        String sql = "INSERT INTO habitaciones (numeroHabitacion, capacidad, precioPorNoche, idHotel, tipoHabitacion, kingBed, twinBed, balcon, terraza, playaGrande, playaPequena) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)){
            sentencia.setInt(1, habitacion.getNumeroHabitacion());
            sentencia.setInt(2, habitacion.getCapacidad());
            sentencia.setDouble(3, habitacion.getPrecioPorNoche());
            sentencia.setInt(4, idHotel);

            if (habitacion instanceof Suite) {
                sentencia.setString(5, "Suite");
                sentencia.setBoolean(6, ((Suite) habitacion).isKingBed());
                sentencia.setBoolean(7, ((Suite) habitacion).isTwinBed());
                sentencia.setNull(8, java.sql.Types.BOOLEAN);
                sentencia.setNull(9, java.sql.Types.BOOLEAN);
                sentencia.setNull(10, java.sql.Types.BOOLEAN);
                sentencia.setNull(11, java.sql.Types.BOOLEAN);

            }else if (habitacion instanceof DobleTerraza) {
                sentencia.setString(5, "DobleTerraza");
                sentencia.setNull(6, java.sql.Types.BOOLEAN);
                sentencia.setNull(7, java.sql.Types.BOOLEAN);
                sentencia.setBoolean(8, ((DobleTerraza) habitacion).isBalcon());
                sentencia.setBoolean(9, ((DobleTerraza) habitacion).isTerraza());
                sentencia.setNull(10, java.sql.Types.BOOLEAN);
                sentencia.setNull(11, java.sql.Types.BOOLEAN);
            }else if (habitacion instanceof DobleVistaMar) {
                sentencia.setString(5, "DobleTerraza");
                sentencia.setNull(6, java.sql.Types.BOOLEAN);
                sentencia.setNull(7, java.sql.Types.BOOLEAN);
                sentencia.setNull(8, java.sql.Types.BOOLEAN);
                sentencia.setNull(9, java.sql.Types.BOOLEAN);
                sentencia.setBoolean(10, ((DobleVistaMar) habitacion).isPlayaGrande());
                sentencia.setBoolean(11, ((DobleVistaMar) habitacion).isPlayaPequena());
            }
            return sentencia.executeUpdate() > 0;

        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Habitacion> obtenerListaHabitaciones(){
        String sql = "SELECT * FROM habitaciones";
        List<Habitacion> listaHabitaciones = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
        PreparedStatement sentencia = conexion.prepareStatement(sql)){


            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    int idHabitacion = resultado.getInt("idHabitacion");
                    int numeroHabitacion = resultado.getInt("numeroHabitacion");
                    int capacidad = resultado.getInt("capacidad");
                    double precioPorNoche = resultado.getDouble("precioPorNoche");
                    String tipoHabitacion = resultado.getString("tipoHabitacion");

                    Habitacion h = null;
                    switch (tipoHabitacion) {
                        case "Suite":
                            boolean kingBed = resultado.getBoolean("kingBed");
                            boolean twinBed = resultado.getBoolean("twinBed");
                            h = new Suite(kingBed, twinBed, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                            break;

                        case "DobleTerraza":
                            boolean balcon = resultado.getBoolean("balcon");
                            boolean terraza = resultado.getBoolean("terraza");
                            h = new DobleTerraza(balcon, terraza, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                            break;

                        case "DobleVistaMar":
                            boolean playaGrande = resultado.getBoolean("playaGrande");
                            boolean playaPequena = resultado.getBoolean("playaPequena");
                            h = new DobleVistaMar(playaGrande, playaPequena, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                            break;

                        default:
                            throw new SQLException("Tipo de habitación desconocido: " + tipoHabitacion);
                    }
                    listaHabitaciones.add(h);

                }
            }
            return listaHabitaciones;

        } catch (SQLException e){
            e.printStackTrace(); //TODO
            return listaHabitaciones;
        }
    }

    @Override
    public List<Habitacion> obtenerHabitacionesHotel(int idHotel) {
        String sql = "SELECT * FROM habitaciones WHERE idHotel = ?";
        List<Habitacion> listaHabitaciones = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)){

            sentencia.setInt(1, idHotel);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    int idHabitacion = resultado.getInt("idHabitacion");
                    int numeroHabitacion = resultado.getInt("numeroHabitacion");
                    int capacidad = resultado.getInt("capacidad");
                    double precioPorNoche = resultado.getDouble("precioPorNoche");
                    String tipoHabitacion = resultado.getString("tipoHabitacion");

                    Habitacion h = null;
                    switch (tipoHabitacion) {
                        case "Suite":
                            boolean kingBed = resultado.getBoolean("kingBed");
                            boolean twinBed = resultado.getBoolean("twinBed");
                            h = new Suite(kingBed, twinBed, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                            break;

                        case "DobleTerraza":
                            boolean balcon = resultado.getBoolean("balcon");
                            boolean terraza = resultado.getBoolean("terraza");
                            h = new DobleTerraza(balcon, terraza, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                            break;

                        case "DobleVistaMar":
                            boolean playaGrande = resultado.getBoolean("playaGrande");
                            boolean playaPequena = resultado.getBoolean("playaPequena");
                            h = new DobleVistaMar(playaGrande, playaPequena, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                            break;

                        default:
                            throw new SQLException("Tipo de habitación desconocido: " + tipoHabitacion);
                    }
                    listaHabitaciones.add(h);

                }
            }
            return listaHabitaciones;

        }catch (SQLException e){
            e.printStackTrace();
            return listaHabitaciones;
        }
    }

    @Override
    public Habitacion obtenerHabitacionPorId(int idHotel, int idHabitacion){
        String sql = "SELECT * FROM habitaciones WHERE idHotel = ? AND idHabitacion = ?";

        Habitacion h = null;

        try(Connection conexion = Conexion.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql)){

            sentencia.setInt(1, idHotel);
            sentencia.setInt(2, idHabitacion);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    int numeroHabitacion = resultado.getInt("numeroHabitacion");
                    int capacidad = resultado.getInt("capacidad");
                    double precioPorNoche = resultado.getDouble("precioPorNoche");
                    String tipoHabitacion = resultado.getString("tipoHabitacion");

                    switch (tipoHabitacion) {
                        case "Suite":
                            boolean kingBed = resultado.getBoolean("kingBed");
                            boolean twinBed = resultado.getBoolean("twinBed");
                            h = new Suite(kingBed, twinBed, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                            break;

                        case "DobleTerraza":
                            boolean balcon = resultado.getBoolean("balcon");
                            boolean terraza = resultado.getBoolean("terraza");
                            h = new DobleTerraza(balcon, terraza, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                            break;

                        case "DobleVistaMar":
                            boolean playaGrande = resultado.getBoolean("playaGrande");
                            boolean playaPequena = resultado.getBoolean("playaPequena");
                            h = new DobleVistaMar(playaGrande, playaPequena, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                            break;

                        default:
                            throw new SQLException("Tipo de habitación desconocido: " + tipoHabitacion);
                    }
                }
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
        return h;
    }

    @Override
    public List<Habitacion> obtenerHabitacionesCapacidad(int idHotel, int capacidad){
        String sql =  "SELECT * FROM habitaciones WHERE idHotel = ? AND capacidad = ?";
        List<Habitacion> listaHabitaciones = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)){

            sentencia.setInt(1, idHotel);
            sentencia.setInt(2, capacidad);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    int idHabitacion = resultado.getInt("idHabitacion");
                    int numeroHabitacion = resultado.getInt("numeroHabitacion");
                    double precioPorNoche = resultado.getDouble("precioPorNoche");
                    String tipoHabitacion = resultado.getString("tipoHabitacion");

                    Habitacion h = null;
                    switch (tipoHabitacion) {
                        case "Suite":
                            boolean kingBed = resultado.getBoolean("kingBed");
                            boolean twinBed = resultado.getBoolean("twinBed");
                            h = new Suite(kingBed, twinBed, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                            break;

                        case "DobleTerraza":
                            boolean balcon = resultado.getBoolean("balcon");
                            boolean terraza = resultado.getBoolean("terraza");
                            h = new DobleTerraza(balcon, terraza, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                            break;

                        case "DobleVistaMar":
                            boolean playaGrande = resultado.getBoolean("playaGrande");
                            boolean playaPequena = resultado.getBoolean("playaPequena");
                            h = new DobleVistaMar(playaGrande, playaPequena, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                            break;

                        default:
                            throw new SQLException("Tipo de habitación desconocido: " + tipoHabitacion);
                    }
                    listaHabitaciones.add(h);

                }
            }
            return listaHabitaciones;

        }catch (SQLException e){
            e.printStackTrace();
            return listaHabitaciones;
        }
    }

    @Override
    public List<Habitacion> filtrarHabitacionesPorTipo(int idHotel, String tipoHabitacion){
        String sql =  "SELECT * FROM habitaciones WHERE idHotel = ? AND tipoHabitacion = ?";
        List<Habitacion> listaHabitaciones = new ArrayList<>();

        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)){

            sentencia.setInt(1, idHotel);
            sentencia.setString(2, tipoHabitacion);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    int idHabitacion = resultado.getInt("idHabitacion");
                    int numeroHabitacion = resultado.getInt("numeroHabitacion");
                    double precioPorNoche = resultado.getDouble("precioPorNoche");
                    int capacidad =  resultado.getInt("capacidad");

                    Habitacion h = null;
                    switch (tipoHabitacion) {
                        case "Suite":
                            boolean kingBed = resultado.getBoolean("kingBed");
                            boolean twinBed = resultado.getBoolean("twinBed");
                            h = new Suite(kingBed, twinBed, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                            break;

                        case "DobleTerraza":
                            boolean balcon = resultado.getBoolean("balcon");
                            boolean terraza = resultado.getBoolean("terraza");
                            h = new DobleTerraza(balcon, terraza, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                            break;

                        case "DobleVistaMar":
                            boolean playaGrande = resultado.getBoolean("playaGrande");
                            boolean playaPequena = resultado.getBoolean("playaPequena");
                            h = new DobleVistaMar(playaGrande, playaPequena, idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
                            break;

                        default:
                            throw new SQLException("Tipo de habitación desconocido: " + tipoHabitacion);
                    }
                    listaHabitaciones.add(h);

                }
            }
            return listaHabitaciones;

        }catch (SQLException e){
            e.printStackTrace();
            return listaHabitaciones;
        }
    }

    @Override
    public boolean eliminarHabitacion(int idHabitacion) {
        String sql = "DELETE FROM habitaciones WHERE idHabitacion = ?";

        try(Connection conexion = Conexion.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql)){

            sentencia.setInt(1, idHabitacion);
            return sentencia.executeUpdate() > 0;

        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }
    }
}
