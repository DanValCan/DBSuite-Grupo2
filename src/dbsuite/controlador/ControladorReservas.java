package dbsuite.controlador;

import dbsuite.modelo.Habitacion;
import dbsuite.modelo.Reserva;
import dbsuite.modelo.Datos;
import dbsuite.modelo.EstadoReserva;

import java.time.LocalDate;
import java.util.ArrayList;

public class ControladorReservas {

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private Datos datosReserva = new Datos();

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public ControladorReservas(Datos datosReserva) {
        this.datosReserva = datosReserva;
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public Datos getDatosReserva() {
        return datosReserva;
    }

//--SETTERS------------------------------------------------------------------------------------------------------------
    public void setDatosReserva(Datos datosReserva) {
        this.datosReserva = datosReserva;
    }

//--MÉTODOS---------------------------------------------------------------------------------------------------------
    public void agregarReserva(int idReserva, LocalDate fechaEntrada, LocalDate fechaSalida, int numeroPersonas, /*double importeTotal,*/ EstadoReserva estadoReserva, ArrayList<Habitacion> habitaciones) {
        Reserva reserva = new Reserva(idReserva, fechaEntrada, fechaSalida, numeroPersonas, /*importeTotal,*/ estadoReserva, habitaciones);
        datosReserva.agregarReserva(reserva);
    }
    public ArrayList<Reserva> listarReservas() {
        return datosReserva.getReservas();
    }
    public void modificarReserva() {}
    public void cancelarReserva() {}
    public void buscarReservaCliente() {}
    public void buscarReservaHotel() {}
    public void buscarReservaEstado() {}
}
