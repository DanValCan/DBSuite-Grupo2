package dbsuite.vista;

import dbsuite.controlador.Controlador;

import java.util.Scanner;

public class Vista
{
    private final Scanner scanner;
    private final Controlador controlador;

    private final MenuClientes menuClientes;
    private final MenuHoteles menuHoteles;
    private final MenuHabitaciones menuHabitaciones;
    private final MenuReservas menuReservas;

    public Vista(Controlador controlador)
    {
        this.controlador = controlador;
        this.scanner = new Scanner(System.in);

        this.menuClientes = new MenuClientes(controlador, scanner);
        this.menuHoteles = new MenuHoteles(controlador, scanner);
        this.menuHabitaciones = new MenuHabitaciones(controlador, scanner);
        this.menuReservas = new MenuReservas(controlador, scanner);
    }

    public void iniciar()
    {
        int opcion;

        do
        {
            mostrarMenuPrincipal();

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion)
            {
                case 1 -> menuClientes.mostrar();
                case 2 -> menuHoteles.mostrar();
                case 3 -> menuHabitaciones.mostrar();
                case 4 -> menuReservas.mostrar();

                case 0 ->
                        System.out.println("Cerrando DBSuite...");

                default ->
                        System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        scanner.close();
    }

    private void mostrarMenuPrincipal()
    {
        System.out.println("""
                
                ╭──────────────────────────╮
                │       DBSUITE HOTEL      │
                ╰──────────────────────────╯
                ╭──────────────────────────╮
                │1. Gestión de clientes    │
                │2. Gestión de hoteles     │
                │3. Gestión de habitaciones│
                │4. Gestión de reservas    │
                │                          │
                │0. Salir                  │
                │                          │
                ╰──────────────────────────╯
                """);
    }

    private int leerEntero(String mensaje)
    {
        while (true)
        {
            System.out.print(mensaje);

            String entrada = scanner.nextLine();

            try
            {
                return Integer.parseInt(entrada);
            }
            catch (NumberFormatException e)
            {
                System.out.println("""
                                ╭───────────────────────────────────╮
                                │ Debes introducir un número válido │
                                ╰───────────────────────────────────╯
                                """);
            }
        }
    }
}
