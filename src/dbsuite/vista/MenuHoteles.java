package dbsuite.vista;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.Hotel;

import java.util.List;
import java.util.Scanner;

public class MenuHoteles
{
    private final Controlador controlador;
    private final Entrada entrada;

    public MenuHoteles(Controlador controlador, Scanner scanner)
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
                    
                    ╭──────────────────────────────╮
                    │      GESTIÓN DE HOTELES      │
                    ╰──────────────────────────────╯
                    ╭──────────────────────────────╮
                    │ 1. Listar hoteles            │
                    │ 2. Buscar hotel por ID       │
                    │ 3. Buscar hoteles por ciudad │
                    │ 4. Añadir hotel              │
                    │                              │
                    │ 0. Volver                    │
                    │                              │
                    ╰──────────────────────────────╯
                    """);

            opcion = entrada.leerEntero(
                    "Selecciona una opción: "
            );

            switch (opcion)
            {
                case 1 -> listarHoteles();
                case 2 -> buscarHotelPorId();
                case 3 -> buscarHotelesPorCiudad();
                case 4 -> agregarHotel();
                case 0 -> { }

                default ->
                        System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    private void listarHoteles()
    {
        List<Hotel> hoteles =
                controlador.listarHoteles();

        if (hoteles.isEmpty())
        {
            System.out.println(
                    "No hay hoteles registrados."
            );

            return;
        }

        hoteles.forEach(System.out::println);
    }

    private void buscarHotelPorId()
    {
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

            return;
        }

        System.out.println(hotel);
    }

    private void buscarHotelesPorCiudad()
    {
        String ciudad = entrada.leerTexto(
                "Ciudad: "
        );

        List<Hotel> hoteles =
                controlador.buscarHotelesPorCiudad(ciudad);

        if (hoteles.isEmpty())
        {
            System.out.println(
                    "No se encontraron hoteles en esa ciudad."
            );

            return;
        }

        hoteles.forEach(System.out::println);
    }

    private void agregarHotel()
    {
        int idHotel = entrada.leerEntero(
                "ID del hotel: "
        );

        if (controlador.buscarHotelPorId(idHotel) != null)
        {
            System.out.println(
                    "Ya existe un hotel con ese ID."
            );

            return;
        }

        String nombre = entrada.leerTexto(
                "Nombre del hotel: "
        );

        String ciudad = entrada.leerTexto(
                "Ciudad: "
        );

        String codigoPostal = entrada.leerTexto(
                "Código postal: "
        );

        Hotel hotel = new Hotel(
                idHotel,
                nombre,
                ciudad,
                codigoPostal
        );

        controlador.agregarHotel(hotel);

        System.out.println(
                "Hotel añadido correctamente."
        );
    }
}