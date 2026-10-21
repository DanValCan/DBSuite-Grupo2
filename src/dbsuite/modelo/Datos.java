package dbsuite.modelo;

import java.util.ArrayList;
import java.util.List;

public class Datos {

    // Colecciones de datos de la aplicación
    private List<Cliente> clientes;
    private List<Hotel> hoteles;
    private List<Reserva> reservas;

    // Constructor
    public Datos() {
        clientes = new ArrayList<>();
        hoteles = new ArrayList<>();
        reservas = new ArrayList<>();
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public List<Hotel> getHoteles() {
        return hoteles;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }
}