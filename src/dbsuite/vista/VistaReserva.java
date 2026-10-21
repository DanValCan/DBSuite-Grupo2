package dbsuite.vista;

import dbsuite.modelo.Reserva;
import dbsuite.modelo.EstadoReserva;
import dbsuite.controlador.Controlador;
import dbsuite.modelo.Habitacion;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class VistaReserva {

    //Declaración Variables.
    private final Controlador controlador;
    private final Scanner scanner;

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

        System.out.print("IdReserva: ");
        int idReserva = Integer.parseInt(scanner.next());
        System.out.print("ID del cliente: ");
        int idCliente = Integer.parseInt(scanner.next());
        System.out.print("ID del hotel: ");
        int idHotel = Integer.parseInt(scanner.next());
        System.out.print("ID de la habitación: ");
        int idHabitacion = Integer.parseInt(scanner.next());
        System.out.print("Fecha de entrada: ");
        fecha = scanner.next();
        fechaEntrada = LocalDate.parse(fecha, formato);
        System.out.print("Fecha de salida: ");
        fecha = scanner.next();
        fechaSalida = LocalDate.parse(fecha, formato);
        System.out.print("Número de personas: ");
        int numeroPersonas = Integer.parseInt(scanner.next());
        System.out.print("Estado reserva: ");
        System.out.println("--------------");
        System.out.println("1. CONFIRMADA");
        System.out.println("2. CANCELADA");
        System.out.println("3. PENDIENTE");
        System.out.print("Opción: ");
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
                estadoReserva);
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
            mostrarReserva(reserva);
        }
    }

    // method para buscar una reserva por su ID.
    public void buscarReservaPorId() {

        System.out.print("Introduce el ID de la reserva: ");
        int idReserva = Integer.parseInt(scanner.next());

        Reserva reserva = controlador.buscarReservaPorId(idReserva);

        if (reserva == null) {
            System.out.println("No existe ninguna reserva con ese ID.");
            return;
        }

        System.out.println("\nReserva encontrada correctamente.");
        mostrarReserva(reserva);
    }

    // method para cancelar una reserva por su ID.
    public void cancelarReserva() {

        System.out.print("Introduce el ID de la reserva que deseas cancelar: ");
        int idReserva = Integer.parseInt(scanner.next());

        controlador.cancelarReserva(idReserva);

        System.out.println("Reserva cancelada correctamente.");
    }

    // method para mostrar la información de una reserva.
    public void mostrarReserva(Reserva reserva) {

        System.out.println("\n========== DATOS DE LA RESERVA ==========");

        System.out.println("ID de reserva: " + reserva.getIdReserva());
        System.out.println("ID del cliente: " + reserva.getCliente().getIdCliente());
        System.out.println("ID del hotel: " + reserva.getHotel().getIdHotel());

        System.out.println("\nHabitaciones:");

        for (Habitacion habitacion : reserva.getHabitaciones()) {
            System.out.println("Número: " + habitacion.getNumeroHabitacion());
            System.out.println("Tipo: " + habitacion.getClass().getSimpleName());
            System.out.println("Capacidad: " + habitacion.getCapacidad());
            System.out.println("Precio por noche: " + habitacion.getPrecioPorNoche() + " €");
        }

        System.out.println("\nFecha de entrada: " + reserva.getFechaEntrada().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println("Fecha de salida: " + reserva.getFechaSalida().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println("Número de personas: " + reserva.getNumeroPersonas());
        System.out.println("Importe total: " + reserva.getImporteTotal() + " €");
        System.out.println("Estado: " + reserva.getEstado());

        System.out.println("==========================================");
    }


}
