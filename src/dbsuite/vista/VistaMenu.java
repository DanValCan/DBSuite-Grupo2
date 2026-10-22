package dbsuite.vista;

import dbsuite.controlador.Controlador;

public class VistaMenu {

    private final Controlador controlador;

    public VistaMenu(Controlador controlador) {
        this.controlador = controlador;
    }

    public void menuPrincipal() {

        int opcion;

        do {
            System.out.println();
            System.out.println("Menú Principal: ");
            System.out.println("__________________________________");
            System.out.println("1. Gestión de hoteles");
            System.out.println("2. Gestión de habitaciones");
            System.out.println("3. Gestión de Clientes");
            System.out.println("4. Gestión de Reservas");
            System.out.println("5. Salir");
            System.out.println("__________________________________");
            opcion = Entrada.leerEnteroEnRango("Opción: ", 1, 5);

            switch (opcion) {
                case 1:
                    gestionHoteles();
                    break;
                case 2:
                    gestionHabitaciones();
                    break;
                case 3:
                    gestionClientes();
                    break;
                case 4:
                    gestionReservas();
                    break;
                default:
                    System.out.println();
                    System.out.println("¡¡HASTA PRONTO!!");
                    System.out.println();
            }

        } while (opcion != 5);
    }

    public void gestionHoteles() {

        int opcion;
        VistaHoteles vistaHoteles = new VistaHoteles(controlador);

        do {
            System.out.println();
            System.out.println("Gestión Hoteles");
            System.out.println("__________________________________");
            System.out.println("1. Agregar un hotel");
            System.out.println("2. Listar hoteles");
            System.out.println("3. Volver");
            System.out.println("__________________________________");
            opcion = Entrada.leerEnteroEnRango("Opción: ", 1, 3);

            switch (opcion) {
                case 1:
                    vistaHoteles.agregarHotel();
                    break;
                case 2:
                    vistaHoteles.listarHoteles();
                    break;
                default:
                    break;
            }

        } while (opcion != 3);
    }

    public void gestionHabitaciones() {

        int opcion;
        VistaHabitaciones vistaHabitaciones = new VistaHabitaciones(controlador);

        do {
            System.out.println();
            System.out.println("Gestión Habitaciones");
            System.out.println("__________________________________");
            System.out.println("1. Agregar una habitación");
            System.out.println("2. Listar habitaciones");
            System.out.println("3. Volver");
            System.out.println("__________________________________");
            opcion = Entrada.leerEnteroEnRango("Opción: ", 1, 3);

            switch (opcion) {
                case 1:
                    vistaHabitaciones.agregarHabitacion();
                    break;
                case 2:
                    vistaHabitaciones.listarHabitaciones();
                    break;
                default:
                    break;
            }

        } while (opcion != 3);
    }

    public void gestionClientes() {

        int opcion;
        VistaClientes vistaClientes = new VistaClientes(controlador);

        do {
            System.out.println();
            System.out.println("Gestión Clientes");
            System.out.println("__________________________________");
            System.out.println("1. Agregar un cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Volver");
            System.out.println("__________________________________");
            opcion = Entrada.leerEnteroEnRango("Opción: ", 1, 3);

            switch (opcion) {
                case 1:
                    vistaClientes.agregarCliente();
                    break;
                case 2:
                    vistaClientes.listarClientes();
                    break;
                default:
                    break;
            }

        } while (opcion != 3);
    }

    public void gestionReservas() {

        int opcion;
        VistaReserva vistaReserva = new VistaReserva(controlador);

        do {
            System.out.println();
            System.out.println("Gestión Reservas");
            System.out.println("__________________________________");
            System.out.println("1. Agregar una reserva");
            System.out.println("2. Listar reservas");
            System.out.println("3. Volver");
            System.out.println("__________________________________");
            opcion = Entrada.leerEnteroEnRango("Opción: ", 1, 3);

            switch (opcion) {
                case 1:
                    vistaReserva.agregarReserva();
                    break;
                case 2:
                    vistaReserva.listarReservas();
                    break;
                default:
                    break;
            }

        } while (opcion != 3);
    }
}