package dbsuite.controlador;

import dbsuite.modelo.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Controlador {


    // Declarar variables.
    private final Datos datos;

    // Constructor.
    public Controlador() {
        datos = new Datos();
    }

    //method para agregar un cliente.
    public void agregarCliente(int idCliente, String nombre, String apellido, String direccion, String telefono, String email, String codigoPostal, TipoDocumento tipoDocumento, String numDocumento) {

        Cliente cliente = new Cliente(idCliente, nombre, apellido, direccion, telefono, email, codigoPostal, tipoDocumento, numDocumento);
        datos.agregarCliente(cliente);
    }

    //method para agregar un hotel.
    public void agregarHotel(int idHotel, String nombre, String ciudad, String codigoPostal) {

        Hotel hotel = new Hotel(idHotel, nombre, ciudad, codigoPostal);

        datos.agregarHotel(hotel);
    }

    // method para crear una habitación según su tipo.
    public void crearHabitacion(int idHotel, int tipoHabitacion,
                                int idHabitacion, int numeroHabitacion,
                                int capacidad, double precioPorNoche,
                                boolean opcion1, boolean opcion2) {

        Habitacion habitacion;

        switch (tipoHabitacion) {
            case 1:
                habitacion = new DobleTerraza(
                        opcion1, opcion2, idHabitacion,
                        numeroHabitacion, capacidad, precioPorNoche);
                break;

            case 2:
                habitacion = new DobleVistaMar(
                        opcion1, opcion2, idHabitacion,
                        numeroHabitacion, capacidad, precioPorNoche);
                break;

            case 3:
                habitacion = new Suite(
                        opcion1, opcion2, idHabitacion,
                        numeroHabitacion, capacidad, precioPorNoche);
                break;

            default:
                throw new IllegalArgumentException(
                        "Tipo de habitación no válido");
        }

        datos.agregarHabitacion(idHotel, habitacion);
    }

    // method para listar las habitaciones de un hotel.
    public List<Habitacion> listarHabitaciones(int idHotel) {
        return datos.listarHabitaciones(idHotel);
    }

    // method para buscar una habitación por su ID dentro de un hotel.
    public Habitacion buscarHabitacionPorId(int idHotel, int idHabitacion) {
        return datos.buscarHabitacionPorId(idHotel, idHabitacion);
    }

    // method para modificar los datos de una habitación.
    public void modificarHabitacion(int idHotel, int idHabitacion,
                                    int numeroHabitacion, int capacidad,
                                    double precioPorNoche) {

        datos.modificarHabitacion(idHotel, idHabitacion,
                numeroHabitacion, capacidad, precioPorNoche);
    }

    // method para eliminar una habitación de un hotel.
    public void eliminarHabitacion(int idHotel, int idHabitacion) {
        datos.eliminarHabitacion(idHotel, idHabitacion);
    }

    // method para agregar una reserva.
    public void agregarReserva(int idReserva, int idCliente, int idHotel, int idHabitacion,
                               LocalDate fechaEntrada, LocalDate fechaSalida,
                               int numeroPersonas,
                               EstadoReserva estadoReserva) {

        Cliente cliente = datos.buscarClientePorId(idCliente);

        if (cliente == null) {
            throw new IllegalArgumentException(
                    "No existe ningún cliente con ese ID");
        }

        Hotel hotel = datos.buscarHotelPorId(idHotel);

        if (hotel == null) {
            throw new IllegalArgumentException(
                    "No existe ningún hotel con ese ID");
        }
        Habitacion habitacion = datos.buscarHabitacionPorId(idHotel, idHabitacion);

        if (habitacion == null) {
            throw new IllegalArgumentException(
                    "No existe ninguna habitación con ese ID en el hotel");
        }
        if (numeroPersonas > habitacion.getCapacidad()) {
            throw new CapacidadHabitacionException(
                    "La habitación no tiene capacidad suficiente para ese número de personas");
        }
        // Calcular el número de noches de la reserva.
        long numeroNoches = java.time.temporal.ChronoUnit.DAYS.between(
                fechaEntrada, fechaSalida);

        // Calcular el importe total según las noches y el precio de la habitación.
        double importeTotal = numeroNoches * habitacion.getPrecioPorNoche();

        Reserva reserva = new Reserva(
                idReserva, fechaEntrada, fechaSalida,
                numeroPersonas, importeTotal, estadoReserva);

        reserva.setCliente(cliente);
        reserva.setHotel(hotel);
        reserva.addHabitacion(habitacion);
        datos.agregarReserva(reserva);
    }

    //method para listar los clientes.
    public ArrayList<Cliente> listarClientes() {
        return datos.getClientes();
    }

    // method para buscar un cliente por su ID.
    public Cliente buscarClientePorId(int idCliente) {
        return datos.buscarClientePorId(idCliente);
    }

    // method para modificar los datos de un cliente.
    public void modificarCliente(int idCliente, String nombre, String apellido,
                                 String direccion, String telefono, String email,
                                 String codigoPostal, TipoDocumento tipoDocumento,
                                 String numeroDocumento) {

        datos.modificarCliente(idCliente, nombre, apellido, direccion,
                telefono, email, codigoPostal, tipoDocumento, numeroDocumento);
    }

    // method para eliminar un cliente por su ID.
    public void eliminarCliente(int idCliente) {
        datos.eliminarCliente(idCliente);
    }

    //method para listar los hoteles.
    public ArrayList<Hotel> listarHoteles() { return datos.getHoteles(); }

    // method para buscar un hotel por su ID.
    public Hotel buscarHotelPorId(int idHotel) {
        return datos.buscarHotelPorId(idHotel);
    }

    // method para modificar los datos de un hotel.
    public void modificarHotel(int idHotel, String nombre, String ciudad, String codigoPostal) {
        datos.modificarHotel(idHotel, nombre, ciudad, codigoPostal);
    }

    // method para eliminar un hotel por su ID.
    public void eliminarHotel(int idHotel) {
        datos.eliminarHotel(idHotel);
    }

    //method para listar las reservas.
    public ArrayList<Reserva> listarReservas() { return datos.getReservas(); }

    // method para buscar una reserva por su ID.
    public Reserva buscarReservaPorId(int idReserva) {
        return datos.buscarReservaPorId(idReserva);
    }

    // method para cancelar una reserva por su ID.
    public void cancelarReserva(int idReserva) {
        datos.cancelarReserva(idReserva);
    }


}

