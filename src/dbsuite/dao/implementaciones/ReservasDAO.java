package dbsuite.dao.implementaciones;

import dbsuite.dao.interfaces.IReservasDAO;
import dbsuite.database.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReservasDAO implements IReservasDAO {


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
}
