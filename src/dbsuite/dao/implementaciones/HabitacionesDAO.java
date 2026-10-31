package dbsuite.dao.implementaciones;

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
}
