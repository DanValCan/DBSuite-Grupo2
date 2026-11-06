package dbsuite.vista;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.*;
import dbsuite.modelo.dao.DAOException;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class MenuHabitaciones
{

    private final Controlador controlador;
    private final Entrada entrada;

    public MenuHabitaciones(Controlador controlador, Scanner scanner)
    {
        this.controlador = controlador;
        this.entrada = new Entrada(scanner);
    }

    public void mostrar()
    {
        int opcion;

        do
        {
            System.out.println("""
                    
                    ╭────────────────────────────────────╮
                    │      GESTIÓN DE HABITACIONES       │
                    ╰────────────────────────────────────╯
                    ╭────────────────────────────────────╮
                    │ 1. Listar habitaciones             │
                    │ 2. Buscar habitación por ID        │
                    │ 3. Añadir habitación               │
                    │ 4. Eliminar habitación             │
                    │ 5. Filtrar por capacidad           │
                    │ 6. Buscar habitaciones disponibles │
                    │ 7. Contar habitaciones disponibles │
                    │ 8. Filtrar por tipo                │
                    │ 9. Disponibles por tipo            │
                    │                                    │
                    │ 0. Volver                          │
                    ╰────────────────────────────────────╯
                    """);

            opcion = entrada.leerEntero(
                    "Selecciona una opción: "
            );

            try
            {
                ejecutarOpcion(opcion);
            }
            catch (DAOException e)
            {
                System.out.println(
                        "Error de base de datos: " + e.getMessage()
                );
            }

        } while (opcion != 0);
    }

    // Sacamos el switch aqui para tener un solo try catch en el bucle de arriba ya que si no habria
    // que repetirlo en cada opcion
    private void ejecutarOpcion(int opcion) throws DAOException
    {
        switch (opcion)
        {
            case 1 -> listarHabitaciones();
            case 2 -> buscarHabitacionPorId();
            case 3 -> agregarHabitacion();
            case 4 -> eliminarHabitacion();
            case 5 -> filtrarPorCapacidad();
            case 6 -> buscarDisponibles();
            case 7 -> contarDisponibles();
            case 8 -> filtrarPorTipo();
            case 9 -> buscarDisponiblesPorTipo();
            case 0 -> { }

            default ->
                    System.out.println("Opción no válida.");
        }
    }

    private Hotel seleccionarHotel() throws DAOException
    {
        List<Hotel> hoteles = controlador.listarHoteles();

        if (hoteles.isEmpty())
        {
            System.out.println(
                    "No hay hoteles registrados."
            );

            return null;
        }

        System.out.println("\nHoteles disponibles:");

        hoteles.forEach(System.out::println);

        int idHotel = entrada.leerEntero(
                "ID del hotel: "
        );

        Hotel hotel =
                controlador.buscarHotelPorId(idHotel);

        if (hotel == null)
        {
            System.out.println(
                    "Hotel no encontrado."
            );
        }

        return hotel;
    }

    private void listarHabitaciones() throws DAOException
    {
        Hotel hotel = seleccionarHotel();

        if (hotel == null)
        {
            return;
        }

        List<Habitacion> habitaciones =
                controlador.listarHabitaciones(hotel);

        if (habitaciones.isEmpty())
        {
            System.out.println(
                    "El hotel no tiene habitaciones registradas."
            );

            return;
        }

        habitaciones.forEach(System.out::println);
    }

    private void buscarHabitacionPorId() throws DAOException
    {
        Hotel hotel = seleccionarHotel();

        if (hotel == null)
        {
            return;
        }

        int idHabitacion = entrada.leerEntero(
                "ID de la habitación: "
        );

        Habitacion habitacion =
                controlador.buscarHabitacionPorId(
                        hotel,
                        idHabitacion
                );

        if (habitacion == null)
        {
            System.out.println(
                    "Habitación no encontrada."
            );

            return;
        }

        System.out.println(habitacion);
    }

    private void eliminarHabitacion() throws DAOException
    {
        Hotel hotel = seleccionarHotel();

        if (hotel == null)
        {
            return;
        }

        int idHabitacion = entrada.leerEntero(
                "ID de la habitación a eliminar: "
        );

        boolean eliminada =
                controlador.eliminarHabitacion(
                        hotel,
                        idHabitacion
                );

        if (eliminada)
        {
            System.out.println(
                    "Habitación eliminada correctamente."
            );
        }
        else
        {
            System.out.println(
                    "Habitación no encontrada."
            );
        }
    }

    private void filtrarPorCapacidad() throws DAOException
    {
        Hotel hotel = seleccionarHotel();

        if (hotel == null)
        {
            return;
        }

        int numeroPersonas = entrada.leerEntero(
                "Número de personas: "
        );

        if (numeroPersonas <= 0)
        {
            System.out.println(
                    "El número de personas debe ser mayor que 0."
            );

            return;
        }

        List<Habitacion> habitaciones =
                controlador.filtrarHabitacionesPorCapacidad(
                        hotel,
                        numeroPersonas
                );

        mostrarHabitaciones(habitaciones);
    }

    private void buscarDisponibles() throws DAOException
    {
        Hotel hotel = seleccionarHotel();

        if (hotel == null)
        {
            return;
        }

        LocalDate fechaEntrada =
                entrada.leerFecha(
                        "Fecha de entrada (AAAA-MM-DD): "
                );

        LocalDate fechaSalida =
                entrada.leerFecha(
                        "Fecha de salida (AAAA-MM-DD): "
                );

        List<Habitacion> habitaciones =
                controlador.buscarHabitacionesDisponibles(
                        hotel,
                        fechaEntrada,
                        fechaSalida
                );

        mostrarHabitaciones(habitaciones);
    }

    private void contarDisponibles() throws DAOException
    {
        Hotel hotel = seleccionarHotel();

        if (hotel == null)
        {
            return;
        }

        LocalDate fechaEntrada =
                entrada.leerFecha(
                        "Fecha de entrada (AAAA-MM-DD): "
                );

        LocalDate fechaSalida =
                entrada.leerFecha(
                        "Fecha de salida (AAAA-MM-DD): "
                );

        int cantidad =
                controlador.contarHabitacionesDisponibles(
                        hotel,
                        fechaEntrada,
                        fechaSalida
                );

        System.out.println(
                "Habitaciones disponibles: " + cantidad
        );
    }

    private void filtrarPorTipo() throws DAOException
    {
        Hotel hotel = seleccionarHotel();

        if (hotel == null)
        {
            return;
        }

        Class<? extends Habitacion> tipo =
                seleccionarTipoHabitacion();

        if (tipo == null)
        {
            return;
        }

        List<Habitacion> habitaciones =
                controlador.filtrarHabitacionesPorTipo(
                        hotel,
                        tipo
                );

        mostrarHabitaciones(habitaciones);
    }

    private void buscarDisponiblesPorTipo() throws DAOException
    {
        Hotel hotel = seleccionarHotel();

        if (hotel == null)
        {
            return;
        }

        LocalDate fechaEntrada =
                entrada.leerFecha(
                        "Fecha de entrada (AAAA-MM-DD): "
                );

        LocalDate fechaSalida =
                entrada.leerFecha(
                        "Fecha de salida (AAAA-MM-DD): "
                );

        Class<? extends Habitacion> tipo =
                seleccionarTipoHabitacion();

        if (tipo == null)
        {
            return;
        }

        List<Habitacion> habitaciones =
                controlador.buscarHabitacionesDisponiblesPorTipo(
                        hotel,
                        fechaEntrada,
                        fechaSalida,
                        tipo
                );

        mostrarHabitaciones(habitaciones);
    }

    private Class<? extends Habitacion> seleccionarTipoHabitacion()
    {
        System.out.println("""
                
                Tipo de habitación:
                
                1. Doble vista mar
                2. Doble terraza
                3. Suite
                """);

        int opcion = entrada.leerEntero(
                "Selecciona tipo: "
        );

        return switch (opcion)
        {
            case 1 -> DobleVistaMar.class;
            case 2 -> DobleTerraza.class;
            case 3 -> Suite.class;

            default ->
            {
                System.out.println(
                        "Tipo de habitación no válido."
                );

                yield null;
            }
        };
    }

    private void mostrarHabitaciones(
            List<Habitacion> habitaciones)
    {
        if (habitaciones.isEmpty())
        {
            System.out.println(
                    "No se encontraron habitaciones."
            );

            return;
        }

        habitaciones.forEach(System.out::println);
    }

    private void agregarHabitacion() throws DAOException
    {
        Hotel hotel = seleccionarHotel();

        if (hotel == null)
        {
            return;
        }

        int idHabitacion = entrada.leerEntero(
                "ID de la habitación: "
        );

        if (controlador.buscarHabitacionPorId(
                hotel,
                idHabitacion) != null)
        {
            System.out.println(
                    "Ya existe una habitación con ese ID en el hotel."
            );

            return;
        }

        int numeroHabitacion = entrada.leerEntero(
                "Número de habitación: "
        );

        if (numeroHabitacion <= 0)
        {
            System.out.println(
                    "El número de habitación debe ser mayor que 0."
            );

            return;
        }

        int capacidad = entrada.leerEntero(
                "Capacidad: "
        );

        if (capacidad <= 0)
        {
            System.out.println(
                    "La capacidad debe ser mayor que 0."
            );

            return;
        }

        double precioPorNoche = entrada.leerDouble(
                "Precio por noche: "
        );

        if (precioPorNoche <= 0)
        {
            System.out.println(
                    "El precio debe ser mayor que 0."
            );

            return;
        }

        System.out.println("""
            
            Tipo de habitación:
            
            1. Doble vista mar
            2. Doble terraza
            3. Suite
            """);

        int tipo = entrada.leerEntero(
                "Selecciona tipo: "
        );

        Habitacion habitacion = switch (tipo)
        {
            case 1 ->
            {
                boolean playaGrande =
                        leerSiNo("¿Playa grande? (S/N): ");

                boolean playaPequena =
                        leerSiNo("¿Playa pequeña? (S/N): ");

                yield new DobleVistaMar(
                        playaGrande,
                        playaPequena,
                        idHabitacion,
                        numeroHabitacion,
                        capacidad,
                        precioPorNoche
                );
            }

            case 2 ->
            {
                boolean balcon =
                        leerSiNo("¿Tiene balcón? (S/N): ");

                boolean terraza =
                        leerSiNo("¿Tiene terraza? (S/N): ");

                yield new DobleTerraza(
                        balcon,
                        terraza,
                        idHabitacion,
                        numeroHabitacion,
                        capacidad,
                        precioPorNoche
                );
            }

            case 3 ->
            {
                boolean kingBed =
                        leerSiNo("¿Tiene cama King? (S/N): ");

                boolean twinBed =
                        leerSiNo("¿Tiene camas Twin? (S/N): ");

                yield new Suite(
                        kingBed,
                        twinBed,
                        idHabitacion,
                        numeroHabitacion,
                        capacidad,
                        precioPorNoche
                );
            }

            default ->
            {
                System.out.println(
                        "Tipo de habitación no válido."
                );

                yield null;
            }
        };

        if (habitacion == null)
        {
            return;
        }

        controlador.agregarHabitacion(
                hotel,
                habitacion
        );

        System.out.println(
                "Habitación añadida correctamente."
        );

    }
    private boolean leerSiNo(String mensaje)
    {
        while (true)
        {
            String respuesta =
                    entrada.leerTexto(mensaje);

            if (respuesta.equalsIgnoreCase("S"))
            {
                return true;
            }

            if (respuesta.equalsIgnoreCase("N"))
            {
                return false;
            }

            System.out.println(
                    "Introduce S para sí o N para no."
            );
        }
    }
}