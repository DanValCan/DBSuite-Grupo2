package dbsuite.vista;

import dbsuite.controlador.ControladorClientes;
import dbsuite.controlador.ControladorHabitaciones;
import dbsuite.controlador.ControladorHoteles;
import dbsuite.controlador.ControladorReservas;

import java.util.Scanner;

public class VistaMenu {

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private ControladorHoteles controladorHoteles;
    private ControladorClientes controladorClientes;
    private ControladorReservas controladorReservas;
    private ControladorHabitaciones controladorHabitaciones;
    private Scanner scanner;

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public VistaMenu(ControladorClientes controladorClientes,ControladorHabitaciones controladorHabitaciones,ControladorHoteles controladorHoteles, ControladorReservas controladorReservas) {
        this.controladorHoteles = controladorHoteles;
        this.controladorClientes = controladorClientes;
        this.controladorHabitaciones = controladorHabitaciones;
        this.controladorReservas = controladorReservas;
        this.scanner = scanner = new Scanner(System.in);
    }

    //--GETTERS------------------------------------------------------------------------------------------------------------
    public ControladorHoteles getControladorHoteles() {
        return controladorHoteles;
    }
    public ControladorClientes getControladorClientes() {
        return controladorClientes;
    }
    public ControladorReservas getControladorReservas() {
        return controladorReservas;
    }
    public ControladorHabitaciones getControladorHabitaciones() {
        return controladorHabitaciones;
    }
    public Scanner getScanner() {
        return scanner;
    }

//--SETTERS------------------------------------------------------------------------------------------------------------
    public void setControladorHoteles(ControladorHoteles controladorHoteles) {
        this.controladorHoteles = controladorHoteles;
    }
    public void setControladorClientes(ControladorClientes controladorClientes) {
        this.controladorClientes = controladorClientes;
    }
    public void setControladorReservas(ControladorReservas controladorReservas) {
        this.controladorReservas = controladorReservas;
    }
    public void setControladorHabitaciones(ControladorHabitaciones controladorHabitaciones) {
        this.controladorHabitaciones = controladorHabitaciones;
    }
    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }

//--MÉTODOS------------------------------------------------------------------------------------------------------------
    public void menuPrincipal(){

        int opcion;

        do{
            System.out.println();
            System.out.println("         Menú Principal ");
            System.out.println("_____________________________________");
            System.out.println("|    1. Gestión de hoteles          |");
            System.out.println("|    2. Gestión de clientes         |");
            System.out.println("|    3. Gestión de reservas         |");
            System.out.println("|    4. Gestión de habitaciones     |");
            System.out.println("|    5. Salir                       |");
            System.out.println("-------------------------------------");
            System.out.print ("     #  Opción: ");
            opcion = Integer.parseInt(scanner.next());

            switch (opcion) {
                case 1:
                    gestionHoteles();
                    break;
                case 2:
                    gestionClientes();
                    break;
                case 3:
                    gestionReservas();
                    break;
                case 4:
                    gestionHabitaciones();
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
        VistaHoteles vistaHoteles = new VistaHoteles(controladorHoteles);

        do{
            System.out.println();
            System.out.println("         Gestión Hoteles ");
            System.out.println("_____________________________________");
            System.out.println("|    1. Agregar hotel               |");
            System.out.println("|    2. Listar hoteles              |");
            System.out.println("|    3. Buscar hoteles por ciudad   |");
            System.out.println("|    4. Salir                       |");
            System.out.println("-------------------------------------");
            System.out.print ("     #  Opción: ");
            opcion = Integer.parseInt(scanner.next());

            switch (opcion) {
                case 1:
                    vistaHoteles.agregarHotel();
                    break;
                case 2:
                    vistaHoteles.mostrarHoteles();
                    break;
                case 3:
                    vistaHoteles.buscarHotelesPorCiudad();
                    break;
                case 4:
                    System.out.println();
                    System.out.println("            ¡¡ADIOS!!   ");
                    break;
                default:
                    System.out.println();
                    System.out.println("        ¡¡OPCIÓN NO VÁLIDA!!    ");
            }

        }while(opcion != 4);

    }
    public void gestionClientes(){

        int opcion;
        VistaClientes vistaClientes = new VistaClientes(controladorClientes);

        do{
            System.out.println();
            System.out.println("                Gestión Clientes                 ");
            System.out.println("________________________________________________ ");
            System.out.println("|    1. Agregar cliente                         |");
            System.out.println("|    2. Listar clientes                         |");
            System.out.println("|    3. Buscar cliente por nombre o apellido    |");
            System.out.println("|    4. Modificar cliente                       |");
            System.out.println("|    5. Eliminar cliente                        |");
            System.out.println("|    6. Salir                                   |");
            System.out.println("-_______________________________________________ ");
            System.out.print ("     #  Opción: ");
            opcion = Integer.parseInt(scanner.next());

            switch (opcion) {
                case 1:
                    vistaClientes.agregarCliente();
                    break;
                case 2:
                    vistaClientes.listarClientes();
                    break;
                case 3:
                    vistaClientes.buscarClientePorNombreApellido();
                    break;
                case 4:
                    vistaClientes.modificarCliente();
                case 5:
                    vistaClientes.eliminarCliente();
                case 6:
                    System.out.println();
                    System.out.println("            ¡¡ADIOS!!   ");
                    return;
                default:
                    System.out.println();
                    System.out.println("        ¡¡OPCIÓN NO VÁLIDA!!    ");
            }

        }while(opcion != 3);

    }
    public void gestionReservas(){

        int opcion;
        VistaReserva vistaReserva = new VistaReserva(controladorReservas);

        do{
            System.out.println();
            System.out.println("         Gestión Reservas ");
            System.out.println("_____________________________________");
            System.out.println("|    1. Agregar reserva             |");
            System.out.println("|    2. Listar reservas             |");
            System.out.println("|    3. Modificar reserva           |");
            System.out.println("|    4. Cancelar reserva            |");
            System.out.println("|    5. Salir                       |");
            System.out.println("-------------------------------------");
            System.out.print ("     #  Opción: ");
            opcion = Integer.parseInt(scanner.next());

            switch (opcion) {
                case 1:
                    vistaReserva.crearReserva();
                    break;
                case 2:
                    vistaReserva.consultarReserva();
                    break;
                case 3:
                    vistaReserva.modificarReserva();
                case 4:
                    vistaReserva.cancelarReserva();
                    break;
                case 5:
                    System.out.println();
                    System.out.println("            ¡¡ADIOS!!   ");
                    return;
                default:
                    System.out.println();
                    System.out.println("        ¡¡OPCIÓN NO VÁLIDA!!    ");
            }

        }while(opcion != 3);

    }
    public void gestionHabitaciones(){

        int opcion;
        VistaHabitaciones vistaHabitaciones = new VistaHabitaciones(controladorHabitaciones);

        do{
            System.out.println();
            System.out.println("         Gestión Habitaciones ");
            System.out.println(" ________________________________________");
            System.out.println("|    1. Agregar habitación               |");
            System.out.println("|    2. Listar habitaciones              |");
            System.out.println("|    3. Buscar disponibilidad por fechas |");
            System.out.println("|    4. Salir                            |");
            System.out.println(" ----------------------------------------");
            System.out.print ("     #  Opción: ");
            opcion = Integer.parseInt(scanner.next());

            switch (opcion) {
                case 1:
                    vistaHabitaciones.agregarHabitacion();
                    break;
                case 2:
                    vistaHabitaciones.listarHabitaciones();
                    break;
                case 3:
                    vistaHabitaciones.buscarDisponibilidadPorFechas();
                    break;
                case 4:
                    System.out.println();
                    System.out.println("            ¡¡ADIOS!!   ");
                    break;
                default:
                    System.out.println();
                    System.out.println("        ¡¡OPCIÓN NO VÁLIDA!!    ");
            }

        }while(opcion != 4);

    }
}
