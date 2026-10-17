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

//--MÉTODOS------------------------------------------------------------------------------------------------------------
    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
    }
    public void agregarHotel(Hotel hotel) {
        hoteles.add(hotel);
    }
    public void agregarReserva(Reserva reserva) {
        reservas.add(reserva);
    }
    public void agregarHabitacion(Habitacion habitacion) {
        habitaciones.add(habitacion);
    }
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
}
