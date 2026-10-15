package dbsuite.vista;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.Hotel;
import dbsuite.controlador.Controlador;

import java.util.ArrayList;
import java.util.Scanner;

public class VistaHoteles {

    //Declaración Variables.
    private Controlador controlador;
    private Scanner scanner;

    //Constructor.
    public VistaHoteles(Controlador controlador) {
        this.controlador = controlador;
        this.scanner = new Scanner (System.in);
    }

    //method para agregar un hotel.
    public void agregarHotel() {

        //int idHotel, String nombre, String ciudad, String codigoPostal
        System.out.println();
        System.out.println("         Agregar hotel ");
        System.out.println("        ---------------");
        System.out.printf("         > IdHotel:");
        int idHotel = scanner.nextInt();
        scanner.nextLine();
        System.out.printf("         > Nombre:");
        String nombre = scanner.nextLine();
        //scanner.nextLine();
        System.out.printf("         > Ciudad:");
        String ciudad = scanner.next();
        scanner.nextLine();
        System.out.printf("         > Código Postal:");
        String codigoPostal = scanner.next();
        scanner.nextLine();

        controlador.agregarHotel(idHotel, nombre, ciudad, codigoPostal);
    }

    //method para listar los hoteles.
    public void listarHoteles() {

        ArrayList<Hotel> hoteles =
                controlador.listarHoteles();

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

        }
    }
}
