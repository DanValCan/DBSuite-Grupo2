package dbsuite.vista;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.EntidadNoEncontradaException;
import dbsuite.modelo.EstadoReserva;
import dbsuite.modelo.Habitacion;
import dbsuite.modelo.Reserva;
import dbsuite.modelo.ReservaDuplicadaException;
import dbsuite.modelo.ReservaInvalidaException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.List;

public class VistaReserva {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private final Controlador controlador;

    public VistaReserva(Controlador controlador) {
        this.controlador = controlador;
    }

    public void agregarReserva() {

        System.out.println();
        int idReserva = Entrada.leerEnteroPositivo("IdReserva: ");
        while (controlador.existeReserva(idReserva)) {
            System.out.println("Error: ya existe una reserva con el ID " + idReserva);
            idReserva = Entrada.leerEnteroPositivo("IdReserva: ");
        }

        int idCliente = Entrada.leerEnteroPositivo("IdCliente: ");
        while (!controlador.existeCliente(idCliente)) {
            System.out.println("Error: no existe un cliente con el ID " + idCliente);
            idCliente = Entrada.leerEnteroPositivo("IdCliente: ");
        }

        int idHotel = Entrada.leerEnteroPositivo("IdHotel: ");
        while (!controlador.existeHotel(idHotel)) {
            System.out.println("Error: no existe un hotel con el ID " + idHotel);
            idHotel = Entrada.leerEnteroPositivo("IdHotel: ");
        }
        List<Integer> idsHabitaciones = Entrada.leerListaEnteros("IDs de habitaciones (separados por comas): ");
        LocalDate fechaEntrada = Entrada.leerFecha("Fecha de entrada (dd-MM-yyyy): ");
        LocalDate fechaSalida = Entrada.leerFecha("Fecha de salida (dd-MM-yyyy): ");
        int numeroPersonas = Entrada.leerEnteroPositivo("Número de personas: ");

        System.out.println("Estado reserva");
        System.out.println("--------------");
        System.out.println("1. CONFIRMADA");
        System.out.println("2. CANCELADA");
        System.out.println("3. PENDIENTE");
        int opcion = Entrada.leerEnteroEnRango("Opción: ", 1, 3);

        EstadoReserva estado;
        switch (opcion) {
            case 1:
                estado = EstadoReserva.CONFIRMADA;
                break;
            case 2:
                estado = EstadoReserva.CANCELADA;
                break;
            default:
                estado = EstadoReserva.PENDIENTE;
        }

        try {
            double importe = controlador.agregarReserva(idReserva, idCliente, idHotel, idsHabitaciones, fechaEntrada, fechaSalida, numeroPersonas, estado);
            System.out.println("Reserva añadida correctamente. Importe total: " + importe);
        } catch (ReservaDuplicadaException | EntidadNoEncontradaException | ReservaInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void listarReservas() {

        Collection<Reserva> reservas = controlador.listarReservas();

        if (reservas.isEmpty()) {
            System.out.println("\nNo existen reservas en el sistema.");
            return;
        }

        System.out.println();
        System.out.println("Listado de Reservas");
        System.out.println("-------------------");

        for (Reserva reserva : reservas) {
            System.out.println("Id: " + reserva.getIdReserva());
            System.out.println("Cliente: " + reserva.getCliente().getNombre() + " " + reserva.getCliente().getApellido());
            System.out.println("Hotel: " + reserva.getHotel().getNombre());

            StringBuilder habitaciones = new StringBuilder();
            for (Habitacion habitacion : reserva.getHabitaciones()) {
                if (habitaciones.length() > 0) {
                    habitaciones.append(", ");
                }
                habitaciones.append(habitacion.getIdHabitacion());
            }
            System.out.println("Habitaciones: " + habitaciones);

            System.out.println("Fecha de entrada: " + reserva.getFechaEntrada().format(FORMATO_FECHA));
            System.out.println("Fecha de salida: " + reserva.getFechaSalida().format(FORMATO_FECHA));
            System.out.println("Número de personas: " + reserva.getNumeroPersonas());
            System.out.println("Importe total: " + reserva.getImporteTotal());
            System.out.println("Estado reserva: " + reserva.getEstado());
            System.out.println(" ");
        }
    }
}