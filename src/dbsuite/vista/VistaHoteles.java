package dbsuite.vista;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.Hotel;
import dbsuite.modelo.HotelDuplicadoException;

import java.util.Collection;

public class VistaHoteles {

    private final Controlador controlador;

    public VistaHoteles(Controlador controlador) {
        this.controlador = controlador;
    }

    public void agregarHotel() {

        System.out.println();
        int idHotel = Entrada.leerEnteroPositivo("IdHotel: ");
        while (controlador.existeHotel(idHotel)) {
            System.out.println("Error: ya existe un hotel con el ID " + idHotel);
            idHotel = Entrada.leerEnteroPositivo("IdHotel: ");
        }
        String nombre = Entrada.leerTexto("Nombre: ");
        String ciudad = Entrada.leerTexto("Ciudad: ");
        String codigoPostal = Entrada.leerTexto("Código Postal: ");

        try {
            controlador.agregarHotel(idHotel, nombre, ciudad, codigoPostal);
            System.out.println("Hotel añadido correctamente.");
        } catch (HotelDuplicadoException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void listarHoteles() {

        Collection<Hotel> hoteles = controlador.listarHoteles();

        if (hoteles.isEmpty()) {
            System.out.println("\nNo existen hoteles en el sistema.");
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
            System.out.println("Habitaciones: " + hotel.getHabitaciones().size());
            System.out.println("Reservas: " + hotel.getReservas().size());
            System.out.println(" ");
        }
    }
}