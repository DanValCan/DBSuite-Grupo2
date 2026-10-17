package dbsuite.vista;

import dbsuite.modelo.Reserva;
import dbsuite.modelo.EstadoReserva;
import dbsuite.controlador.ControladorReservas;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class VistaReserva {

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private ControladorReservas controladorReservas;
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
    public Scanner getScanner() {
        return scanner;
    }

//--SETTERS------------------------------------------------------------------------------------------------------------
    public void setControladorReservas(ControladorReservas controladorReservas) {
        this.controladorReservas = controladorReservas;
    }
    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }

//--MÉTODOS------------------------------------------------------------------------------------------------------------
    public void agregarReserva(){

        EstadoReserva estadoReserva = null;
        String fecha;
        LocalDate fechaEntrada;
        LocalDate fechaSalida;
        DateTimeFormatter formato  = DateTimeFormatter.ofPattern("dd-MM-yyyy"); //Formato fecha española

        System.out.printf("         IdReserva: ");
        int idReserva = Integer.parseInt(scanner.nextLine());
        System.out.printf("         Fecha de entrada: ");
        fecha = scanner.next();
        fechaEntrada = LocalDate.parse(fecha, formato);
        System.out.printf("         Fecha de salida: ");
        fecha = scanner.next();
        fechaSalida = LocalDate.parse(fecha, formato);
        System.out.printf("         Número de personas: ");
        int numeroPersonas = Integer.parseInt(scanner.next());
        System.out.printf("         Importe total:");
        double importeTotal = Double.parseDouble(scanner.next());
        System.out.println("         Estado reserva: ");
        System.out.println("         --------------");
        System.out.println("         1. CONFIRMADA");
        System.out.println("         2. CANCELADA");
        System.out.println("         3. PENDIENTE");
        System.out.printf("          #  Opción: ");
        int opcion = Integer.parseInt(scanner.next());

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
        }

        controladorReservas.agregarReserva(idReserva, fechaEntrada, fechaSalida, numeroPersonas, importeTotal, estadoReserva);

    }
    public void listarReservas() {

        ArrayList<Reserva> reservas = controladorReservas.listarReservas();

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
            //Imprime la fechaEntrada y fechaSalida en formato local (Española).
            System.out.println("Fecha de entrada: " + reserva.getFechaEntrada().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
            System.out.println("Fecha de salida: " + reserva.getFechaSalida().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
            System.out.println("Número de personas: " + reserva.getNumeroPersonas());
            System.out.println("Importe total: " + reserva.getImporteTotal());
            System.out.println("Estado reserva: " + reserva.getEstado());
            System.out.println(" ");
        }
    }

}
