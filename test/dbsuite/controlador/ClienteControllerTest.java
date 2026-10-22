package dbsuite.controlador;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.Datos;
import dbsuite.modelo.TipoDocumento;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ClienteControllerTest
{
    @Test
    void rechazaUnClienteConIdDuplicado()
    {
        Datos datos = new Datos();
        ClienteController controller = new ClienteController(datos);
        Cliente original = crearCliente(1, "Ada");
        Cliente duplicado = crearCliente(1, "Grace");

        assertTrue(controller.agregarCliente(original));
        assertFalse(controller.agregarCliente(duplicado));
        assertEquals(1, controller.listarClientes().size());
        assertSame(original, controller.buscarClientePorId(1));
    }

    @Test
    void aceptaClientesConIdsDistintos()
    {
        Datos datos = new Datos();
        ClienteController controller = new ClienteController(datos);

        assertTrue(controller.agregarCliente(crearCliente(1, "Ada")));
        assertTrue(controller.agregarCliente(crearCliente(2, "Grace")));
        assertEquals(2, controller.listarClientes().size());
    }

    private Cliente crearCliente(int id, String nombre)
    {
        return new Cliente(
                id,
                nombre,
                "Lovelace",
                "123456789",
                nombre.toLowerCase() + "@test.com",
                "07001",
                TipoDocumento.DNI,
                "12345678A"
        );
    }
}
