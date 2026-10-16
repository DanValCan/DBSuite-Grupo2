package dbsuite.controlador;

import dbsuite.modelo.EstadoReserva;
import dbsuite.modelo.Hotel;
import dbsuite.modelo.Reserva;

import java.time.LocalDate;
import java.util.ArrayList;

public class ControladorGeneral {

    /*
//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private Datos datosCliente = new Datos();
    private Datos datosHotel = new Datos();
    private Datos datosReserva = new Datos();

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public ControladorClientes() {
        this.datosCliente = datosCliente;
        this.datosHotel = datosHotel;
        this.datosReserva = datosReserva;
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public Datos getDatosCliente() {
        return datosCliente;
    }
    public Datos getDatosHotel() {
        return datosHotel;
    }
    public Datos getDatosReserva() {
        return datosReserva;
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public void setDatosCliente(Datos datosCliente) {
        this.datosCliente = datosCliente;
    }
    public void setDatosHotel(Datos datosHotel) {
        this.datosHotel = datosHotel;
    }
    public void setDatosReserva(Datos datosReserva) {
        this.datosReserva = datosReserva;
    }

//--MÉTODOS------------------------------------------------------------------------------------------------------------
    public void agregarCliente(int idCliente, String nombre, String apellido, String direccion, String telefono, String email, String codigoPostal, TipoDocumento tipoDocumento, String numDocumento) {
        Cliente cliente = new Cliente(idCliente, nombre, apellido, telefono, email,codigoPostal, tipoDocumento, numDocumento);
        datosCliente.agregarCliente(cliente);
    }
    public ArrayList<Cliente> listarClientes() {
        return datosCliente.getClientes();
    }
    public void agregarHotel(int idHotel, String nombre, String ciudad, String codigoPostal) {
        Hotel hotel = new Hotel(idHotel, nombre, ciudad, codigoPostal);
        datosHotel.agregarHotel(hotel);
    }
    public ArrayList<Hotel> listarHoteles() { return datosHotel.getHoteles(); }
    public void agregarReserva(int idReserva, LocalDate fechaEntrada, LocalDate fechaSalida, int numeroPersonas, double importeTotal, EstadoReserva estadoReserva) {
        Reserva reserva = new Reserva(idReserva, fechaEntrada, fechaSalida, numeroPersonas, importeTotal, estadoReserva);
        datosReserva.agregarReserva(reserva);
    }
    public ArrayList<Reserva> listarReservas() {
        return datosReserva.getReservas();
    }

    */
}
