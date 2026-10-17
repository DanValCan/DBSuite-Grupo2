package dbsuite.controlador;

import dbsuite.modelo.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ControladorHabitaciones {

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private Datos datosHabitacion = new Datos();

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public ControladorHabitaciones() {
        this.datosHabitacion = datosHabitacion;
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public Datos getDatosHabitacion() {
        return datosHabitacion;
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public void setDatosHabitacion(Datos datosHabitacion) {
        this.datosHabitacion = datosHabitacion;
    }

//--MÉTODOS------------------------------------------------------------------------------------------------------------
    public void agregarHabitaciones(int idHabitacion, int numHabitacion, int capacidad, double precioPorNoche) {
        Habitacion habitacion = new Habitacion(idHabitacion,numHabitacion,capacidad,precioPorNoche) {
            @Override
            public List<Reserva> getReservas() {
                return super.getReservas();
            };
        };
        datosHabitacion.agregarHabitacion(habitacion);
    }
    public ArrayList<Habitacion> listarHabitaciones() {
        return datosHabitacion.getHabitaciones();
    }
    public ArrayList<Habitacion> buscarDisponibilidadPorFechas(LocalDate fechaEntrada, LocalDate fechaSalida) {
        return datosHabitacion.buscarDisponibilidadPorFechas(fechaEntrada,fechaSalida);
    }

}
