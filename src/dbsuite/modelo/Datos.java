package dbsuite.modelo;

import java.util.ArrayList;

public class Datos {

    private ArrayList<Cliente> clientes;

    public Datos() {
        clientes = new ArrayList<>();
    }

    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }
}
