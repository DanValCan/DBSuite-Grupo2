package dbsuite.vista;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuReservas
{
    private final Controlador controlador;
    private final Entrada entrada;

    public MenuReservas(Controlador controlador, Scanner scanner)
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
                    
                    ╭──────────────────────────────────╮
                    │      GESTIÓN DE RESERVAS        │
                    ╰──────────────────────────────────╯
                    ╭──────────────────────────────────╮
                    │ 1. Listar reservas               │
                    │ 2. Buscar reserva por ID         │
                    │ 3. Crear reserva                 │
                    │ 4. Modificar reserva             │
                    │ 5. Cancelar reserva              │
                    │ 6. Buscar por cliente            │
                    │ 7. Buscar por hotel              │
                    │ 8. Buscar por fecha de entrada   │
                    │ 9. Buscar por fecha de salida    │
                    │ 10. Buscar por estado            │
                    │                                  │
                    │ 0. Volver                        │
                    ╰──────────────────────────────────╯
                    """);

            opcion = entrada.leerEntero(
                    "Selecciona una opción: "
            );

            switch (opcion)
            {
                case 1 -> listarReservas();
                case 2 -> buscarReservaPorId();
                case 3 -> crearReserva();
                case 4 -> modificarReserva();
                case 5 -> cancelarReserva();
                case 6 -> buscarPorCliente();
                case 7 -> buscarPorHotel();
                case 8 -> buscarPorFechaEntrada();
                case 9 -> buscarPorFechaSalida();
                case 10 -> buscarPorEstado();
                case 0 -> { }

                default ->
                        System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }


    private void listarReservas()
    {
        mostrarReservas(
                controlador.listarReservas()
        );
    }


    private void buscarReservaPorId()
    {
        int idReserva = entrada.leerEntero(
                "ID de la reserva: "
        );

        Reserva reserva =
                controlador.buscarReservaPorId(idReserva);

        if (reserva == null)
        {
            System.out.println(
                    "Reserva no encontrada."
            );

            return;
        }

        mostrarReserva(reserva);
    }


    private void crearReserva()
    {
        int idReserva = entrada.leerEntero(
                "ID de la nueva reserva: "
        );

        if (controlador.buscarReservaPorId(idReserva) != null)
        {
            System.out.println(
                    "Ya existe una reserva con ese ID."
            );

            return;
        }

        Cliente cliente = seleccionarCliente();

        if (cliente == null)
        {
            return;
        }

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

        int numeroPersonas =
                entrada.leerEntero(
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
                seleccionarHabitacionesDisponibles(
                        hotel,
                        fechaEntrada,
                        fechaSalida
                );

        if (habitaciones.isEmpty())
        {
            System.out.println(
                    "No se han seleccionado habitaciones."
            );

            return;
        }

        try
        {
            boolean creada =
                    controlador.crearReserva(
                            idReserva,
                            cliente,
                            hotel,
                            fechaEntrada,
                            fechaSalida,
                            numeroPersonas,
                            habitaciones
                    );

            if (creada)
            {
                System.out.println(
                        "Reserva creada correctamente."
                );

                Reserva reserva =
                        controlador.buscarReservaPorId(
                                idReserva
                        );

                if (reserva != null)
                {
                    mostrarReserva(reserva);
                }
            }
            else
            {
                System.out.println(
                        "No se pudo crear la reserva. Revisa los datos introducidos."
                );
            }
        }
        catch (FechaReservaInvalidaException
               | HabitacionNoDisponibleException e)
        {
            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    private void modificarReserva()
    {
        int idReserva = entrada.leerEntero(
                "ID de la reserva a modificar: "
        );

        Reserva reservaActual =
                controlador.buscarReservaPorId(idReserva);

        if (reservaActual == null)
        {
            System.out.println(
                    "Reserva no encontrada."
            );

            return;
        }

        Cliente cliente = seleccionarCliente();

        if (cliente == null)
        {
            return;
        }

        Hotel hotel = seleccionarHotel();

        if (hotel == null)
        {
            return;
        }

        LocalDate fechaEntrada =
                entrada.leerFecha(
                        "Nueva fecha de entrada (AAAA-MM-DD): "
                );

        LocalDate fechaSalida =
                entrada.leerFecha(
                        "Nueva fecha de salida (AAAA-MM-DD): "
                );

        int numeroPersonas =
                entrada.leerEntero(
                        "Nuevo número de personas: "
                );

        if (numeroPersonas <= 0)
        {
            System.out.println(
                    "El número de personas debe ser mayor que 0."
            );

            return;
        }

        /*
         * Aquí mostramos todas las habitaciones del hotel.
         *
         * No usamos buscarHabitacionesDisponibles(), porque
         * la propia reserva que estamos modificando podría
         * tener ya alguna de ellas ocupada.
         *
         * ReservaController se encargará de ignorar la propia
         * reserva al comprobar disponibilidad.
         */
        List<Habitacion> habitaciones =
                seleccionarHabitaciones(
                        controlador.listarHabitaciones(hotel)
                );

        if (habitaciones.isEmpty())
        {
            System.out.println(
                    "No se han seleccionado habitaciones."
            );

            return;
        }

        Reserva nuevosDatos = new Reserva(
                idReserva,
                cliente,
                hotel,
                fechaEntrada,
                fechaSalida,
                numeroPersonas,
                0.0,
                reservaActual.getEstado()
        );

        nuevosDatos.setHabitaciones(
                habitaciones
        );

        try
        {
            boolean modificada =
                    controlador.modificarReserva(
                            idReserva,
                            nuevosDatos
                    );

            if (modificada)
            {
                System.out.println(
                        "Reserva modificada correctamente."
                );
            }
            else
            {
                System.out.println(
                        "No se pudo modificar la reserva. Revisa los datos introducidos."
                );
            }
        }
        catch (ReservaNoEncontradaException
               | FechaReservaInvalidaException
               | HabitacionNoDisponibleException e)
        {
            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    private void cancelarReserva()
    {
        int idReserva = entrada.leerEntero(
                "ID de la reserva a cancelar: "
        );

        try
        {
            boolean cancelada =
                    controlador.cancelarReserva(
                            idReserva
                    );

            if (cancelada)
            {
                System.out.println(
                        "Reserva cancelada correctamente."
                );
            }
            else
            {
                System.out.println(
                        "La reserva ya estaba cancelada."
                );
            }
        }
        catch (ReservaNoEncontradaException e)
        {
            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }


    private void buscarPorCliente()
    {
        Cliente cliente = seleccionarCliente();

        if (cliente == null)
        {
            return;
        }

        List<Reserva> reservas =
                controlador.buscarReservasPorCliente(
                        cliente.getIdCliente()
                );

        mostrarReservas(reservas);
    }


    private void buscarPorHotel()
    {
        Hotel hotel = seleccionarHotel();

        if (hotel == null)
        {
            return;
        }

        List<Reserva> reservas =
                controlador.buscarReservasPorHotel(
                        hotel.getIdHotel()
                );

        mostrarReservas(reservas);
    }


    private void buscarPorFechaEntrada()
    {
        LocalDate fecha =
                entrada.leerFecha(
                        "Fecha de entrada (AAAA-MM-DD): "
                );

        mostrarReservas(
                controlador.buscarReservasPorFechaEntrada(
                        fecha
                )
        );
    }


    private void buscarPorFechaSalida()
    {
        LocalDate fecha =
                entrada.leerFecha(
                        "Fecha de salida (AAAA-MM-DD): "
                );

        mostrarReservas(
                controlador.buscarReservasPorFechaSalida(
                        fecha
                )
        );
    }


    private void buscarPorEstado()
    {
        EstadoReserva estado =
                seleccionarEstado();

        if (estado == null)
        {
            return;
        }

        mostrarReservas(
                controlador.buscarReservasPorEstado(
                        estado
                )
        );
    }


    private Cliente seleccionarCliente()
    {
        List<Cliente> clientes =
                controlador.listarClientes();

        if (clientes.isEmpty())
        {
            System.out.println(
                    "No hay clientes registrados."
            );

            return null;
        }

        System.out.println(
                "\nClientes disponibles:"
        );

        clientes.forEach(
                System.out::println
        );

        int idCliente =
                entrada.leerEntero(
                        "ID del cliente: "
                );

        Cliente cliente =
                controlador.buscarClientePorId(
                        idCliente
                );

        if (cliente == null)
        {
            System.out.println(
                    "Cliente no encontrado."
            );
        }

        return cliente;
    }


    private Hotel seleccionarHotel()
    {
        List<Hotel> hoteles =
                controlador.listarHoteles();

        if (hoteles.isEmpty())
        {
            System.out.println(
                    "No hay hoteles registrados."
            );

            return null;
        }

        System.out.println(
                "\nHoteles disponibles:"
        );

        hoteles.forEach(
                System.out::println
        );

        int idHotel =
                entrada.leerEntero(
                        "ID del hotel: "
                );

        Hotel hotel =
                controlador.buscarHotelPorId(
                        idHotel
                );

        if (hotel == null)
        {
            System.out.println(
                    "Hotel no encontrado."
            );
        }

        return hotel;
    }


    private List<Habitacion> seleccionarHabitacionesDisponibles(
            Hotel hotel,
            LocalDate fechaEntrada,
            LocalDate fechaSalida)
    {
        List<Habitacion> disponibles =
                controlador.buscarHabitacionesDisponibles(
                        hotel,
                        fechaEntrada,
                        fechaSalida
                );

        if (disponibles.isEmpty())
        {
            System.out.println(
                    "No hay habitaciones disponibles para esas fechas."
            );

            return new ArrayList<>();
        }

        return seleccionarHabitaciones(
                disponibles
        );
    }


    private List<Habitacion> seleccionarHabitaciones(
            List<Habitacion> habitaciones)
    {
        List<Habitacion> seleccionadas =
                new ArrayList<>();

        if (habitaciones.isEmpty())
        {
            System.out.println(
                    "No hay habitaciones disponibles."
            );

            return seleccionadas;
        }

        System.out.println(
                "\nHabitaciones:"
        );

        habitaciones.forEach(
                System.out::println
        );

        System.out.println(
                "Introduce los IDs de las habitaciones."
        );

        System.out.println(
                "Introduce 0 cuando hayas terminado."
        );

        while (true)
        {
            int idHabitacion =
                    entrada.leerEntero(
                            "ID habitación: "
                    );

            if (idHabitacion == 0)
            {
                break;
            }

            Habitacion habitacion =
                    habitaciones.stream()
                            .filter(h ->
                                    h.getIdHabitacion()
                                            == idHabitacion)
                            .findFirst()
                            .orElse(null);

            if (habitacion == null)
            {
                System.out.println(
                        "Habitación no válida."
                );

                continue;
            }

            if (seleccionadas.contains(habitacion))
            {
                System.out.println(
                        "Esa habitación ya ha sido seleccionada."
                );

                continue;
            }

            seleccionadas.add(
                    habitacion
            );

            System.out.println(
                    "Habitación añadida a la reserva."
            );
        }

        return seleccionadas;
    }


    private EstadoReserva seleccionarEstado()
    {
        while (true)
        {
            System.out.println("""
                    
                    Estado de la reserva:
                    
                    1. CONFIRMADA
                    2. CANCELADA
                    3. PENDIENTE
                    
                    0. Cancelar
                    """);

            int opcion =
                    entrada.leerEntero(
                            "Selecciona estado: "
                    );

            EstadoReserva estado =
                    switch (opcion)
                    {
                        case 1 ->
                                EstadoReserva.CONFIRMADA;

                        case 2 ->
                                EstadoReserva.CANCELADA;

                        case 3 ->
                                EstadoReserva.PENDIENTE;

                        case 0 ->
                                null;

                        default ->
                        {
                            System.out.println(
                                    "Estado no válido."
                            );

                            yield null;
                        }
                    };

            if (estado != null || opcion == 0)
            {
                return estado;
            }
        }
    }


    private void mostrarReservas(
            List<Reserva> reservas)
    {
        if (reservas.isEmpty())
        {
            System.out.println(
                    "No se encontraron reservas."
            );

            return;
        }

        reservas.forEach(
                this::mostrarReserva
        );
    }


    private void mostrarReserva(
            Reserva reserva)
    {
        System.out.println("""
                
                ----------------------------------------
                """);

        System.out.println(reserva);

        System.out.println(
                "Cliente: "
                        + reserva.getCliente().getNombre()
                        + " "
                        + reserva.getCliente().getApellido()
        );

        System.out.println(
                "Hotel: "
                        + reserva.getHotel().getNombre()
        );

        System.out.println(
                "Habitaciones:"
        );

        reserva.getHabitaciones()
                .forEach(habitacion ->
                        System.out.println(
                                " - Habitación "
                                        + habitacion.getNumeroHabitacion()
                        )
                );

        System.out.println(
                "----------------------------------------"
        );
    }
}