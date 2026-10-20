package dbsuite.controlador;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.Datos;
import dbsuite.modelo.TipoDocumento;

import java.util.ArrayList;

public class ControladorClientes {

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private Datos datosCliente = new Datos();

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public ControladorClientes(Datos datosCliente) {
        this.datosCliente = datosCliente;
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public Datos getDatosCliente() {
        return datosCliente;
    }

    //--GETTERS------------------------------------------------------------------------------------------------------------
    public void setDatosCliente(Datos datosCliente) {
        this.datosCliente = datosCliente;
    }

    //--MÉTODOS------------------------------------------------------------------------------------------------------------
    public void agregarCliente(int idCliente, String nombre, String apellido, String telefono, String email, String codigoPostal, TipoDocumento tipoDocumento, String numDocumento) {
        Cliente cliente = new Cliente(idCliente, nombre, apellido, telefono, email, codigoPostal, tipoDocumento, numDocumento);
        datosCliente.agregarCliente(cliente);
    }
    public ArrayList<Cliente> listarClientes() {
        return datosCliente.getClientes();
    }
    public ArrayList<Cliente> buscarClientePorNombreApellido(String criterio) {
        return datosCliente.buscarClientePorNombreApellido(criterio);
    }
    /*public void modificarCliente(String nombre, String apellido, String telefono, String email) {
        datosCliente.modificarCliente();
    }*/
    public void eliminarCliente(int idCliente) {}
    public void consultarReservasCliente(int idCliente) {}
}
