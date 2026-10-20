package dbsuite.modelo;

import java.util.ArrayList;
import java.util.List;

public class Datos {

    //Declaración Variables.
    private final ArrayList<Cliente> clientes;
    private final ArrayList<Hotel> hoteles;
    private final ArrayList<Reserva> reservas;

    //Controlador.
    public Datos() {
        clientes = new ArrayList<>();
        hoteles = new ArrayList<>();
        reservas = new ArrayList<>();
    }

    //method para agregar un cliente.
    public void agregarCliente(Cliente cliente) {
        for (Cliente clienteExistente : clientes) {
            if (clienteExistente.getIdCliente() == cliente.getIdCliente()) {
                throw new IllegalArgumentException("Ya existe un cliente con ese ID");
            }
        }

        clientes.add(cliente);
    }

    //method para agregar un hotel.
    public void agregarHotel(Hotel hotel) {
        for (Hotel hotelExistente : hoteles) {
            if (hotelExistente.getIdHotel() == hotel.getIdHotel()) {
                throw new IllegalArgumentException("Ya existe un hotel con ese ID");
            }
        }

        hoteles.add(hotel);
    }


    // method para agregar una habitación a un hotel.
    public void agregarHabitacion(int idHotel, Habitacion habitacion) {

        Hotel hotel = buscarHotelPorId(idHotel);

        if (hotel == null) {
            throw new IllegalArgumentException("No existe ningún hotel con ese ID");
        }

        for (Habitacion habitacionExistente : hotel.getHabitaciones()) {
            if (habitacionExistente.getIdHabitacion() == habitacion.getIdHabitacion()) {
                throw new IllegalArgumentException("Ya existe una habitación con ese ID en el hotel");
            }

            if (habitacionExistente.getNumeroHabitacion() == habitacion.getNumeroHabitacion()) {
                throw new IllegalArgumentException("Ya existe una habitación con ese número en el hotel");
            }
        }

        habitacion.setHotel(hotel);
        hotel.getHabitaciones().add(habitacion);
    }

    // method para obtener las habitaciones de un hotel.
    public List<Habitacion> listarHabitaciones(int idHotel) {

        Hotel hotel = buscarHotelPorId(idHotel);

        if (hotel == null) {
            throw new IllegalArgumentException("No existe ningún hotel con ese ID");
        }

        return hotel.getHabitaciones();
    }

    // method para buscar una habitación por su ID dentro de un hotel.
    public Habitacion buscarHabitacionPorId(int idHotel, int idHabitacion) {

        Hotel hotel = buscarHotelPorId(idHotel);

        if (hotel == null) {
            throw new IllegalArgumentException("No existe ningún hotel con ese ID");
        }

        for (Habitacion habitacion : hotel.getHabitaciones()) {
            if (habitacion.getIdHabitacion() == idHabitacion) {
                return habitacion;
            }
        }

        return null;
    }


    // method para modificar los datos de una habitación.
    public void modificarHabitacion(int idHotel, int idHabitacion,
                                    int numeroHabitacion, int capacidad,
                                    double precioPorNoche) {

        Habitacion habitacion = buscarHabitacionPorId(idHotel, idHabitacion);

        if (habitacion == null) {
            throw new IllegalArgumentException("No existe ninguna habitación con ese ID en el hotel");
        }

        if (numeroHabitacion <= 0 || capacidad <= 0 || precioPorNoche <= 0) {
            throw new IllegalArgumentException("El número, la capacidad y el precio deben ser mayores que cero");
        }

        Hotel hotel = buscarHotelPorId(idHotel);

        for (Habitacion otraHabitacion : hotel.getHabitaciones()) {
            if (otraHabitacion != habitacion &&
                    otraHabitacion.getNumeroHabitacion() == numeroHabitacion) {
                throw new IllegalArgumentException("Ya existe una habitación con ese número en el hotel");
            }
        }

        habitacion.setNumeroHabitacion(numeroHabitacion);
        habitacion.setCapacidad(capacidad);
        habitacion.setPrecioPorNoche(precioPorNoche);
    }

    // method para eliminar una habitación de un hotel.
    public void eliminarHabitacion(int idHotel, int idHabitacion) {

        Habitacion habitacion = buscarHabitacionPorId(idHotel, idHabitacion);

        if (habitacion == null) {
            throw new IllegalArgumentException("No existe ninguna habitación con ese ID en el hotel");
        }

        Hotel hotel = buscarHotelPorId(idHotel);

        hotel.getHabitaciones().remove(habitacion);
    }

    //method para agregar una reserva.
    public void agregarReserva(Reserva reserva) {
        reservas.add(reserva);
    }

    //method para listar los clientes.
    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    // method para buscar un cliente por su ID.
    public Cliente buscarClientePorId(int idCliente) {
        for (Cliente cliente : clientes) {
            if (cliente.getIdCliente() == idCliente) {
                return cliente;
            }
        }
        return null;
    }
    // method para modificar los datos de un cliente.
    public void modificarCliente(int idCliente, String nombre, String apellido,
                                 String direccion, String telefono, String email,
                                 String codigoPostal, TipoDocumento tipoDocumento,
                                 String numeroDocumento) {

        Cliente cliente = buscarClientePorId(idCliente);

        if (cliente == null) {
            throw new IllegalArgumentException("No existe ningún cliente con ese ID");
        }

        cliente.setNombre(nombre);
        cliente.setApellido(apellido);
        cliente.setDireccion(direccion);
        cliente.setTelefono(telefono);
        cliente.setEmail(email);
        cliente.setCodigoPostal(codigoPostal);
        cliente.setTipoDocumento(tipoDocumento);
        cliente.setNumeroDocumento(numeroDocumento);
    }

    // method para eliminar un cliente por su ID.
    public void eliminarCliente(int idCliente) {
        Cliente cliente = buscarClientePorId(idCliente);

        if (cliente == null) {
            throw new IllegalArgumentException("No existe ningún cliente con ese ID");
        }

        clientes.remove(cliente);
    }
    //method para listar los hoteles.
    public ArrayList<Hotel> getHoteles() { return hoteles; }

    // method para buscar un hotel por su ID.
    public Hotel buscarHotelPorId(int idHotel) {
        for (Hotel hotel : hoteles) {
            if (hotel.getIdHotel() == idHotel) {
                return hotel;
            }
        }
        return null;
    }

    // method para modificar los datos de un hotel.
    public void modificarHotel(int idHotel, String nombre, String ciudad, String codigoPostal) {
        Hotel hotel = buscarHotelPorId(idHotel);

        if (hotel == null) {
            throw new IllegalArgumentException("No existe ningún hotel con ese ID");
        }

        hotel.setNombre(nombre);
        hotel.setCiudad(ciudad);
        hotel.setCodigoPostal(codigoPostal);
    }

    // method para eliminar un hotel por su ID.
    public void eliminarHotel(int idHotel) {
        Hotel hotel = buscarHotelPorId(idHotel);

        if (hotel == null) {
            throw new IllegalArgumentException("No existe ningún hotel con ese ID");
        }

        hoteles.remove(hotel);
    }

    //method para listar los reservas.
    public ArrayList<Reserva> getReservas() {
        return reservas;
    }
}