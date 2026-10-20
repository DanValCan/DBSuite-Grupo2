package dbsuite.modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class Datos
{

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private ArrayList<Cliente> clientes;
    private ArrayList<Hotel> hoteles;
    private ArrayList<Reserva> reservas;
    private ArrayList<Habitacion> habitaciones;

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public Datos() {
        clientes = new ArrayList<>();
        hoteles = new ArrayList<>();
        reservas = new ArrayList<>();
        habitaciones = new ArrayList<>();
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public ArrayList<Cliente> getClientes() {
        return clientes;
    }
    public ArrayList<Hotel> getHoteles() { return hoteles; }
    public ArrayList<Reserva> getReservas() {
        return reservas;
    }
    public ArrayList<Habitacion> getHabitaciones() {
        return habitaciones;
    }

//--SETTERS------------------------------------------------------------------------------------------------------------
    public void setClientes(ArrayList<Cliente> clientes) {
        this.clientes = clientes;
    }
    public void setHoteles(ArrayList<Hotel> hoteles) {
        this.hoteles = hoteles;
    }
    public void setReservas(ArrayList<Reserva> reservas) {
        this.reservas = reservas;
    }
    public void setHabitaciones(ArrayList<Habitacion> habitaciones) {
        this.habitaciones = habitaciones;
    }

//--TO STRING----------------------------------------------------------------------------------------------------------
    @Override
    public String toString() {
        return "Datos{" +
                "clientes=" + clientes +
                ", hoteles=" + hoteles +
                ", reservas=" + reservas +
                ", habitaciones=" + habitaciones +
                '}';
    }

//--MÉTODOS DE CLIENTE-------------------------------------------------------------------------------------------------
    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
    }
    /*public Cliente buscarClientePorNombreApellido(String criterio) {

        for (Cliente cliente : clientes) {

            if (cliente.getNombre().equalsIgnoreCase(criterio)) {
                return cliente;
            } else if (cliente.getApellido().equalsIgnoreCase(criterio)) {
                return cliente;
            }
        }

        return null;
    }*/
    public ArrayList<Cliente> buscarClientePorNombreApellido(String criterio) {

        ArrayList<Cliente> resultados = new ArrayList<>();

        for (Cliente cliente : clientes) {

            if (cliente.getNombre().equalsIgnoreCase(criterio) || cliente.getApellido().equalsIgnoreCase(criterio)) {

                resultados.add(cliente);

            }
        }

        return resultados;
    }
    public void modificarCliente(Cliente cliente) {}
    public void eliminarCliente(int idCliente) {}

//--MÉTODOS DE HOTEL---------------------------------------------------------------------------------------------------
    public void agregarHotel(Hotel hotel) {
        hoteles.add(hotel);
    }
    public void buscarHotelCiudad(int idHotel) {}
    public void obtenerHabitacionesHotel(Hotel hotel) {}

//--MÉTODOS DE HABITACIÓN----------------------------------------------------------------------------------------------
    public void buscarDisponibilidadPorFechas(int idFechas) {}
    public void filtrarCapacidad() {}
    public void agregarHabitacion(Habitacion habitacion) {
        habitaciones.add(habitacion);
    }

//--MÉTODOS DE Reserva-------------------------------------------------------------------------------------------------
    public void agregarReserva(Reserva reserva) {
        reservas.add(reserva);
    }
    public void cancelarReserva() {}
    public void modificarReserva(Reserva reserva) {}
    public void comprobarDisponibilidad(int idFechas) {}
    public void buscarReservas(int idFechas) {}
    public ArrayList<Habitacion> buscarDisponibilidadPorFechas(LocalDate fechaEntrada, LocalDate fechaSalida) {

        ArrayList<Habitacion> disponibles = new ArrayList<>();

        for (Habitacion habitacion : habitaciones) {

            boolean ocupada = false;

            for (Reserva reserva : reservas) {

                if (reserva.getHabitaciones().contains(habitacion)) {

                    if (fechaEntrada.isBefore(reserva.getFechaSalida()) && fechaSalida.isAfter(reserva.getFechaEntrada())) {
                        ocupada = true;
                        break;
                    }
                }
            }

            if (!ocupada) {
                disponibles.add(habitacion);
            }
        }

        return disponibles;
    }

    public void cargarDatosPrueba() {

        clientes.add(
                new Cliente(
                        1,
                        "Pepito",
                        "Palotes",
                        "666111222",
                        "pepito@palotes.com",
                        "07010",
                        TipoDocumento.DNI,
                        "12345678A"
                )
        );

        clientes.add(
                new Cliente(
                        2,
                        "Juan",
                        "Palomo",
                        "444222555",
                        "juan@palomo.com",
                        "08800",
                        TipoDocumento.NIE,
                        "X12345678"
                )
        );


        hoteles.add(
                new Hotel(
                        1,
                        "Hotel Desilusión",
                        "Palma",
                        "07010"
                )
        );

        habitaciones.add(
                new DobleTerraza(
                        true,
                        true,
                        1,
                        101,
                        2,
                        120.0
                )
        );

        Habitacion habitacionPrueba = new DobleTerraza(true, true, 1, 101, 2, 120.0);

        ArrayList<Habitacion> listaHabitacionesReserva = new ArrayList<>();
        listaHabitacionesReserva.add(habitacionPrueba);

        reservas.add(
                new Reserva(1,LocalDate.of(2026,10,21), LocalDate.of(2026, 10, 23),2, EstadoReserva.CONFIRMADA,
                        listaHabitacionesReserva
                )
        );
    }
}

