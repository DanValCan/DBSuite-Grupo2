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
    public void crearReserva(int idReserva, LocalDate fechaEntrada, LocalDate fechaSalida, int numeroPersonas, EstadoReserva estadoReserva, ArrayList<Habitacion> habitaciones) {
        Reserva reserva = new Reserva(idReserva, fechaEntrada, fechaSalida, numeroPersonas, estadoReserva, habitaciones);
        datosReserva.agregarReserva(reserva);
    }
    public ArrayList<Reserva> consultarReserva() {
        return datosReserva.getReservas();
    }
    public ArrayList<Reserva> consultarReservaPorId(int idReserva) {
        return datosReserva.consultarReservaPorId(idReserva);
    }
    public void modificarReserva() {}
    public void cancelarReserva() {}
    public void buscarReservaCliente() {}
    public void buscarReservaHotel() {}
    public void buscarReservaEstado() {}
}
