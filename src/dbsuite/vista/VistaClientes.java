package dbsuite.vista;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.TipoDocumento;
import dbsuite.controlador.ControladorClientes;

import java.util.ArrayList;
import java.util.Scanner;

public class VistaClientes {

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private ControladorClientes controladorClientes;
    private Scanner scanner;

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public VistaClientes(ControladorClientes controladorClientes) {
        this.controladorClientes = controladorClientes;
        this.scanner = new Scanner(System.in);
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public ControladorClientes getControladorClientes() {
        return controladorClientes;
    }
    public Scanner getScanner() {
        return scanner;
    }

//--SETTERS------------------------------------------------------------------------------------------------------------
    public void setControladorClientes(ControladorClientes controladorClientes) {
        this.controladorClientes = controladorClientes;
    }
    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }

//--MÉTODOS------------------------------------------------------------------------------------------------------------
    public void agregarCliente() {

        TipoDocumento tipoDocumento = null;

        System.out.println();
        System.out.println("         Agregar cliente ");
        System.out.println("        -----------------");
        System.out.printf("         > IdCliente:");
        int idCliente = Integer.parseInt(scanner.next());
        scanner.nextLine();
        System.out.printf("         > Nombre:");
        String nombre = scanner.nextLine();
        System.out.printf("         > Apellido:");
        String apellido = scanner.nextLine();
        System.out.printf("         > Dirección:");
        String direccion = scanner.nextLine();
        System.out.printf("         > Teléfono:");
        String telefono = scanner.next();
        scanner.nextLine();
        System.out.printf("         > Email:");
        String email = scanner.next();
        scanner.nextLine();
        System.out.printf("         > Código Postal:");
        String codigoPostal = scanner.next();
        scanner.nextLine();
        System.out.println("          Tipo Documento");
        System.out.println("          --------------");
        System.out.println("            1. DNI");
        System.out.println("            2. PASAPORTE");
        System.out.println("            3. NIE");
        System.out.println("            0. OTROS");
        System.out.println();
        System.out.printf("             #  Opción: ");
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
            default:
                System.out.println();
                System.out.println("    ***************************");
                System.out.println("    *     Tipo de documento   *");
                System.out.println("    *         no válido       *");
                System.out.println("    ***************************");
        }

        System.out.printf("         > Número de documento:");
        String numDocumento = scanner.next();
        scanner.nextLine();

        controladorClientes.agregarCliente(idCliente, nombre, apellido, direccion, telefono, email, codigoPostal, tipoDocumento, numDocumento);

    }
    public void listarClientes() {

        ArrayList<Cliente> clientes =
                controladorClientes.listarClientes();

        if (clientes.isEmpty()) {

            System.out.println();
            System.out.println("    *****************************");
            System.out.println("    *         No existen        *");
            System.out.println("    *   clientes en el sistema  *");
            System.out.println("    *****************************");

            return;
        }

        System.out.println();
        System.out.println("        Listado de Clientes ");
        System.out.println("       ----------------------");

        for (Cliente cliente : clientes) {

            System.out.println("        + IdCliente: " + cliente.getIdCliente());
            System.out.println("        + Nombre: " + cliente.getNombre());
            System.out.println("        + Apellido: " + cliente.getApellido());
            System.out.println("        + Teléfono: " + cliente.getTelefono());
            System.out.println("        + Email: " + cliente.getEmail());
            System.out.println("        + Código Postal: " + cliente.getCodigoPostal());
            System.out.println("        + Tipo Documento: " + cliente.getTipoDocumento());
            System.out.println("        + Numero Documento: " + cliente.getNumeroDocumento());
            System.out.println();
        }
    }
    public void buscarClientePorNombreApellido() {

        System.out.println();
        System.out.println("        Buscar cliente por nombre o apellido    ");
        System.out.println(" ______________________________________________ ");
        System.out.println("|        1. Nombre del cliente                 |");
        System.out.println("|        2. Apellido del cliente               |");
        System.out.println("|        3. Salir                              |");
        System.out.println(" ______________________________________________ ");
        System.out.print("        #  Opción: ");
        int opcion = Integer.parseInt(scanner.nextLine());

        switch(opcion){
            case 1:
                System.out.println();
                System.out.print("      Nombre del cliente: ");
                String nombre = scanner.nextLine();

                ArrayList<Cliente> clienteNombre = controladorClientes.buscarClientePorNombreApellido(nombre);

                mostrarResultados(clienteNombre);

                break;
            case 2:
                System.out.println();
                System.out.print("      Apellido del cliente: ");
                String apellido = scanner.nextLine();

                ArrayList<Cliente> clientesApellido = controladorClientes.buscarClientePorNombreApellido(apellido);

                mostrarResultados(clientesApellido);

                break;
            case 3:

                return;

            default:

                System.out.println();
                System.out.println("        ¡¡OPCIÓN NO VÁLIDA!!    ");
        }

    }
    private void mostrarResultados(ArrayList<Cliente> clientes) {

        if (clientes.isEmpty()) {

            System.out.println();
            System.out.println("        ¡¡CLIENTE NO ENCONTRADO!!    ");

        } else {

            System.out.println();
            System.out.println("          Clientes encontrados  ");
            System.out.println("         ---------------------- ");

            for (Cliente cliente : clientes) {

                System.out.println();
                System.out.println("        + IdCliente: " + cliente.getIdCliente());
                System.out.println("        + Nombre: " + cliente.getNombre());
                System.out.println("        + Apellido: " + cliente.getApellido());
                System.out.println("        + Teléfono: " + cliente.getTelefono());
                System.out.println("        + Email: " + cliente.getEmail());
                System.out.println("        + Código Postal: " + cliente.getCodigoPostal());
                System.out.println("        + Tipo Documento: " + cliente.getTipoDocumento());
                System.out.println("        + Numero Documento: " + cliente.getNumeroDocumento());
                System.out.println();
            }
        }
    }
    public void modificarCliente(int idReserva) {}
    public void eliminarCliente(int idCliente) {}
    public void mostrarReservasCliente(int idCliente) {}
}
