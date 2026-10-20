package dbsuite.controlador;

import dbsuite.modelo.*;

import java.time.LocalDate;
import java.util.ArrayList;

public class Controlador {

    //Declarar Variables
    private final Datos datosCliente;
    private final Datos datosHotel;
    private final Datos datosReserva;

    //Constructor.
    public Controlador() {
        datosCliente = new Datos();
        datosHotel = new Datos();
        datosReserva = new Datos();
    }

    //method para agregar un cliente.
    public void agregarCliente(int idCliente, String nombre, String apellido, String direccion, String telefono, String email, String codigoPostal, TipoDocumento tipoDocumento, String numDocumento) {

        Cliente cliente = new Cliente(idCliente, nombre, apellido, direccion, telefono, email, codigoPostal, tipoDocumento, numDocumento);
        datosCliente.agregarCliente(cliente);
    }

    //method para agregar un hotel.
    public void agregarHotel(int idHotel, String nombre, String ciudad, String codigoPostal) {

        Hotel hotel = new Hotel(idHotel, nombre, ciudad, codigoPostal);

        datosHotel.agregarHotel(hotel);
    }

    //method para agregar una reserva.
    public void agregarReserva(int idReserva, LocalDate fechaEntrada, LocalDate fechaSalida, int numeroPersonas, double importeTotal, EstadoReserva estadoReserva) {

        Reserva reserva = new Reserva(idReserva, fechaEntrada, fechaSalida, numeroPersonas, importeTotal, estadoReserva);

        datosReserva.agregarReserva(reserva);
    }

    //method para listar los clientes.
    public ArrayList<Cliente> listarClientes() {
        return datosCliente.getClientes();
    }

    // method para buscar un cliente por su ID.
    public Cliente buscarClientePorId(int idCliente) {
        return datosCliente.buscarClientePorId(idCliente);
    }

    // method para modificar los datos de un cliente.
    public void modificarCliente(int idCliente, String nombre, String apellido,
                                 String direccion, String telefono, String email,
                                 String codigoPostal, TipoDocumento tipoDocumento,
                                 String numeroDocumento) {

        datosCliente.modificarCliente(idCliente, nombre, apellido, direccion,
                telefono, email, codigoPostal, tipoDocumento, numeroDocumento);
    }

    // method para eliminar un cliente por su ID.
    public void eliminarCliente(int idCliente) {
        datosCliente.eliminarCliente(idCliente);
    }

    //method para listar los hoteles.
    public ArrayList<Hotel> listarHoteles() { return datosHotel.getHoteles(); }

    // method para buscar un hotel por su ID.
    public Hotel buscarHotelPorId(int idHotel) {
        return datosHotel.buscarHotelPorId(idHotel);
    }

    // method para modificar los datos de un hotel.
    public void modificarHotel(int idHotel, String nombre, String ciudad, String codigoPostal) {
        datosHotel.modificarHotel(idHotel, nombre, ciudad, codigoPostal);
    }

    // method para eliminar un hotel por su ID.
    public void eliminarHotel(int idHotel) {
        datosHotel.eliminarHotel(idHotel);
    }

    //method para listar las reservas.
    public ArrayList<Reserva> listarReservas() { return datosReserva.getReservas(); }

}
