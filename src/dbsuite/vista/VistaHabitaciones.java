package dbsuite.vista;

import dbsuite.controlador.ControladorHabitaciones;
import dbsuite.modelo.Habitacion;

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
    public void agregarHabitacion() {

        System.out.println();
        System.out.println("         Agregar habitación ");
        System.out.println("        --------------------");
        System.out.printf("         > IdHabitación:");
        int idHabitacion = Integer.parseInt(scanner.next());
        scanner.nextLine();
        System.out.printf("         > Número habitacion:");
        int numeroHabitacion = Integer.parseInt(scanner.next());
        scanner.nextLine();
        System.out.printf("         > Capacidad:");
        int capacidad = Integer.parseInt(scanner.next());
        scanner.nextLine();
        System.out.printf("         > Precio por noche:");
        double precioPorNoche = Integer.parseInt(scanner.next());
        scanner.nextLine();;

        controladorHabitaciones.agregarHabitaciones(idHabitacion, numeroHabitacion, capacidad,precioPorNoche);

    }
    public void listarHabitaciones() {

        ArrayList<Habitacion> habitaciones =
                controladorHabitaciones.listarHabitaciones();

        if (habitaciones.isEmpty()) {

            System.out.println();
            System.out.println("    *****************************");
            System.out.println("    *         No existen        *");
            System.out.println("    *   clientes en el sistema  *");
            System.out.println("    *****************************");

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

        }
    }

}
