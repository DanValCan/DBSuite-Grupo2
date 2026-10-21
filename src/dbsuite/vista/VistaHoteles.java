package dbsuite.vista;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.Hotel;
import dbsuite.controlador.ControladorHoteles;

import java.util.ArrayList;
import java.util.Scanner;

public class VistaHoteles {

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private ControladorHoteles controladorHoteles;
    private Scanner scanner;

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public VistaHoteles(ControladorHoteles controladorHoteles) {
        this.controladorHoteles = controladorHoteles;
        this.scanner = new Scanner(System.in);
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public ControladorHoteles getControlador() {
        return controladorHoteles;
    }
    public Scanner getScanner() {
        return scanner;
    }

//--SETTERS------------------------------------------------------------------------------------------------------------
    public void setControlador(ControladorHoteles controlador) {
        this.controladorHoteles = controlador;
    }
    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }

    //--MÉTODOS------------------------------------------------------------------------------------------------------------
    public void agregarHotel() {

        System.out.println();
        System.out.println("         Agregar hotel ");
        System.out.println("        ---------------");
        System.out.printf("         > IdHotel:");
        int idHotel = scanner.nextInt();
        scanner.nextLine();
        System.out.printf("         > Nombre:");
        String nombre = scanner.nextLine();
        System.out.printf("         > Ciudad:");
        String ciudad = scanner.next();
        scanner.nextLine();
        System.out.printf("         > Código Postal:");
        String codigoPostal = scanner.next();
        scanner.nextLine();

        controladorHoteles.agregarHotel(idHotel, nombre, ciudad, codigoPostal);
    }
    public void listarHoteles() {

        ArrayList<Hotel> hoteles = controladorHoteles.listarHoteles();

        if (hoteles.isEmpty()) {

            System.out.println();
            System.out.println("    *****************************");
            System.out.println("    *       No existen          *");
            System.out.println("    *   hoteles en el sistema   *");
            System.out.println("    *****************************");
            return;
        }

        System.out.println();
        System.out.println("        Listado de Hoteles ");
        System.out.println("       ----------------------");

        for (Hotel hotel : hoteles) {

            System.out.println("        + IdCliente: " + hotel.getIdHotel());
            System.out.println("        + Nombre: " + hotel.getNombre());
            System.out.println("        + Ciudad: " + hotel.getCiudad());
            System.out.println("        + Código Postal: " + hotel.getCodigoPostal());
            System.out.println();
        }
    }
    public void buscarHotelesPorCiudad() {

        System.out.println();
        System.out.println("        Buscar hoteles por ciudad");
        System.out.println("        _________________________");
        System.out.println();
        System.out.print("          #  Ciudad: ");
        String ciudad = scanner.nextLine();

        ArrayList<Hotel> hotelCiudad = controladorHoteles.buscarHotelesPorCiudad(ciudad);

        if (hotelCiudad.isEmpty()) {
            System.out.println();
            System.out.println("    *****************************");
            System.out.println("    *        No existen         *");
            System.out.println("    *   hoteles en esa ciudad   *");
            System.out.println("    *****************************");
        }else {

            System.out.println();
            System.out.println("        Hoteles encontrados");
            System.out.println("        -------------------");

            for (Hotel hotel : hotelCiudad) {

                System.out.println("        + IdCliente: " + hotel.getIdHotel());
                System.out.println("        + Nombre: " + hotel.getNombre());
                System.out.println("        + Ciudad: " + hotel.getCiudad());
                System.out.println("        + Código Postal: " + hotel.getCodigoPostal());
                System.out.println();
            }
        }
    }
    public void buscarHotelesCiudad(String ciudad) {}
    public void mostrarHabitacionesDisponibles() {
        System.out.println();
    }
    public void mostrarHabitacionesCategoria(String categoria) {}
    public void mostrarNumeroHabitacionesDisponibles() {
        System.out.println();
    }

}
