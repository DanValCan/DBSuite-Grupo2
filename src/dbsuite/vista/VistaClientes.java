package dbsuite.vista;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.TipoDocumento;
import dbsuite.controlador.Controlador;

import java.util.ArrayList;
import java.util.Scanner;

public class VistaClientes {

    //Declaración Variables.
    private Controlador controlador;
    private Scanner scanner;

    //Constructor.
    public VistaClientes(Controlador controlador) {
        this.controlador = controlador;
        this.scanner = new Scanner(System.in);
    }

    //method para agregar un cliente.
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

        controlador.agregarCliente(idCliente, nombre, apellido, direccion, telefono, email, codigoPostal, tipoDocumento, numDocumento);

    }

    //method para listar los clientes.
    public void listarClientes() {

        ArrayList<Cliente> clientes =
                controlador.listarClientes();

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

        }
    }
}
