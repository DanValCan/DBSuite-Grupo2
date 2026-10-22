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
    public ArrayList<Hotel> getHoteles() {
        return hoteles;
    }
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
    public ArrayList<Cliente> buscarClientePorNombreApellido(String criterio) {

        ArrayList<Cliente> resultados = new ArrayList<>();

        for (Cliente cliente : clientes) {

            if (cliente.getNombre().equalsIgnoreCase(criterio) || cliente.getApellido().equalsIgnoreCase(criterio)) {

                resultados.add(cliente);

            }
        }

        return resultados;
    }
    public boolean eliminarCliente(int idCliente) {
        return clientes.removeIf(cliente -> cliente.getIdCliente() == idCliente);
    }

//--MÉTODOS DE HOTEL---------------------------------------------------------------------------------------------------
    public void agregarHotel(Hotel hotel) {
        hoteles.add(hotel);
    }
    public ArrayList<Hotel> buscarHotelesPorCiudad(String criterio) {

        ArrayList<Hotel> resultados = new ArrayList<>();

        for (Hotel hotel : hoteles) {

            if (hotel.getCiudad().equalsIgnoreCase(criterio)) {

                resultados.add(hotel);

            }
        }

        return resultados;
    }
    public void obtenerHabitacionesHotel(Hotel hotel) {}

//--MÉTODOS DE HABITACIÓN----------------------------------------------------------------------------------------------
    public void agregarHabitacion(Habitacion habitacion) {
    habitaciones.add(habitacion);
}
    public ArrayList<Habitacion> buscarDisponibilidadPorFechas(LocalDate fechaEntrada, LocalDate fechaSalida) {

        ArrayList<Habitacion> disponibles = new ArrayList<>();

        //System.out.println("Número de reservas: " + reservas.size());

        for (Habitacion habitacion : habitaciones) {

            //System.out.println("\nComprobando habitación " + habitacion.getNumeroHabitacion());

            boolean ocupada = false;

            for (Reserva reserva : reservas) {

                //System.out.println("Comparando con reserva " + reserva.getIdReserva());

                //System.out.println("Está en reserva: " + reserva.getHabitaciones().contains(habitacion));

                if (reserva.getHabitaciones().contains(habitacion)) {

                    boolean solapanFechas = fechaEntrada.isBefore(reserva.getFechaSalida()) &&
                                    fechaSalida.isAfter(reserva.getFechaEntrada());

                    //System.out.println("Solapan fechas: " + solapanFechas);

                    if (solapanFechas) {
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
    public void filtrarPorCapacidad() {}

//--MÉTODOS DE RESERVA-------------------------------------------------------------------------------------------------
    public void agregarReserva(Reserva reserva) {
        reservas.add(reserva);
    }
    public ArrayList<Reserva> consultarReservaPorId(int idReserva) {

        ArrayList<Reserva> resultados = new ArrayList<>();

        for (Reserva reserva : reservas) {

            if (reserva.getIdReserva() == idReserva) {

                resultados.add(reserva);

            }
        }

        return resultados;
    }
    public boolean cancelarReserva(int idReserva) {

        for (Reserva reserva : reservas) {

            if (reserva.getIdReserva() == idReserva) {

                reserva.setEstado(EstadoReserva.CANCELADA);

                return true;
            }
        }

        return false;

    }
    public void modificarReserva(Reserva reserva) {}
    public void comprobarDisponibilidad(int idFechas) {}


//--MÉTODOS DE PRUEBA--------------------------------------------------------------------------------------------------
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

        hoteles.add(
                new Hotel(
                        2,
                        "Hotel Pujol",
                        "Barcelona",
                        "08800"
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

        habitaciones.add(
                new DobleVistaMar(
                        true,
                        false,
                        2,
                        102,
                        1,
                        130.0
                )
        );

        Habitacion habitacionPrueba1 = new DobleTerraza(true, true, 1, 101, 2, 120.0);
        Habitacion habitacionPrueba2 = new DobleVistaMar(true, true, 2, 102, 1, 150.0);

        ArrayList<Habitacion> listaHabitacionesReserva1 = new ArrayList<>();
        listaHabitacionesReserva1.add(habitacionPrueba1);
        ArrayList<Habitacion> listaHabitacionesReserva2 = new ArrayList<>();
        listaHabitacionesReserva2.add(habitacionPrueba2);

        reservas.add(new Reserva(1,LocalDate.of(2026,10,21),
                LocalDate.of(2026, 10, 23),2, EstadoReserva.CONFIRMADA, listaHabitacionesReserva1)
        );

        reservas.add(new Reserva(2,LocalDate.of(2026,11,11),
                LocalDate.of(2026, 11, 12),1, EstadoReserva.CONFIRMADA, listaHabitacionesReserva2)
        );
    }
}

