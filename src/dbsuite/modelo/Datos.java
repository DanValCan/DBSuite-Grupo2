package dbsuite.modelo;

import java.util.ArrayList;

public class Datos {

    //Declaración Variables.
    private ArrayList<Cliente> clientes;
    private ArrayList<Hotel> hoteles;
    private ArrayList<Reserva> reservas;
    private ArrayList<Habitacion> habitaciones;

    //Controlador.
    public Datos() {
        clientes = new ArrayList<>();
        hoteles = new ArrayList<>();
        reservas = new ArrayList<>();
        habitaciones = new ArrayList<>();
    }

    //method para agregar un cliente.
    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    //method para agregar un hotel.
    public void agregarHotel(Hotel hotel) {
        hoteles.add(hotel);
    }

    //method para agregar una reserva.
    public void agregarReserva(Reserva reserva) {
        reservas.add(reserva);
    }

    public void agregarHabitacion(Habitacion habitacion) {
        habitaciones.add(habitacion);
    }

    //method para listar los clientes.
    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    //method para listar los hoteles.
    public ArrayList<Hotel> getHoteles() { return hoteles; }

    //method para listar los reservas.
    public ArrayList<Reserva> getReservas() {
        return reservas;
    }

    public ArrayList<Habitacion> getHabitaciones() {
        return habitaciones;
    }
}
