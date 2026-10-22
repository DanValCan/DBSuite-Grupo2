package dbsuite.vista;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.EntidadNoEncontradaException;
import dbsuite.modelo.Habitacion;
import dbsuite.modelo.HabitacionDuplicadaException;
import dbsuite.modelo.TipoHabitacion;

import java.util.Collection;

public class VistaHabitaciones {

    private final Controlador controlador;

    public VistaHabitaciones(Controlador controlador) {
        this.controlador = controlador;
    }

    public void agregarHabitacion() {

        System.out.println();
        int idHabitacion = Entrada.leerEnteroPositivo("IdHabitacion: ");
        while (controlador.existeHabitacion(idHabitacion)) {
            System.out.println("Error: ya existe una habitación con el ID " + idHabitacion);
            idHabitacion = Entrada.leerEnteroPositivo("IdHabitacion: ");
        }

        int idHotel = Entrada.leerEnteroPositivo("IdHotel: ");
        while (!controlador.existeHotel(idHotel)) {
            System.out.println("Error: no existe un hotel con el ID " + idHotel);
            idHotel = Entrada.leerEnteroPositivo("IdHotel: ");
        }
        int numeroHabitacion = Entrada.leerEnteroPositivo("Número de habitación: ");
        int capacidad = Entrada.leerEnteroPositivo("Capacidad: ");
        double precio = Entrada.leerDecimalPositivo("Precio por noche: ");

        System.out.println("Tipo de habitación");
        System.out.println("--------------");
        System.out.println("1. Suite");
        System.out.println("2. Doble con terraza");
        System.out.println("3. Doble vista al mar");
        int opcion = Entrada.leerEnteroEnRango("Opción: ", 1, 3);

        TipoHabitacion tipo;
        boolean extra1;
        boolean extra2;

        switch (opcion) {
            case 1:
                tipo = TipoHabitacion.SUITE;
                extra1 = Entrada.leerSiNo("¿Cama king?");
                if (extra1) {
                    extra2 = false;
                } else {
                    extra2 = Entrada.leerSiNo("¿Camas twin?");
                }
                break;
            case 2:
                tipo = TipoHabitacion.DOBLE_TERRAZA;
                extra1 = Entrada.leerSiNo("¿Balcón?");
                extra2 = Entrada.leerSiNo("¿Terraza?");
                break;
            default:
                tipo = TipoHabitacion.DOBLE_VISTA_MAR;
                extra1 = Entrada.leerSiNo("¿Vista a playa grande?");
                extra2 = Entrada.leerSiNo("¿Vista a playa pequeña?");
        }

        try {
            controlador.agregarHabitacion(idHabitacion, idHotel, tipo, numeroHabitacion, capacidad, precio, extra1, extra2);
            System.out.println("Habitación añadida correctamente.");
        } catch (HabitacionDuplicadaException | EntidadNoEncontradaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void listarHabitaciones() {

        Collection<Habitacion> habitaciones = controlador.listarHabitaciones();

        if (habitaciones.isEmpty()) {
            System.out.println("\nNo existen habitaciones en el sistema.");
            return;
        }

        System.out.println();
        System.out.println("Listado de Habitaciones");
        System.out.println("-----------------------");

        for (Habitacion habitacion : habitaciones) {
            System.out.println("Id: " + habitacion.getIdHabitacion());
            System.out.println("Tipo: " + habitacion.getClass().getSimpleName());
            System.out.println("Número: " + habitacion.getNumeroHabitacion());
            System.out.println("Capacidad: " + habitacion.getCapacidad());
            System.out.println("Precio por noche: " + habitacion.getPrecioPorNoche());
            System.out.println("Hotel: " + habitacion.getHotel().getNombre());
            System.out.println(" ");
        }
    }
}