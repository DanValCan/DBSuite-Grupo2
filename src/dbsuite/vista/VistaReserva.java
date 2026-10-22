package dbsuite.vista;

import dbsuite.modelo.Reserva;
import dbsuite.modelo.EstadoReserva;
import dbsuite.modelo.Habitacion;
import dbsuite.controlador.ControladorReservas;
import dbsuite.controlador.ControladorHabitaciones;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class VistaReserva {

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private ControladorReservas controladorReservas;
    private ControladorHabitaciones controladorHabitaciones;
    private Scanner scanner;

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public VistaReserva(ControladorReservas controladorReservas) {
        this.controladorReservas = controladorReservas;
        this.scanner = new Scanner(System.in);
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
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
    public void cancelarReserva() {

        System.out.println();
        System.out.println("        === CANCELAR RESERVA ===");
        System.out.println();
        System.out.print("       ID de la reserva: ");
        int idReserva = Integer.parseInt(scanner.nextLine());

        ArrayList<Reserva> resultado= controladorReservas.consultarReservaPorId(idReserva);

        if (resultado.isEmpty()) {

            System.out.println();
            System.out.println("        ¡¡RESERVA NO ENCONTRADA!!    ");
            return;

        }

        for (Reserva reserva : resultado) {

            System.out.println();
            System.out.println("        + IdCliente: " + reserva.getIdReserva());
            System.out.println("        + Fecha de entrada: " + reserva.getFechaEntrada().format(DateTimeFormatter.
                                          ofPattern("dd-MM-yyyy")));
            System.out.println("        + Fecha de salida: " + reserva.getFechaSalida().format(DateTimeFormatter.
                                          ofPattern("dd-MM-yyyy")));
            System.out.println("        + Número de personas: " + reserva.getNumeroPersonas());
            System.out.println("        + Estado reserva: " + reserva.getEstado());
            System.out.println();
        }

        System.out.print("          ¿Está seguro de cancelar la reserva? ");
        String opcion = scanner.nextLine();

        if (opcion.equals("S") || opcion.equals("s")) {

            for(Reserva reserva : resultado) {

                if (reserva.getIdReserva() == idReserva) {

                    reserva.setEstado(EstadoReserva.CANCELADA);
                    System.out.println();
                    System.out.println("        Reserva cancelada correctamente.");

                }

            }
        }
    }
    public void crearReserva(){

        EstadoReserva estadoReserva = null;
        String fecha;
        LocalDate fechaEntrada;
        LocalDate fechaSalida;
        DateTimeFormatter formato  = DateTimeFormatter.ofPattern("dd-MM-yyyy"); //Formato fecha española
        ArrayList<Habitacion> habitacionesReserva = new ArrayList<>();

        System.out.print("         IdReserva: ");
        int idReserva = Integer.parseInt(scanner.nextLine());

        System.out.print("         Fecha de entrada: ");
        fecha = scanner.nextLine();
        fechaEntrada = LocalDate.parse(fecha, formato);

        System.out.print("         Fecha de salida: ");
        fecha = scanner.nextLine();
        fechaSalida = LocalDate.parse(fecha, formato);

        System.out.print("         Número de personas: ");
        int numeroPersonas = Integer.parseInt(scanner.nextLine());

        System.out.println("         Estado reserva: ");
        System.out.println("         --------------");
        System.out.println("         1. CONFIRMADA");
        System.out.println("         2. CANCELADA");
        System.out.println("         3. PENDIENTE");
        System.out.print("          #  Opción: ");
        int opcion = Integer.parseInt(scanner.nextLine());

        switch (opcion) {
            case 1:
                estadoReserva = EstadoReserva.CONFIRMADA;
                break;
            case 2:
                estadoReserva = EstadoReserva.CANCELADA;
                break;
            case 3:
                estadoReserva = EstadoReserva.PENDIENTE;
                break;
            default:
                System.out.println();
                System.out.println("    ***************************");
                System.out.println("    *      Estado reserva     *");
                System.out.println("    *         no válido       *");
                System.out.println("    ***************************");
                return;
        }

        System.out.print("         Introduce el ID de la habitación a reservar: ");
        int idHabitacion = Integer.parseInt(scanner.nextLine());

        Habitacion habitacionElegida = controladorHabitaciones.buscarHabitacionPorId(idHabitacion);

        if (habitacionElegida != null) {

            habitacionesReserva.add(habitacionElegida);

        } else {

            System.out.println("    * No se encontró la habitación. La reserva se quedará sin habitaciones por ahora. *");

        }

        controladorReservas.crearReserva(idReserva, fechaEntrada, fechaSalida, numeroPersonas, estadoReserva, habitacionesReserva);

        System.out.println("    * Reserva añadida con éxito *");

    }
    public void consultarReserva() {

        ArrayList<Reserva> reservas = controladorReservas.consultarReserva();

        if (reservas.isEmpty()) {

            System.out.println();
            System.out.println("    *********************************");
            System.out.println("    *           No existen          *");
            System.out.println("    *     reservas en el sistema    *");
            System.out.println("    *********************************");

            return;
        }

        System.out.println();
        System.out.println("Listado de Reservas");
        System.out.println("-------------------");

        for (Reserva reserva : reservas) {

            System.out.println("Id: " + reserva.getIdReserva());
            System.out.println("Fecha de entrada: " + reserva.getFechaEntrada().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
            System.out.println("Fecha de salida: " + reserva.getFechaSalida().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
            System.out.println("Número de personas: " + reserva.getNumeroPersonas());
            System.out.println("Importe total: " + reserva.calcularImporteTotal() + " €");
            System.out.println("Estado reserva: " + reserva.getEstado());
            System.out.println();
            System.out.println(" ");
        }
    }
    public void modificarReserva() {

        System.out.println();
        System.out.println("        === MODIFICAR RESERVA ===");
        System.out.println();
        System.out.print("       ID de la reserva: ");
        int idReserva = Integer.parseInt(scanner.nextLine());

        ArrayList<Reserva> resultado= controladorReservas.consultarReservaPorId(idReserva);

        if (resultado.isEmpty()) {

            System.out.println();
            System.out.println("        ¡¡RESERVA NO ENCONTRADA!!    ");
            return;
        }

        for (Reserva reserva : resultado) {

            System.out.println();
            System.out.println("        + IdCliente: " + reserva.getIdReserva());
            System.out.println("        + Fecha de entrada: " + reserva.getFechaEntrada().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
            System.out.println("        + Fecha de salida: " + reserva.getFechaSalida().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
            System.out.println("        + Número de personas: " + reserva.getNumeroPersonas());
            System.out.println("        + Estado reserva: " + reserva.getEstado());
            System.out.println();
        }

        System.out.print("          Id la reserva a modificar: ");
        idReserva = Integer.parseInt(scanner.nextLine());

        for (Reserva reserva : resultado) {

            if (reserva.getIdReserva() == idReserva) {

                System.out.println();
                System.out.println("            Tipo de dato a modificar            ");
                System.out.println(" ______________________________________________ ");
                System.out.println("|        1. Modificar fecha de entrada         |");
                System.out.println("|        2. Modificar fecha de salida          |");
                System.out.println("|        3. Modificar número de personas       |");
                System.out.println("|        4. Modificar estado reserva           |");
                System.out.println("|        5. Salir                              |");
                System.out.println(" ______________________________________________ ");
                System.out.println();
                System.out.print("           #  Opción: ");
                int opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion){
                    case 1:
                        System.out.print("      Nuevo Fecha de entrada: ");
                        reserva.setFechaEntrada(LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("dd-MM-yyyy")));
                        break;
                    case 2:
                        System.out.print("      Nuevo Fecha de salida: ");
                        reserva.setFechaSalida(LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("dd-MM-yyyy")));
                        break;
                    case 3:
                        System.out.print("      Nuevo número de personas: ");
                        reserva.setNumeroPersonas(Integer.parseInt(scanner.nextLine()));
                        break;
                    case 4:
                        System.out.print("      Nuevo estado reserva (1-Confirmada, 2-Cancelada, 3-Pendiente): ");
                        int estadoReserva = Integer.parseInt(scanner.nextLine());

                        if(estadoReserva == 1){
                            reserva.setEstado(EstadoReserva.CONFIRMADA);
                        }else if(estadoReserva == 2){
                            reserva.setEstado(EstadoReserva.CANCELADA);
                        }else if(estadoReserva == 3){
                            reserva.setEstado(EstadoReserva.PENDIENTE);
                        }else{
                            System.out.println();
                            System.out.println("        ¡¡OPCIÓN NO VÁLIDA!!    ");
                            return;
                        }
                        break;
                    case 5:

                        System.out.println();
                        System.out.println("        ¡¡ADIOS!!    ");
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


}
