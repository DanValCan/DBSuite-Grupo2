package dbsuite.controlador;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.TipoDocumento;
import dbsuite.modelo.Datos;

import java.util.ArrayList;

public class Controlador {

    private Datos datos;

    public Controlador() {
        datos = new Datos();
    }
    public void agregarCliente(int idCliente, String nombre, String apellido, String direccion, String telefono, String email, String codigoPostal, TipoDocumento tipoDocumento, String numDocumento) {

        Cliente cliente = new Cliente(idCliente, nombre, apellido, telefono, email,codigoPostal, tipoDocumento, numDocumento);

        datos.agregarCliente(cliente);

    }

    public ArrayList<Cliente> listarClientes() {
        return datos.getClientes();
    }

}
