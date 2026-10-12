package dbsuite.controlador;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.Hotel;
import dbsuite.modelo.TipoDocumento;
import dbsuite.modelo.Datos;

import java.util.ArrayList;

public class Controlador {

    //Declarar Variables
    private Datos datosCliente;
    private Datos datosHotel;

    //Constructor.
    public Controlador() {
        datosCliente = new Datos();
        datosHotel = new Datos();
    }

    //method para agregar un cliente.
    public void agregarCliente(int idCliente, String nombre, String apellido, String direccion, String telefono, String email, String codigoPostal, TipoDocumento tipoDocumento, String numDocumento) {

        Cliente cliente = new Cliente(idCliente, nombre, apellido, telefono, email,codigoPostal, tipoDocumento, numDocumento);

        datosCliente.agregarCliente(cliente);
    }

    //method para agregar un hotel.
    public void agregarHotel(int idHotel, String nombre, String ciudad, String codigoPostal) {

        Hotel hotel = new Hotel(idHotel, nombre, ciudad, codigoPostal);

        datosHotel.agregarHotel(hotel);
    }

    //method para listar los clientes.
    public ArrayList<Cliente> listarClientes() {
        return datosCliente.getClientes();
    }

    //method para listar los hoteles.
    public ArrayList<Hotel> listarHoteles() { return datosHotel.getHoteles(); }

}
