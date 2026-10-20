package dbsuite.vista;

import dbsuite.modelo.Reserva;
import dbsuite.modelo.EstadoReserva;
import dbsuite.controlador.Controlador;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class VistaReserva {

    //Declaración Variables.
    private Controlador controlador;
    private Scanner scanner;

    //Constructor.
    public VistaReserva(Controlador controlador) {
        this.controlador = controlador;
        this.scanner = new Scanner(System.in);
    }

    public void agregarReserva(){

        EstadoReserva estadoReserva;
        String fecha;
        LocalDate fechaEntrada;
        LocalDate fechaSalida;
        DateTimeFormatter formato  = DateTimeFormatter.ofPattern("dd-MM-yyyy"); //Formato fecha española

        System.out.printf("IdReserva: ");
        int idReserva = Integer.parseInt(scanner.next());
        System.out.print("ID del cliente: ");
        int idCliente = Integer.parseInt(scanner.next());
        System.out.print("ID del hotel: ");
        int idHotel = Integer.parseInt(scanner.next());
        System.out.print("ID de la habitación: ");
        int idHabitacion = Integer.parseInt(scanner.next());
        System.out.printf("Fecha de entrada: ");
        fecha = scanner.next();
        fechaEntrada = LocalDate.parse(fecha, formato);
        System.out.printf("Fecha de salida: ");
        fecha = scanner.next();
        fechaSalida = LocalDate.parse(fecha, formato);
        System.out.printf("Número de personas: ");
        int numeroPersonas = Integer.parseInt(scanner.next());
        System.out.printf("Importe total:");
        double importeTotal = Double.parseDouble(scanner.next());
        System.out.printf("Estado reserva: ");
        System.out.println("--------------");
        System.out.println("1. CONFIRMADA");
        System.out.println("2. CANCELADA");
        System.out.println("3. PENDIENTE");
        System.out.printf("Opción: ");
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
                throw new IllegalArgumentException("Estado reserva no válido");
        }

        controlador.agregarReserva(
                idReserva, idCliente, idHotel, idHabitacion,
                fechaEntrada, fechaSalida, numeroPersonas,
                importeTotal, estadoReserva);
        System.out.println("Reserva agregada correctamente.");

    }

    //method para listar las reservas.
    public void listarReservas() {

        ArrayList<Reserva> reservas =
                controlador.listarReservas();

        if (reservas.isEmpty()) {

            System.out.println(
                    "\nNo existen reservas en el sistema."
            );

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
