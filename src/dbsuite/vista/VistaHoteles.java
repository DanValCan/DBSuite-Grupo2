package dbsuite.vista;

import dbsuite.modelo.Hotel;
import dbsuite.controlador.Controlador;

import java.util.ArrayList;
import java.util.Scanner;

public class VistaHoteles {

    //Declaración Variables.
    private final Controlador controlador;
    private final Scanner scanner;

    //Constructor.
    public VistaHoteles(Controlador controlador) {
        this.controlador = controlador;
        this.scanner = new Scanner (System.in);
    }

    //method para agregar un hotel.
    public void agregarHotel() {

        //int idHotel, String nombre, String ciudad, String codigoPostal
        System.out.println();
        System.out.print("IdHotel:");
        int idHotel = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Ciudad: ");
        String ciudad = scanner.nextLine();
        System.out.print("CodigoPostal:");
        String codigoPostal = scanner.next();
        scanner.nextLine();

        controlador.agregarHotel(idHotel, nombre, ciudad, codigoPostal);
        System.out.println("Hotel agregado correctamente.");
    }

    //method para listar los hoteles.
    public void listarHoteles() {

        ArrayList<Hotel> hoteles =
                controlador.listarHoteles();

        if (hoteles.isEmpty()) {

            System.out.println(
                    "\nNo existen hoteles en el sistema."
            );

            return;
        }

        System.out.println();
        System.out.println("Listado de Hoteles");
        System.out.println("-------------------");

        for (Hotel hotel : hoteles) {

            System.out.println("Id: " + hotel.getIdHotel());
            System.out.println("Nombre: " + hotel.getNombre());
            System.out.println("Ciudad: " + hotel.getCiudad());
            System.out.println("Código Postal: " + hotel.getCodigoPostal());
            System.out.println(" ");
        }
    }

    // method para buscar un hotel por su ID.
    public void buscarHotelPorId() {
        System.out.print("Introduce el ID del hotel: ");
        int idHotel = scanner.nextInt();

        Hotel hotel = controlador.buscarHotelPorId(idHotel);

        if (hotel == null) {
            System.out.println("No existe ningún hotel con ese ID.");
        } else {
            System.out.println("Hotel encontrado:");
            System.out.println("ID: " + hotel.getIdHotel());
            System.out.println("Nombre: " + hotel.getNombre());
            System.out.println("Ciudad: " + hotel.getCiudad());
            System.out.println("Código Postal: " + hotel.getCodigoPostal());
        }
    }

    // method para modificar los datos de un hotel.
    public void modificarHotel() {
        System.out.print("Introduce el ID del hotel que quieres modificar: ");
        int idHotel = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nuevo nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Nueva ciudad: ");
        String ciudad = scanner.nextLine();

        System.out.print("Nuevo código postal: ");
        String codigoPostal = scanner.nextLine();

        try {
            controlador.modificarHotel(idHotel, nombre, ciudad, codigoPostal);
            System.out.println("Hotel modificado correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // method para eliminar un hotel por su ID.
    public void eliminarHotel() {
        System.out.print("Introduce el ID del hotel que quieres eliminar: ");
        int idHotel = scanner.nextInt();

        try {
            controlador.eliminarHotel(idHotel);
            System.out.println("Hotel eliminado correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}
