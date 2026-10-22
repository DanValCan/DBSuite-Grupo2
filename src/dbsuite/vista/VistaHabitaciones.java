package dbsuite.vista;

import dbsuite.controlador.ControladorHabitaciones;
import dbsuite.modelo.Habitacion;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class VistaHabitaciones {

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private ControladorHabitaciones controladorHabitaciones;
    private Scanner scanner;

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public VistaHabitaciones(ControladorHabitaciones controladorHabitaciones) {
        this.controladorHabitaciones = controladorHabitaciones;
        this.scanner = new Scanner(System.in);
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public ControladorHabitaciones getControladorHabitaciones() {
        return controladorHabitaciones;
    }
    public Scanner getScanner() {
        return scanner;
    }

//--SETTERS------------------------------------------------------------------------------------------------------------
    public void setControladorHabitaciones(ControladorHabitaciones controladorHabitaciones) {
        this.controladorHabitaciones = controladorHabitaciones;
    }
    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }

//--MÉTODOS------------------------------------------------------------------------------------------------------------
    public void listarHabitaciones() {

        ArrayList<Habitacion> habitaciones = controladorHabitaciones.listarHabitaciones();

        if (habitaciones.isEmpty()) {

            System.out.println();
            System.out.println("    *********************************");
            System.out.println("    *           No existen          *");
            System.out.println("    *   habitaciones en el sistema  *");
            System.out.println("    *********************************");

            return;
        }

        System.out.println();
        System.out.println("        Listado de Habitaciones: ");
        System.out.println("       ------------------------- ");

        for (Habitacion habitacion : habitaciones) {

            System.out.println("        + IdHabitación: " + habitacion.getIdHabitacion());
            System.out.println("        + Número de habitación: " + habitacion.getNumeroHabitacion());
            System.out.println("        + Capacidad: " + habitacion.getCapacidad());
            System.out.println("        + Precio por noche: " + habitacion.getPrecioPorNoche());
            System.out.println();
        }
    }
    public void buscarDisponibilidadPorFechas() {

        String fecha;
        LocalDate fechaEntrada;
        LocalDate fechaSalida;
        DateTimeFormatter formato  = DateTimeFormatter.ofPattern("dd-MM-yyyy"); //Formato fecha española

        System.out.println();
        System.out.println("    === BUSCAR HABITACIONES DISPONIBLES ===");

            try {
                System.out.println();
                System.out.print("        > Fecha de entrada (dd-MM-yyyy): ");
                fecha = scanner.nextLine();
                fechaEntrada = LocalDate.parse(fecha, formato);

                System.out.print("        > Fecha de salida (dd-MM-yyyy): ");
                fecha = scanner.nextLine();
                fechaSalida = LocalDate.parse(fecha, formato);

                ArrayList<Habitacion> habitaciones =
                        controladorHabitaciones.buscarDisponibilidadPorFechas(fechaEntrada, fechaSalida);

                if (habitaciones.isEmpty()) {

                    System.out.println();
                    System.out.println("    *********************************");
                    System.out.println("    *           No existen          *");
                    System.out.println("    *   habitaciones en el sistema  *");
                    System.out.println("    *********************************");

                } else {

                    System.out.println();
                    System.out.println("            Habitaciones disponibles");
                    System.out.println("     --------------------------------------");

                    for (Habitacion habitacion : habitaciones) {

                        System.out.println("      * Habitación: " + habitacion.getNumeroHabitacion() + " / Precio: "
                                        + habitacion.getPrecioPorNoche() + "€");
                    }
                    System.out.println("     --------------------------------------");
                }

            } catch (Exception e) {

                System.out.println();
                System.out.println("        ¡¡FORMATO DE FECHA INCORRECTO!!!    ");
            }
    }
    public void filtrarPorCategoria() {}
    public void filtrarPorNumeroDePersonas(){}
    public void consultarNumeroDeHabitacionesDisponibles(){}

//--MÉTODOS------------------------------------------------------------------------------------------------------------
    public void agregarHabitacion() {

        System.out.println();
        System.out.println("         Agregar habitación ");
        System.out.println("        --------------------");
        System.out.print("         > IdHabitación:");
        int idHabitacion = Integer.parseInt(scanner.next());
        scanner.nextLine();
        System.out.print("         > Número habitacion:");
        int numeroHabitacion = Integer.parseInt(scanner.next());
        scanner.nextLine();
        System.out.print("         > Capacidad:");
        int capacidad = Integer.parseInt(scanner.next());
        scanner.nextLine();
        System.out.print("         > Precio por noche:");
        double precioPorNoche = Integer.parseInt(scanner.next());
        scanner.nextLine();;

        controladorHabitaciones.agregarHabitaciones(idHabitacion, numeroHabitacion, capacidad,precioPorNoche);

    } //Falta modificar para que se agregue una habitación a un hotel en concreto.

}
