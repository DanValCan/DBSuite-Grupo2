package dbsuite.controlador;

import dbsuite.modelo.*;

import java.time.LocalDate;
import java.util.ArrayList;

public class Controlador {

    //Declarar Variables
    private Datos datos;

    //Constructor.
    public Controlador() {
        datos = new Datos();
    }

    //method para agregar un cliente.
    public void agregarCliente(int idCliente, String nombre, String apellido, String direccion, String telefono, String email, String codigoPostal, TipoDocumento tipoDocumento, String numDocumento) {

        Cliente cliente = new Cliente(idCliente, nombre, apellido, telefono, email, codigoPostal, tipoDocumento, numDocumento);

        datos.agregarCliente(cliente);
    }

    //method para agregar un hotel.
    public void agregarHotel(int idHotel, String nombre, String ciudad, String codigoPostal) {

        Hotel hotel = new Hotel(idHotel, nombre, ciudad, codigoPostal);

        datos.agregarHotel(hotel);
    }

    //method para agregar una reserva.
    public void agregarReserva(int idReserva, LocalDate fechaEntrada, LocalDate fechaSalida, int numeroPersonas, double importeTotal, EstadoReserva estadoReserva) {

        Reserva reserva = new Reserva(idReserva, fechaEntrada, fechaSalida, numeroPersonas, importeTotal, estadoReserva);

        datos.agregarReserva(reserva);
    }

    //method para listar los clientes.
    public ArrayList<Cliente> listarClientes() {
        return datos.getClientes();
    }

    //method para listar los hoteles.
    public ArrayList<Hotel> listarHoteles() {
        return datos.getHoteles();
    }

    //method para listar las reservas.
    public ArrayList<Reserva> listarReservas() {
        return datos.getReservas();
    }
}