package dbsuite.modelo;

import java.util.LinkedHashMap;
import java.util.Map;

public class Datos {

    private final Map<Integer, Cliente> clientes;
    private final Map<Integer, Hotel> hoteles;
    private final Map<Integer, Habitacion> habitaciones;
    private final Map<Integer, Reserva> reservas;

    public Datos() {
        clientes = new LinkedHashMap<>();
        hoteles = new LinkedHashMap<>();
        habitaciones = new LinkedHashMap<>();
        reservas = new LinkedHashMap<>();
    }

    public Map<Integer, Cliente> getClientes() {
        return clientes;
    }

    public Map<Integer, Hotel> getHoteles() {
        return hoteles;
    }

    public Map<Integer, Habitacion> getHabitaciones() {
        return habitaciones;
    }

    public Map<Integer, Reserva> getReservas() {
        return reservas;
    }
}