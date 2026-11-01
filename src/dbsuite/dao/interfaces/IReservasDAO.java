package dbsuite.dao.interfaces;

import dbsuite.modelo.Habitacion;

public interface IReservasDAO {
    public boolean habitacionOcupada(int idHabitacion, String fechaEntrada, String fechaSalida, Integer idReservaIgnorar);
}
