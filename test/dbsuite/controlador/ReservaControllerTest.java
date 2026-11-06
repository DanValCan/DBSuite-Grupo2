package dbsuite.controlador;

import dbsuite.modelo.*;
import dbsuite.modelo.dao.DAOException;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ReservaControllerTest
{
    @Test
    void calcularImporteTresNoches() throws DAOException
    {
        Fixture fixture = new Fixture();

        double resultado =
                fixture.controller.calcularImporte(
                        LocalDate.of(2026, 11, 10),
                        LocalDate.of(2026, 11, 13),
                        List.of(fixture.habitacion)
                );

        assertEquals(300.0, resultado);
    }

    @Test
    void crearReservaValidaCalculaImporteYConfirmaReserva() throws Exception
    {
        Fixture fixture = new Fixture();

        Reserva reserva = fixture.controller.crearReserva(
                fixture.cliente,
                fixture.hotel,
                LocalDate.of(2026, 11, 10),
                LocalDate.of(2026, 11, 13),
                2,
                List.of(fixture.habitacion)
        );

        assertNotNull(reserva);
        assertEquals(1, reserva.getIdReserva());
        assertEquals(300.0, reserva.getImporteTotal());
        assertEquals(EstadoReserva.CONFIRMADA, reserva.getEstado());
        assertSame(reserva, fixture.controller.buscarReservaPorId(1));
    }

    @Test
    void crearReservaRechazaHabitacionesNulas() throws Exception
    {
        Fixture fixture = new Fixture();
        List<Habitacion> habitaciones =
                Arrays.asList(fixture.habitacion, null);

        Reserva reserva = fixture.controller.crearReserva(
                fixture.cliente,
                fixture.hotel,
                LocalDate.of(2026, 11, 10),
                LocalDate.of(2026, 11, 13),
                2,
                habitaciones
        );

        assertNull(reserva);
        assertTrue(fixture.controller.listarReservas().isEmpty());
    }

    @Test
    void crearReservaRechazaFechasInvalidas()
    {
        Fixture fixture = new Fixture();

        assertThrows(
                FechaReservaInvalidaException.class,
                () -> fixture.controller.crearReserva(
                        fixture.cliente,
                        fixture.hotel,
                        LocalDate.of(2026, 11, 13),
                        LocalDate.of(2026, 11, 10),
                        2,
                        List.of(fixture.habitacion)
                )
        );
    }

    @Test
    void modificarReservaIgnoraLaReservaActualYRecalculaImporte() throws Exception
    {
        Fixture fixture = new Fixture();
        Reserva creada = fixture.controller.crearReserva(
                fixture.cliente,
                fixture.hotel,
                LocalDate.of(2026, 11, 10),
                LocalDate.of(2026, 11, 13),
                2,
                List.of(fixture.habitacion)
        );

        Reserva nuevosDatos = new Reserva(
                creada.getIdReserva(),
                fixture.cliente,
                fixture.hotel,
                LocalDate.of(2026, 11, 10),
                LocalDate.of(2026, 11, 15),
                2,
                0.0,
                EstadoReserva.CONFIRMADA
        );
        nuevosDatos.setHabitaciones(List.of(fixture.habitacion));

        assertTrue(fixture.controller.modificarReserva(
                creada.getIdReserva(), nuevosDatos));
        assertEquals(
                500.0,
                fixture.controller.buscarReservaPorId(
                        creada.getIdReserva()).getImporteTotal()
        );
    }

    @Test
    void cancelarReservaEsIdempotenteYExigeUnaReservaExistente() throws Exception
    {
        Fixture fixture = new Fixture();
        Reserva creada = fixture.controller.crearReserva(
                fixture.cliente,
                fixture.hotel,
                LocalDate.of(2026, 11, 10),
                LocalDate.of(2026, 11, 13),
                2,
                List.of(fixture.habitacion)
        );

        assertTrue(fixture.controller.cancelarReserva(creada.getIdReserva()));
        assertFalse(fixture.controller.cancelarReserva(creada.getIdReserva()));
        assertThrows(
                ReservaNoEncontradaException.class,
                () -> fixture.controller.cancelarReserva(99)
        );
    }

    private static class Fixture
    {
        private final ClienteDAOEnMemoria clienteDAO = new ClienteDAOEnMemoria();
        private final HotelDAOEnMemoria hotelDAO = new HotelDAOEnMemoria();
        private final ReservaDAOEnMemoria reservaDAO = new ReservaDAOEnMemoria();
        private final HabitacionDAOEnMemoria habitacionDAO =
                new HabitacionDAOEnMemoria(reservaDAO.getReservas());

        private final Cliente cliente = new Cliente(
                1, "Leonhard", "Euler", "123456789",
                "euler@test.com", "07001",
                TipoDocumento.DNI, "12345678A"
        );
        private final Hotel hotel = new Hotel(
                1, "Hotel Test", "Palma", "07001"
        );
        private final Habitacion habitacion = new Suite(
                true, false, 1, 101, 2, 100.0
        );
        private final ReservaController controller;

        private Fixture()
        {
            clienteDAO.agregar(cliente);
            hotelDAO.agregar(hotel);
            hotel.agregarHabitacion(habitacion);

            HabitacionController habitacionController =
                    new HabitacionController(habitacionDAO, reservaDAO);

            controller = new ReservaController(
                    reservaDAO, clienteDAO, hotelDAO, habitacionController
            );
        }
    }
}
