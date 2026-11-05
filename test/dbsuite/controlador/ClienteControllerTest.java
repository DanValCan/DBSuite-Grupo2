/*
package dbsuite.controlador;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.TipoDocumento;
import org.junit.jupiter.api.*;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests de ClienteController")
class ClienteControllerTest
{
    private Controlador controlador;
    private String marca;

    @BeforeEach
    void setUp()
    {
        controlador = new Controlador();

        // Identificador único para evitar coincidencias con otros registros
        marca = "JUnit" + UUID.randomUUID().toString().substring(0, 8);
    }

    @AfterEach
    void tearDown()
    {
        // Eliminar los clientes creados durante el test
        List<Cliente> clientes =
                controlador.buscarClientePorNombreApellido(marca);

        for (Cliente cliente : clientes)
        {
            controlador.eliminarCliente(cliente.getIdCliente());
        }
    }

    private Cliente crearCliente()
    {
        return new Cliente(
                marca,
                "Prueba",
                "600123456",
                "test" + marca + "@test.com",
                "28001",
                TipoDocumento.DNI,
                marca.substring(4, 12) + "A"
        );
    }

    private Cliente registrarCliente()
    {
        Cliente cliente = crearCliente();

        assertTrue(controlador.agregarCliente(cliente));

        List<Cliente> encontrados =
                controlador.buscarClientePorNombreApellido(marca);

        assertFalse(encontrados.isEmpty());

        return encontrados.get(0);
    }

    @Test
    @DisplayName("Añadir cliente correctamente")
    void agregarCliente()
    {
        Cliente cliente = crearCliente();

        boolean resultado = controlador.agregarCliente(cliente);

        assertTrue(resultado);

        List<Cliente> encontrados =
                controlador.buscarClientePorNombreApellido(marca);

        assertFalse(encontrados.isEmpty());
        assertEquals(marca, encontrados.get(0).getNombre());
    }

    @Test
    @DisplayName("Listar clientes correctamente")
    void listarClientes()
    {
        Cliente registrado = registrarCliente();

        List<Cliente> clientes = controlador.listarClientes();

        assertNotNull(clientes);

        assertTrue(
                clientes.stream().anyMatch(
                        c -> c.getIdCliente() == registrado.getIdCliente()
                )
        );
    }

    @Test
    @DisplayName("Buscar cliente existente por ID")
    void buscarClienteExistente()
    {
        Cliente registrado = registrarCliente();

        Cliente encontrado =
                controlador.buscarClientePorId(registrado.getIdCliente());

        assertNotNull(encontrado);
        assertEquals(registrado.getIdCliente(), encontrado.getIdCliente());
        assertEquals(marca, encontrado.getNombre());
    }

    @Test
    @DisplayName("Buscar cliente inexistente por ID")
    void buscarClienteInexistente()
    {
        Cliente encontrado = controlador.buscarClientePorId(-1);

        assertNull(encontrado);
    }

    @Test
    @DisplayName("Buscar cliente por nombre")
    void buscarClientePorNombre()
    {
        registrarCliente();

        List<Cliente> encontrados =
                controlador.buscarClientePorNombreApellido(marca);

        assertFalse(encontrados.isEmpty());
        assertEquals(marca, encontrados.get(0).getNombre());
    }

    @Test
    @DisplayName("Modificar cliente correctamente")
    void modificarCliente()
    {
        Cliente registrado = registrarCliente();

        Cliente nuevosDatos = new Cliente(
                registrado.getIdCliente(),
                "NombreModificado",
                "ApellidoModificado",
                "611111111",
                "modificado" + marca + "@test.com",
                "08001",
                TipoDocumento.NIE,
                "X" + marca.substring(4, 12)
        );

        boolean resultado = controlador.modificarCliente(nuevosDatos);

        assertTrue(resultado);

        Cliente actualizado =
                controlador.buscarClientePorId(registrado.getIdCliente());

        assertNotNull(actualizado);
        assertEquals("NombreModificado", actualizado.getNombre());
        assertEquals("ApellidoModificado", actualizado.getApellido());
        assertEquals("611111111", actualizado.getTelefono());
        assertEquals("modificado" + marca + "@test.com", actualizado.getEmail());
        assertEquals(TipoDocumento.NIE, actualizado.getTipoDocumento());
    }

    @Test
    @DisplayName("Eliminar cliente correctamente")
    void eliminarCliente()
    {
        Cliente registrado = registrarCliente();

        boolean resultado =
                controlador.eliminarCliente(registrado.getIdCliente());

        assertTrue(resultado);

        Cliente eliminado =
                controlador.buscarClientePorId(registrado.getIdCliente());

        assertNull(eliminado);
    }

    @Test
    @DisplayName("Eliminar cliente inexistente")
    void eliminarClienteInexistente()
    {
        boolean resultado = controlador.eliminarCliente(-1);

        assertFalse(resultado);
    }
}
*/