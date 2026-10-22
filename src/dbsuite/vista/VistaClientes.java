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

//--MÉTODOS PRINCIPALES------------------------------------------------------------------------------------------------
    public void listarClientes() {

        ArrayList<Cliente> clientes = controladorClientes.listarClientes();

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
    public void agregarCliente() {

        TipoDocumento tipoDocumento = null;

        System.out.println();
        System.out.println("         Agregar cliente ");
        System.out.println("        -----------------");
        System.out.print("         > IdCliente:");
        int idCliente = Integer.parseInt(scanner.next());
        scanner.nextLine();
        System.out.print("         > Nombre:");
        String nombre = scanner.nextLine();
        System.out.print("         > Apellido:");
        String apellido = scanner.nextLine();
        System.out.print("         > Dirección:");
        String direccion = scanner.nextLine();
        System.out.print("         > Teléfono:");
        String telefono = scanner.next();
        scanner.nextLine();
        System.out.print("         > Email:");
        String email = scanner.next();
        scanner.nextLine();
        System.out.print("         > Código Postal:");
        String codigoPostal = scanner.next();
        scanner.nextLine();
        System.out.println("          Tipo Documento");
        System.out.println("          --------------");
        System.out.println("            1. DNI");
        System.out.println("            2. PASAPORTE");
        System.out.println("            3. NIE");
        System.out.println("            0. OTROS");
        System.out.println();
        System.out.print("             #  Opción: ");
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

        System.out.print("         > Número de documento:");
        String numDocumento = scanner.next();
        scanner.nextLine();

        controladorClientes.agregarCliente(idCliente, nombre, apellido, telefono, email, codigoPostal, tipoDocumento, numDocumento);

    }
    public void modificarCliente() {

        System.out.println();
        System.out.println("        === MODIFICAR CLIENTE ===");
        System.out.println();
        System.out.print("       Nombre o apellido del cliente: ");
        String criterio = scanner.nextLine();

        ArrayList<Cliente> resultado= controladorClientes.buscarClientePorNombreApellido(criterio);

        if (resultado.isEmpty()) {

            System.out.println();
            System.out.println("        ¡¡CLIENTE NO ENCONTRADO!!    ");
            return;
        }

        for (Cliente cliente : resultado) {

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

        System.out.print("          Id del cliente a modificar: ");

        int idCliente1 = Integer.parseInt(scanner.nextLine());

        for (Cliente cliente : resultado) {

            if (cliente.getIdCliente() == idCliente1) {

                System.out.println();
                System.out.println("            Tipo de dato a modificar            ");
                System.out.println(" ______________________________________________ ");
                System.out.println("|        1. Modificar nombre                   |");
                System.out.println("|        2. Modificar Apellido                 |");
                System.out.println("|        3. Modificar Teléfono                 |");
                System.out.println("|        4. Modificar Email                    |");
                System.out.println("|        5. Modificar Código Postal            |");
                System.out.println("|        6. Salir                              |");
                System.out.println(" ______________________________________________ ");
                System.out.println();
                System.out.print("           #  Opción: ");
                int opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion){
                    case 1:
                        System.out.print("      Nuevo Nombre: ");
                        cliente.setNombre(scanner.nextLine());
                        break;
                    case 2:
                        System.out.print("  Nuevo Apellido: ");
                        cliente.setApellido(scanner.nextLine());
                        break;
                    case 3:
                        System.out.print("      Nuevo teléfono: ");
                        cliente.setTelefono(scanner.nextLine());
                        break;
                    case 4:
                        System.out.print("      Nuevo email: ");
                        cliente.setEmail(scanner.nextLine());
                        break;
                    case 5:
                        System.out.print("      Nuevo código de postal: ");
                        cliente.setCodigoPostal(scanner.nextLine());
                        break;
                    case 6:

                        return;

                    default:
                        System.out.println();
                        System.out.println("        ¡¡OPCIÓN NO VÁLIDA!!    ");
                }

                System.out.println();
                System.out.println("        ¡¡CLIENTE MODIFICADO CORRECTAMENTE!!    ");

                return;
            }
        }

        System.out.println();
        System.out.println("        ¡¡NO EXISTE UN CLIENTE CON ESE ID!!    ");
    }
    public void eliminarCliente() {

        System.out.println();
        System.out.println("        === ELIMINAR CLIENTE ===");
        System.out.println();
        System.out.print("       Nombre o apellido del cliente: ");
        String criterio = scanner.nextLine();

        ArrayList<Cliente> resultado= controladorClientes.buscarClientePorNombreApellido(criterio);

        if (resultado.isEmpty()) {

            System.out.println();
            System.out.println("        ¡¡CLIENTE NO ENCONTRADO!!    ");
            return;
        }

        for (Cliente cliente : resultado) {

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

        System.out.print("          Id del cliente a eliminar: ");

        int idCliente2 = Integer.parseInt(scanner.nextLine());

        System.out.print("          ¿Seguro que desea eliminarlo? (S/N): ");

        String respuesta = scanner.nextLine();

        if (respuesta.equalsIgnoreCase("S")) {

            boolean eliminado = controladorClientes.eliminarCliente(idCliente2);

            if (eliminado) {

                System.out.println();
                System.out.println("        ¡¡CLIENTE ELIMINADO CORRECTAMENTE!!    ");

            } else {

                System.out.println();
                System.out.println("        ¡¡NO SE ENCONTRÓ EL CLIENTE!!    ");

            }
        }

    }

//--MÉTODOS SECUNDARIOS------------------------------------------------------------------------------------------------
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
}
