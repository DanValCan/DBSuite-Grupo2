package dbsuite.vista;

import dbsuite.controlador.Controlador;

import java.util.Scanner;

public class VistaMenu {

    private Controlador controlador;
    private Scanner scanner;

    public VistaMenu() {
        this.controlador = new Controlador();
        this.scanner = new Scanner(System.in);
    }

    public void menuPrincipal(){

        int opcion;

        do{
            System.out.println();
            System.out.println("         Menú Principal ");
            System.out.println("_____________________________________");
            System.out.println("|    1. Gestión de hoteles          |");
            System.out.println("|    2. Gestión de clientes         |");
            System.out.println("|    3. Gestión de habitaciones     |");
            System.out.println("|    4. Gestión de Reservas         |");
            System.out.println("|    5. Salir                       |");
            System.out.println("-------------------------------------");
            System.out.printf ("     #  Opción: ");
            opcion = Integer.parseInt(scanner.next());

            switch (opcion) {
                case 1:
                    gestionHoteles();
                    break;
                case 2:
                    gestionClientes();
                    break;
                case 3:
                    System.out.println();
                    System.out.println("¡¡Gestionamos los habitaciones!!");
                    System.out.println();
                    break;
                case 4:
                    System.out.println();
                    System.out.println("¡¡Gestionamos los reservas!!");
                    System.out.println();
                    break;
                case 5:
                    System.out.println();
                    System.out.println("         ¡¡HASTA PRONTO!!    ");
                    break;
                default:
                    System.out.println();
                    System.out.println("        ¡¡OPCIÓN NO VÁLIDA!!    ");
            }

        }while(opcion != 5);
    }

    public void gestionHoteles(){

        int opcion;
        VistaHoteles vistaHoteles = new VistaHoteles(controlador);

        do{
            System.out.println();
            System.out.println("         Gestión Hoteles ");
            System.out.println("_____________________________________");
            System.out.println("|    1. Agregar hotel               |");
            System.out.println("|    2. Listar hoteles              |");
            System.out.println("|    3. Salir                       |");
            System.out.println("-------------------------------------");
            System.out.printf ("     #  Opción: ");
            opcion = Integer.parseInt(scanner.next());

            switch (opcion) {
                case 1:
                    vistaHoteles.agregarHotel();
                    break;
                case 2:
                    vistaHoteles.listarHoteles();
                    break;
                case 3:
                    System.out.println();
                    System.out.println("            ¡¡ADIOS!!   ");
                    break;
                default:
                    System.out.println();
                    System.out.println("        ¡¡OPCIÓN NO VÁLIDA!!    ");
            }

        }while(opcion != 3);

    }

    public void gestionClientes(){

        int opcion;
        VistaClientes vistaClientes = new VistaClientes(controlador);

        do{
            System.out.println();
            System.out.println("         Gestión Clientes ");
            System.out.println("_____________________________________");
            System.out.println("|    1. Agregar cliente             |");
            System.out.println("|    2. Listar clientes             |");
            System.out.println("|    3. Salir                       |");
            System.out.println("-------------------------------------");
            System.out.printf ("     #  Opción: ");
            opcion = Integer.parseInt(scanner.next());

            switch (opcion) {
                case 1:
                    vistaClientes.agregarCliente();
                    break;
                case 2:
                    vistaClientes.listarClientes();
                    break;
                case 3:
                    System.out.println();
                    System.out.println("            ¡¡ADIOS!!   ");
                    break;
                default:
                    System.out.println();
                    System.out.println("        ¡¡OPCIÓN NO VÁLIDA!!    ");
            }

        }while(opcion != 3);

    }
}
