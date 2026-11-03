package dbsuite.dao.implementaciones;

import dbsuite.dao.interfaces.IReservasDAO;
import dbsuite.database.Conexion;
import dbsuite.modelo.Reserva;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReservasDAO implements IReservasDAO {

    private Reserva crearReserva(ResultSet resultado){ //metodo interno
        LocalDate fechaEntrada = resultado.getObject("fechaEntrada", LocalDate.class);
        LocalDate fechaSalida = resultado.getObject("fechaSalida", LocalDate.class);
        int numeroPersonas = resultado.getInt("numeroPersonas");
        EstadoReserva estadoReserva = EstadoReserva.valueOf(resultado.getString("estadoReserva"));
        double importeTotal = resultado.getDouble("importeTotal");
        int idCliente = resultado.getInt("idCliente");

        reserva = new Reserva(idReserva, fechaEntrada, fechaSalida, numeroPersonas, estadoReserva, importeTotal, idCliente);
        return reserva;
    }

    @Override 
    public boolean agregarReserva(Reserva reserva){
        String sql = "INSERT INTO reservas ("
        
    }
    @Override
    public boolean habitacionOcupada(int idHabitacion, String fechaEntrada, String fechaSalida, Integer idReservaIgnorar) {
        String sql= """
                SELECT EXISTS (
                    SELECT 1
                    FROM reservas
                    INNER JOIN detallereservas ON reservas.idReserva = detallereservas.idReserva
                    WHERE detallereservas.idHabitacion = ?
                        AND reservas.estadoReserva <> 'CANCELADA'
                        AND ? < reservas.fechaSalida
                        AND ? > reservas.fechaEntrada
                        AND (? IS NULL OR reservas.idReserva <> ?)
                );
                """;
        try (Connection conexion = Conexion.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);){

            sentencia.setInt(1, idHabitacion);
            sentencia.setString(2, fechaEntrada);
            sentencia.setString(3, fechaSalida);

            if (idReservaIgnorar == null) {
                sentencia.setNull(4, java.sql.Types.INTEGER);
                sentencia.setNull(5, java.sql.Types.INTEGER);
            } else {
                sentencia.setInt(4, idReservaIgnorar);
                sentencia.setInt(5, idReservaIgnorar);
            }

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return resultado.getBoolean(1);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al comprobar disponibilidad", e);
        }
        return false;
    }


    @Override
    public List<Reserva> getReservas(){
        String sql = "SELECT * FROM reservas";
        List<Reserva> reservas = new ArrayList<>();

        try(Connection conexion = Conexion.conectar();
        PreparedStatement sentencia = conexion.prepareStatement(sql)){
        try  (ResultSet resultado = sentencia.executeQuery()){
            while (resultado.next()) {
                Reserva reserva = crearReserva(resultado);
                reservas.add(reserva);
            }
        }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return reservas;
    }

    @Override
    public Reserva buscarReservaPorId(int idReserva){
        String sql = "SELECT * FROM reservas WHERE idReserva = ?";
        Reserva reserva = null;
        try(Connection conexion = Conexion.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql)){
            sentencia.setInt(1, idReserva);
            try(ResultSet resultado = sentencia.executeQuery()){
                if(resultado.next()){ 
                    reserva = crearReserva(resultado);
                }
            }

        } catch (SQLException e){
            e.printStackTrace();
        }
        return reserva;

    }

    @Override
    public List<Reserva> obtenerReservasPorCliente(int idCliente){
        String sql = "SELECT * FROM reservas WHERE idCliente = ?";

        List<Reserva> reservas = new ArrayList<>();
        try(Connection conexion = Conexion.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql)){
            sentencia.setString(1, idCliente);

            try(ResultSet resultado = sentencia.executeQuery()){
                while(resultado.next()){
                    Reserva reserva = crearReserva(resultado);
                    reservas.add(reserva);
                }
                
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return reservas;

    }
}
