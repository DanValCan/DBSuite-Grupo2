package dbsuite.vista;

import dbsuite.controlador.Controlador;

import java.util.Scanner;

public class VistaMenu {

    private final Controlador controlador;
    private final Scanner scanner;

    public VistaMenu() {
        this.controlador = new Controlador();
        this.scanner = new Scanner(System.in);
    }

    public void menuPrincipal(){

        int opcion;

        do{
            System.out.println();
            System.out.println("Menú Principal: ");
            System.out.println("__________________________________");
            System.out.println("1. Gestión de hoteles");
            System.out.println("2. Gestión de habitaciones");
            System.out.println("3. Gestión de Clientes");
            System.out.println("4. Gestión de Reservas");
            System.out.println("5. Salir");
            System.out.println("__________________________________");
            System.out.print("Opción: ");
            opcion = Integer.parseInt(scanner.next());

            switch (opcion) {
                case 1:
                    System.out.println();
                    gestionHoteles();
                    break;
                case 2:
                    System.out.println();
                    gestionHabitaciones();
                    break;
                case 3:
                    System.out.println();
                    gestionClientes();
                    break;
                case 4:
                    System.out.println();
                    gestionReservas();
                    break;
                case 5:
                    System.out.println();
                    System.out.println("¡¡HASTA PRONTO!!");
                    System.out.println();
                    break;
                default:
                    throw new IllegalArgumentException("Opción no válida");
            }

        }while(opcion != 5);
    }

    public void gestionHoteles(){

        int opcion;
        VistaHoteles vistaHoteles = new VistaHoteles(controlador);

        do{
            System.out.println();
            System.out.println("Gestión Hoteles");
            System.out.println("__________________________________");
            System.out.println("1. Agregar un hotel");
            System.out.println("2. Listar hoteles");
            System.out.println("3. Buscar hotel por ID");
            System.out.println("4. Modificar hotel");
            System.out.println("5. Eliminar hotel");
            System.out.println("6. Volver al menú principal");

            System.out.println("__________________________________");
            System.out.print("Opción: ");
            opcion = Integer.parseInt(scanner.next());

            switch (opcion) {
                case 1:
                    try {
                        vistaHoteles.agregarHotel();
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    vistaHoteles.listarHoteles();
                    break;
                case 3:
                    vistaHoteles.buscarHotelPorId();
                    break;
                case 4:
                    vistaHoteles.modificarHotel();
                    break;
                case 5:
                    vistaHoteles.eliminarHotel();
                    break;
                case 6:
                    break;
                default:
                    throw new IllegalArgumentException("Opción no válida");

            }

        }while(opcion != 6);

    }

    public void gestionClientes() {
        int opcion;
        VistaClientes vistaClientes = new VistaClientes(controlador);

        do {
            System.out.println();
            System.out.println("Gestión de Clientes");
            System.out.println("__________________________________");
            System.out.println("1. Agregar un cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Buscar cliente por ID");
            System.out.println("4. Modificar cliente");
            System.out.println("5. Eliminar cliente");
            System.out.println("6. Volver al menú principal");
            System.out.println("__________________________________");
            System.out.print("Opción: ");

            opcion = Integer.parseInt(scanner.next());

            switch (opcion) {
                case 1:
                    vistaClientes.agregarCliente();
                    break;
                case 2:
                    vistaClientes.listarClientes();
                    break;
                case 3:
                    vistaClientes.buscarClientePorId();
                    break;
                case 4:
                    vistaClientes.modificarCliente();
                    break;
                case 5:
                    vistaClientes.eliminarCliente();
                    break;
                case 6:
                    break;
                default:
                    System.out.println("Opción no válida");
            }

        } while (opcion != 6);
    }

    public void gestionHabitaciones() {

        VistaHabitaciones vistaHabitaciones = new VistaHabitaciones(controlador);
        int opcion;

        do {
            System.out.println();
            System.out.println("Gestión de habitaciones:");
            System.out.println("------------------------------");
            System.out.println("1. Agregar habitación");
            System.out.println("2. Listar habitaciones");
            System.out.println("3. Buscar habitación por ID");
            System.out.println("4. Modificar habitación");
            System.out.println("5. Eliminar habitación");
            System.out.println("6. Volver al menú principal");
            System.out.println("------------------------------");
            System.out.print("Opción: ");

            opcion = Integer.parseInt(scanner.next());
            switch (opcion) {
                case 1:
                    vistaHabitaciones.agregarHabitacion();
                    break;

                case 2:
                    vistaHabitaciones.listarHabitaciones();
                    break;

                case 3:
                    vistaHabitaciones.buscarHabitacionPorId();
                    break;

                case 4:
                    vistaHabitaciones.modificarHabitacion();
                    break;

                case 5:
                    vistaHabitaciones.eliminarHabitacion();
                    break;

                case 6:
                    break;

                default:
                    System.out.println("Opción no válida");
            }

        } while (opcion != 6);
    }
    public void gestionReservas() {

        VistaReserva vistaReserva = new VistaReserva(controlador);
        int opcion;

        do {
            System.out.println();
            System.out.println("Gestión de reservas:");
            System.out.println("------------------------------");
            System.out.println("1. Agregar reserva");
            System.out.println("2. Listar reservas");
            System.out.println("3. Buscar reserva por ID");
            System.out.println("4. Cancelar reserva");
            System.out.println("5. Volver al menú principal");
            System.out.println("------------------------------");
            System.out.print("Opción: ");

            opcion = Integer.parseInt(scanner.next());

            switch (opcion) {
                case 1:
                    try {
                        vistaReserva.agregarReserva();
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    vistaReserva.listarReservas();
                    break;

                case 3:
                    vistaReserva.buscarReservaPorId();
                    break;

                case 4:
                    try {
                        vistaReserva.cancelarReserva();
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                default:
                    System.out.println("Opción no válida");
            }

        } while (opcion != 5);
    }
}
