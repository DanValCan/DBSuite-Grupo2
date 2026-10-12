package dbsuite.modelo;

import java.util.ArrayList;

public class Datos {

    //Declaración Variables.
    private ArrayList<Cliente> clientes;
    private ArrayList<Hotel> hoteles;

    //Controlador.
    public Datos() {
        clientes = new ArrayList<>();
        hoteles = new ArrayList<>();
    }

    //method para agregar un cliente.
    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    //method para agregar un hotel.
    public void agregarHotel(Hotel hotel) {
        hoteles.add(hotel);
    }

    //method para listar los clientes.
    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    //method para listar los hoteles.
    public ArrayList<Hotel> getHoteles() { return hoteles; }
}
