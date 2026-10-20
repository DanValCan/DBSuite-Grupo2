package dbsuite.vista;

import dbsuite.controlador.Controlador;
import java.util.Scanner;
import dbsuite.modelo.Habitacion;
import java.util.List;

public class VistaHabitaciones {

    // Declaración de variables.
    private final Controlador controlador;
    private final Scanner scanner;

    // Constructor.
    public VistaHabitaciones(Controlador controlador) {
        this.controlador = controlador;
        this.scanner = new Scanner(System.in);
    }

    // method para agregar una habitación a un hotel.
    public void agregarHabitacion() {

        System.out.print("Introduce el ID del hotel: ");
        int idHotel = Integer.parseInt(scanner.nextLine());

        if (controlador.buscarHotelPorId(idHotel) == null) {
            System.out.println("No existe ningún hotel con ese ID.");
            return;
        }

        System.out.println("Hotel encontrado correctamente.");
        System.out.println();
        System.out.println("Selecciona el tipo de habitación:");
        System.out.println("1. Doble con terraza");
        System.out.println("2. Doble con vista al mar");
        System.out.println("3. Suite");
        System.out.print("Opción: ");

        int tipoHabitacion = Integer.parseInt(scanner.nextLine());

        if (tipoHabitacion < 1 || tipoHabitacion > 3) {
            System.out.println("Tipo de habitación no válido.");
            return;
        }

        System.out.print("Introduce el ID de la habitación: ");
        int idHabitacion = Integer.parseInt(scanner.nextLine());

        System.out.print("Introduce el número de habitación: ");
        int numeroHabitacion = Integer.parseInt(scanner.nextLine());

        System.out.print("Introduce la capacidad de personas: ");
        int capacidad = Integer.parseInt(scanner.nextLine());

        System.out.print("Introduce el precio por noche: ");
        double precioPorNoche = Double.parseDouble(scanner.nextLine());

        if (idHabitacion <= 0 || numeroHabitacion <= 0) {
            System.out.println("El ID y el número de habitación deben ser mayores que cero.");
            return;
        }

        if (capacidad <= 0) {
            System.out.println("La capacidad debe ser mayor que cero.");
            return;
        }

        if (!Double.isFinite(precioPorNoche) || precioPorNoche <= 0) {
            System.out.println("El precio por noche debe ser un número positivo y válido.");
            return;
        }

        boolean opcion1 = false;
        boolean opcion2 = false;

        if (tipoHabitacion == 1) {
            System.out.print("¿Tiene balcón? (s/n): ");
            opcion1 = scanner.nextLine().equalsIgnoreCase("s");

            System.out.print("¿Tiene terraza? (s/n): ");
            opcion2 = scanner.nextLine().equalsIgnoreCase("s");
        }

        else if (tipoHabitacion == 2) {
            System.out.print("¿Tiene playa grande? (s/n): ");
            opcion1 = scanner.nextLine().equalsIgnoreCase("s");

            System.out.print("¿Tiene playa pequeña? (s/n): ");
            opcion2 = scanner.nextLine().equalsIgnoreCase("s");

        }

        else if (tipoHabitacion == 3) {
            System.out.print("¿Tiene cama King Bed? (s/n): ");
            opcion1 = scanner.nextLine().equalsIgnoreCase("s");

            System.out.print("¿Tiene camas Twin Bed? (s/n): ");
            opcion2 = scanner.nextLine().equalsIgnoreCase("s");

        }

        try {
            controlador.crearHabitacion(
                    idHotel, tipoHabitacion,
                    idHabitacion, numeroHabitacion,
                    capacidad, precioPorNoche,
                    opcion1, opcion2);
            System.out.println("Habitación agregada correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // method para listar las habitaciones de un hotel.
    public void listarHabitaciones() {

        System.out.print("Introduce el ID del hotel: ");
        int idHotel = Integer.parseInt(scanner.nextLine());

        try {
            List<Habitacion> habitaciones = controlador.listarHabitaciones(idHotel);

            if (habitaciones.isEmpty()) {
                System.out.println("Este hotel no tiene habitaciones registradas.");
            } else {
                System.out.println("Habitaciones del hotel:");

                for (Habitacion habitacion : habitaciones) {
                    System.out.println(habitacion);
                }
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    // method para buscar una habitación por su ID dentro de un hotel.
    public void buscarHabitacionPorId() {

        System.out.print("Introduce el ID del hotel: ");
        int idHotel = Integer.parseInt(scanner.nextLine());

        System.out.print("Introduce el ID de la habitación: ");
        int idHabitacion = Integer.parseInt(scanner.nextLine());

        try {
            Habitacion habitacion = controlador.buscarHabitacionPorId(idHotel, idHabitacion);

            if (habitacion == null) {
                System.out.println("No existe ninguna habitación con ese ID en el hotel.");
            } else {
                System.out.println("Habitación encontrada:");
                System.out.println(habitacion);
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // method para modificar los datos de una habitación.
    public void modificarHabitacion() {

        System.out.print("Introduce el ID del hotel: ");
        int idHotel = Integer.parseInt(scanner.nextLine());

        System.out.print("Introduce el ID de la habitación: ");
        int idHabitacion = Integer.parseInt(scanner.nextLine());

        try {
            Habitacion habitacion = controlador.buscarHabitacionPorId(idHotel, idHabitacion);

            if (habitacion == null) {
                System.out.println("No existe ninguna habitación con ese ID en el hotel.");
                return;
            }

            System.out.println("Habitación actual:");
            System.out.println(habitacion);

            System.out.print("Introduce el nuevo número de habitación: ");
            int numeroHabitacion = Integer.parseInt(scanner.nextLine());

            System.out.print("Introduce la nueva capacidad de personas: ");
            int capacidad = Integer.parseInt(scanner.nextLine());

            System.out.print("Introduce el nuevo precio por noche: ");
            double precioPorNoche = Double.parseDouble(scanner.nextLine());

            controlador.modificarHabitacion(idHotel, idHabitacion,
                    numeroHabitacion, capacidad, precioPorNoche);

            System.out.println("Habitación modificada correctamente.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // method para eliminar una habitación de un hotel.
    public void eliminarHabitacion() {

        System.out.print("Introduce el ID del hotel: ");
        int idHotel = Integer.parseInt(scanner.nextLine());

        System.out.print("Introduce el ID de la habitación: ");
        int idHabitacion = Integer.parseInt(scanner.nextLine());

        try {
            controlador.eliminarHabitacion(idHotel, idHabitacion);
            System.out.println("Habitación eliminada correctamente.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}
