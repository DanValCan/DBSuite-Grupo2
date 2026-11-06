package dbsuite.controlador;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.TipoDocumento;
import dbsuite.modelo.dao.DAOException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ClienteControllerTest
{
    @Test
    void asignaUnIdAlAgregarUnCliente() throws DAOException
    {
        ClienteController controller = crearController();
        Cliente cliente = crearCliente("Ada", "11111111A");

        assertTrue(controller.agregarCliente(cliente));
        assertEquals(1, cliente.getIdCliente());
        assertEquals(1, controller.listarClientes().size());
        assertSame(cliente, controller.buscarClientePorId(1));
    }

    @Test
    void rechazaUnClienteConDocumentoDuplicado() throws DAOException
    {
        ClienteController controller = crearController();

        controller.agregarCliente(crearCliente("Ada", "11111111A"));

        assertThrows(
                DAOException.class,
                () -> controller.agregarCliente(crearCliente("Grace", "11111111A"))
        );
        assertEquals(1, controller.listarClientes().size());
    }

    @Test
    void aceptaClientesConDocumentosDistintos() throws DAOException
    {
        ClienteController controller = crearController();

        assertTrue(controller.agregarCliente(crearCliente("Ada", "11111111A")));
        assertTrue(controller.agregarCliente(crearCliente("Grace", "22222222B")));
        assertEquals(2, controller.listarClientes().size());
    }

    private ClienteController crearController()
    {
        return new ClienteController(
                new ClienteDAOEnMemoria(),
                new ReservaDAOEnMemoria()
        );
    }

    private Cliente crearCliente(String nombre, String documento)
    {
        return new Cliente(
                0,
                nombre,
                "Lovelace",
                "123456789",
                nombre.toLowerCase() + "@test.com",
                "07001",
                TipoDocumento.DNI,
                documento
        );
    }
}
