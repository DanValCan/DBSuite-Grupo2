package dbsuite.vista;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.TipoDocumento;
import dbsuite.controlador.Controlador;

import java.util.ArrayList;
import java.util.Scanner;

public class VistaClientes {

    //Declaración Variables.
    private final Controlador controlador;
    private final Scanner scanner;

    //Constructor.
    public VistaClientes(Controlador controlador) {
        this.controlador = controlador;
        this.scanner = new Scanner(System.in);
    }

    //method para agregar un cliente.
    public void agregarCliente() {

        TipoDocumento tipoDocumento;

        System.out.print("IdCliente: ");
        int idCliente = Integer.parseInt(scanner.next());
        System.out.print("Nombre: ");
        String nombre = scanner.next();
        scanner.nextLine();
        System.out.print("Apellido: ");
        String apellido = scanner.next();
        scanner.nextLine();
        System.out.print("Direccion: ");
        String direccion = scanner.nextLine();
        System.out.print("Telefono: ");
        String telefono = scanner.next();
        scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.next();
        scanner.nextLine();
        System.out.print("Código Postal: ");
        String codigoPostal = scanner.next();
        scanner.nextLine();
        System.out.println("Tipo Documento");
        System.out.println("--------------");
        System.out.println("1. DNI");
        System.out.println("2. PASAPORTE");
        System.out.println("3. NIE");
        System.out.println("0. OTROS");
        System.out.print("Opción: ");
        int opcion = Integer.parseInt(scanner.next());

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
            case 0:
                tipoDocumento = TipoDocumento.OTROS;
                break;
            default:
                throw new IllegalArgumentException("Tipo de documento no válido");
        }

        System.out.print("Número de documento: ");
        String numDocumento = scanner.next();
        scanner.nextLine();

        try {
            controlador.agregarCliente(idCliente, nombre, apellido, direccion, telefono, email, codigoPostal, tipoDocumento, numDocumento);
            System.out.println("Cliente agregado correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    //method para listar los clientes.
    public void listarClientes() {

        ArrayList<Cliente> clientes =
                controlador.listarClientes();

        if (clientes.isEmpty()) {

            System.out.println(
                    "\nNo existen clientes en el sistema."
            );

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
            System.out.println("Numero Documento: " + cliente.getNumeroDocumento());
            System.out.println(" ");
        }
    }
    // Método para buscar un cliente por su ID
    public void buscarClientePorId() {
        System.out.print("Introduce el ID del cliente: ");
        int idCliente = Integer.parseInt(scanner.next());

        Cliente cliente = controlador.buscarClientePorId(idCliente);

        if (cliente == null) {
            System.out.println("No existe ningún cliente con ese ID.");
        } else {
            System.out.println("Cliente encontrado:");
            System.out.println("ID: " + cliente.getIdCliente());
            System.out.println("Nombre: " + cliente.getNombre());
            System.out.println("Apellido: " + cliente.getApellido());
            System.out.println("Dirección: " + cliente.getDireccion());
            System.out.println("Teléfono: " + cliente.getTelefono());
            System.out.println("Email: " + cliente.getEmail());
            System.out.println("Código Postal: " + cliente.getCodigoPostal());
            System.out.println("Tipo Documento: " + cliente.getTipoDocumento());
            System.out.println("Número Documento: " + cliente.getNumeroDocumento());
        }
    }
    // method para modificar los datos de un cliente.
    public void modificarCliente() {

        System.out.print("Introduce el ID del cliente que deseas modificar: ");
        int idCliente = Integer.parseInt(scanner.nextLine());

        Cliente cliente = controlador.buscarClientePorId(idCliente);

        if (cliente == null) {
            System.out.println("No existe ningún cliente con ese ID.");
            return;
        }

        System.out.println("Introduce los nuevos datos del cliente:");

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Apellido: ");
        String apellido = scanner.nextLine();

        System.out.print("Dirección: ");
        String direccion = scanner.nextLine();

        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Código Postal: ");
        String codigoPostal = scanner.nextLine();

        System.out.println("Tipo de documento:");
        System.out.println("1. DNI");
        System.out.println("2. PASAPORTE");
        System.out.println("3. NIE");
        System.out.println("0. OTROS");
        System.out.print("Opción: ");

        int opcion = Integer.parseInt(scanner.nextLine());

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
            case 0:
                tipoDocumento = TipoDocumento.OTROS;
                break;
            default:
                System.out.println("Tipo de documento no válido.");
                return;
        }

        System.out.print("Número de documento: ");
        String numeroDocumento = scanner.nextLine();

        try {
            controlador.modificarCliente(idCliente, nombre, apellido,
                    direccion, telefono, email, codigoPostal,
                    tipoDocumento, numeroDocumento);

            System.out.println("Cliente modificado correctamente.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    // method para eliminar un cliente por su ID.
    public void eliminarCliente() {

        System.out.print("Introduce el ID del cliente que deseas eliminar: ");
        int idCliente = Integer.parseInt(scanner.nextLine());

        try {
            controlador.eliminarCliente(idCliente);
            System.out.println("Cliente eliminado correctamente.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
