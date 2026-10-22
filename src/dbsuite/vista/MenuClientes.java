package dbsuite.vista;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.Cliente;
import dbsuite.modelo.TipoDocumento;

import java.util.List;
import java.util.Scanner;

public class MenuClientes
{
    private final Controlador controlador;
    private final Entrada entrada;

    public MenuClientes(Controlador controlador, Scanner scanner)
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
                    
                    ╭───────────────────────────────╮
                    │      GESTIÓN DE CLIENTES      │
                    ╰───────────────────────────────╯
                    ╭───────────────────────────────╮
                    │ 1. Listar clientes            │
                    │ 2. Buscar cliente por ID      │
                    │ 3. Buscar por nombre/apellido │
                    │ 4. Añadir cliente             │
                    │ 5. Modificar cliente          │
                    │ 6. Eliminar cliente           │
                    │                               │
                    │ 0. Volver                     │
                    │                               │
                    ╰───────────────────────────────╯
                    """);

            opcion = entrada.leerEntero(
                    "Selecciona una opción: "
            );

            switch (opcion)
            {
                case 1 -> listarClientes();
                case 2 -> buscarClientePorId();
                case 3 -> buscarClientePorNombreApellido();
                case 4 -> agregarCliente();
                case 5 -> modificarCliente();
                case 6 -> eliminarCliente();
                case 0 -> { }
                default ->
                        System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    private void listarClientes()
    {
        List<Cliente> clientes =
                controlador.listarClientes();

        if (clientes.isEmpty())
        {
            System.out.println(
                    "No hay clientes registrados."
            );

            return;
        }

        clientes.forEach(System.out::println);
    }

    private void buscarClientePorId()
    {
        int id = entrada.leerEntero(
                "ID del cliente: "
        );

        Cliente cliente =
                controlador.buscarClientePorId(id);

        if (cliente == null)
        {
            System.out.println(
                    "Cliente no encontrado."
            );

            return;
        }

        System.out.println(cliente);
    }

    private void buscarClientePorNombreApellido()
    {
        String texto = entrada.leerTexto(
                "Nombre o apellido: "
        );

        List<Cliente> clientes =
                controlador.buscarClientePorNombreApellido(
                        texto
                );

        if (clientes.isEmpty())
        {
            System.out.println(
                    "No se encontraron clientes."
            );

            return;
        }

        clientes.forEach(System.out::println);
    }

    private void agregarCliente()
    {
        int id = entrada.leerEntero(
                "ID: "
        );

        String nombre = entrada.leerTexto(
                "Nombre: "
        );

        String apellido = entrada.leerTexto(
                "Apellido: "
        );

        String telefono = entrada.leerTexto(
                "Teléfono: "
        );

        String email = entrada.leerTexto(
                "Email: "
        );

        String codigoPostal = entrada.leerTexto(
                "Código postal: "
        );

        TipoDocumento tipoDocumento =
                leerTipoDocumento();

        String numeroDocumento = entrada.leerTexto(
                "Número de documento: "
        );

        Cliente cliente = new Cliente(
                id,
                nombre,
                apellido,
                telefono,
                email,
                codigoPostal,
                tipoDocumento,
                numeroDocumento
        );

        if (controlador.agregarCliente(cliente))
        {
            System.out.println(
                    "Cliente añadido correctamente."
            );
        }
        else
        {
            System.out.println(
                    "Ya existe un cliente con el ID " + id + "."
            );
        }
    }

    private void modificarCliente()
    {
        int id = entrada.leerEntero(
                "ID del cliente a modificar: "
        );

        Cliente clienteExistente =
                controlador.buscarClientePorId(id);

        if (clienteExistente == null)
        {
            System.out.println(
                    "Cliente no encontrado."
            );

            return;
        }

        String nombre = entrada.leerTexto(
                "Nuevo nombre: "
        );

        String apellido = entrada.leerTexto(
                "Nuevo apellido: "
        );

        String telefono = entrada.leerTexto(
                "Nuevo teléfono: "
        );

        String email = entrada.leerTexto(
                "Nuevo email: "
        );

        String codigoPostal = entrada.leerTexto(
                "Nuevo código postal: "
        );

        TipoDocumento tipoDocumento =
                leerTipoDocumento();

        String numeroDocumento = entrada.leerTexto(
                "Nuevo número de documento: "
        );

        Cliente nuevosDatos = new Cliente(
                id,
                nombre,
                apellido,
                telefono,
                email,
                codigoPostal,
                tipoDocumento,
                numeroDocumento
        );

        boolean modificado =
                controlador.modificarCliente(
                        id,
                        nuevosDatos
                );

        if (modificado)
        {
            System.out.println(
                    "Cliente modificado correctamente."
            );
        }
        else
        {
            System.out.println(
                    "No se pudo modificar el cliente."
            );
        }
    }

    private void eliminarCliente()
    {
        int id = entrada.leerEntero(
                "ID del cliente a eliminar: "
        );

        boolean eliminado =
                controlador.eliminarCliente(id);

        if (eliminado)
        {
            System.out.println(
                    "Cliente eliminado correctamente."
            );
        }
        else
        {
            System.out.println(
                    "Cliente no encontrado."
            );
        }
    }

    private TipoDocumento leerTipoDocumento()
    {
        while (true)
        {
            System.out.println("""
                    
                    Tipo de documento:
                    1. DNI
                    2. NIE
                    3. PASAPORTE
                    4. OTROS
                    """);

            int opcion = entrada.leerEntero(
                    "Selecciona tipo: "
            );

            switch (opcion)
            {
                case 1:
                    return TipoDocumento.DNI;

                case 2:
                    return TipoDocumento.NIE;

                case 3:
                    return TipoDocumento.PASAPORTE;

                case 4:
                    return TipoDocumento.OTROS;

                default:
                    System.out.println(
                            "Tipo de documento no válido."
                    );
            }
        }
    }
}
