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
        this.controladorHabitaciones = controladorHabitaciones;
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
    public void agregarReserva(){

        EstadoReserva estadoReserva = null;
        String fecha;
        LocalDate fechaEntrada;
        LocalDate fechaSalida;
        DateTimeFormatter formato  = DateTimeFormatter.ofPattern("dd-MM-yyyy"); //Formato fecha española
        ArrayList<Habitacion> habitacionesReserva = new ArrayList<>();

        System.out.printf("         IdReserva: ");
        int idReserva = Integer.parseInt(scanner.nextLine());

        System.out.printf("         Fecha de entrada: ");
        fecha = scanner.nextLine();
        fechaEntrada = LocalDate.parse(fecha, formato);

        System.out.printf("         Fecha de salida: ");
        fecha = scanner.nextLine();
        fechaSalida = LocalDate.parse(fecha, formato);

        System.out.printf("         Número de personas: ");
        int numeroPersonas = Integer.parseInt(scanner.nextLine());

        /*System.out.printf("         Importe total:");
        double importeTotal = Double.parseDouble(scanner.next());*/

        System.out.println("         Estado reserva: ");
        System.out.println("         --------------");
        System.out.println("         1. CONFIRMADA");
        System.out.println("         2. CANCELADA");
        System.out.println("         3. PENDIENTE");
        System.out.printf("          #  Opción: ");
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

        System.out.printf("         Introduce el ID de la habitación a reservar: ");
        int idHabitacion = Integer.parseInt(scanner.nextLine());

        // 3. Buscas la habitación en tu sistema (ejemplo llamando a tu controlador de habitaciones)
        Habitacion habitacionElegida = controladorHabitaciones.buscarHabitacionPorId(idHabitacion);

        if (habitacionElegida != null) {
            habitacionesReserva.add(habitacionElegida);
        } else {
            System.out.println("    * No se encontró la habitación. La reserva se quedará sin habitaciones por ahora. *");
        }

        // 4. ¡Ahora sí le pasas los 6 argumentos exactos al controlador!
        controladorReservas.agregarReserva(idReserva, fechaEntrada, fechaSalida, numeroPersonas, estadoReserva, habitacionesReserva);

        System.out.println("    * Reserva añadida con éxito *");

    } //modificar por crear reserva.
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
            System.out.println("Importe total: " + reserva.calcularImporteTotal() + " €");
            System.out.println("Estado reserva: " + reserva.getEstado());
            System.out.println();
            System.out.println(" ");
        }
    }
    //modificar por consultar reserva.
    public void modificarReserva() {}
    public void cancelarReserva() {}

}
