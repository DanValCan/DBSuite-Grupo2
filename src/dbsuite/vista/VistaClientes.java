package dbsuite.vista;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.Cliente;
import dbsuite.modelo.ClienteDuplicadoException;
import dbsuite.modelo.TipoDocumento;

import java.util.Collection;

public class VistaClientes {

    private final Controlador controlador;

    public VistaClientes(Controlador controlador) {
        this.controlador = controlador;
    }

    public void agregarCliente() {

        System.out.println();
        int idCliente = Entrada.leerEnteroPositivo("IdCliente: ");
        while (controlador.existeCliente(idCliente)) {
            System.out.println("Error: ya existe un cliente con el ID " + idCliente);
            idCliente = Entrada.leerEnteroPositivo("IdCliente: ");
        }
        String nombre = Entrada.leerTexto("Nombre: ");
        String apellido = Entrada.leerTexto("Apellido: ");
        String telefono = Entrada.leerTexto("Teléfono: ");
        String email = Entrada.leerTexto("Email: ");
        String codigoPostal = Entrada.leerTexto("Código Postal: ");

        System.out.println("Tipo Documento");
        System.out.println("--------------");
        System.out.println("1. DNI");
        System.out.println("2. PASAPORTE");
        System.out.println("3. NIE");
        System.out.println("4. OTROS");
        int opcion = Entrada.leerEnteroEnRango("Opción: ", 1, 4);

        TipoDocumento tipoDocumento;
        switch (opcion) {
            case 1:
                tipoDocumento = TipoDocumento.DNI;
                break;
            case 2:
                tipoDocumento = TipoDocumento.PASAPORTE;
                break;
            case 3:
                tipoDocumento = TipoDocumento.NIE;
                break;
            default:
                tipoDocumento = TipoDocumento.OTROS;
        }

        String numeroDocumento = Entrada.leerTexto("Número de documento: ");

        try {
            controlador.agregarCliente(idCliente, nombre, apellido, telefono, email, codigoPostal, tipoDocumento, numeroDocumento);
            System.out.println("Cliente añadido correctamente.");
        } catch (ClienteDuplicadoException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void listarClientes() {

        Collection<Cliente> clientes = controlador.listarClientes();

        if (clientes.isEmpty()) {
            System.out.println("\nNo existen clientes en el sistema.");
            return;
        }

        System.out.println();
        System.out.println("Listado de Clientes");
        System.out.println("-------------------");

        for (Cliente cliente : clientes) {
            System.out.println("Id: " + cliente.getIdCliente());
            System.out.println("Nombre: " + cliente.getNombre());
            System.out.println("Apellido: " + cliente.getApellido());
            System.out.println("Teléfono: " + cliente.getTelefono());
            System.out.println("Email: " + cliente.getEmail());
            System.out.println("Código Postal: " + cliente.getCodigoPostal());
            System.out.println("Tipo Documento: " + cliente.getTipoDocumento());
            System.out.println("Número Documento: " + cliente.getNumeroDocumento());
            System.out.println("Reservas: " + cliente.getReservas().size());
            System.out.println(" ");
        }
    }
}