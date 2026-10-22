package dbsuite.controlador;

import dbsuite.modelo.*;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ReservaControllerTest
{
    @Test
    void calcularImporteTresNoches()
    {
        Datos datos = new Datos();

        ReservaController controller =
                new ReservaController(datos);

        Habitacion habitacion =
                new Suite(
                        true,
                        false,
                        1,
                        101,
                        2,
                        100.0
                );

        List<Habitacion> habitaciones =
                List.of(habitacion);

        LocalDate entrada =
                LocalDate.of(2026, 11, 10);

        LocalDate salida =
                LocalDate.of(2026, 11, 13);

        double resultado =
                controller.calcularImporte(
                        entrada,
                        salida,
                        habitaciones
                );

        assertEquals(
                300.0,
                resultado
        );
    }

    @Test
    void crearReservaValidaCalculaImporteYConfirmaReserva()
            throws Exception
    {
        Fixture fixture = new Fixture();

        boolean creada = fixture.controller.crearReserva(
                1,
                fixture.cliente,
                fixture.hotel,
                LocalDate.of(2026, 11, 10),
                LocalDate.of(2026, 11, 13),
                2,
                List.of(fixture.habitacion)
        );

        Reserva reserva = fixture.controller.buscarReservaPorId(1);

        assertTrue(creada);
        assertNotNull(reserva);
        assertEquals(300.0, reserva.getImporteTotal());
        assertEquals(EstadoReserva.CONFIRMADA, reserva.getEstado());
    }

    @Test
    void crearReservaRechazaHabitacionesNulas()
            throws Exception
    {
        Fixture fixture = new Fixture();
        List<Habitacion> habitaciones =
                Arrays.asList(fixture.habitacion, null);

        boolean creada = fixture.controller.crearReserva(
                1,
                fixture.cliente,
                fixture.hotel,
                LocalDate.of(2026, 11, 10),
                LocalDate.of(2026, 11, 13),
                2,
                habitaciones
        );

        assertFalse(creada);
        assertTrue(fixture.datos.getReservas().isEmpty());
    }

    @Test
    void crearReservaRechazaFechasInvalidas()
    {
        Fixture fixture = new Fixture();

        assertThrows(
                FechaReservaInvalidaException.class,
                () -> fixture.controller.crearReserva(
                        1,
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
    void modificarReservaIgnoraLaReservaActualYRecalculaImporte()
            throws Exception
    {
        Fixture fixture = new Fixture();
        fixture.controller.crearReserva(
                1,
                fixture.cliente,
                fixture.hotel,
                LocalDate.of(2026, 11, 10),
                LocalDate.of(2026, 11, 13),
                2,
                List.of(fixture.habitacion)
        );

        Reserva nuevosDatos = new Reserva(
                1,
                fixture.cliente,
                fixture.hotel,
                LocalDate.of(2026, 11, 10),
                LocalDate.of(2026, 11, 15),
                2,
                0.0,
                EstadoReserva.CONFIRMADA
        );
        nuevosDatos.setHabitaciones(List.of(fixture.habitacion));

        assertTrue(fixture.controller.modificarReserva(1, nuevosDatos));
        assertEquals(
                500.0,
                fixture.controller.buscarReservaPorId(1).getImporteTotal()
        );
    }

    @Test
    void cancelarReservaEsIdempotenteYExigeUnaReservaExistente()
            throws Exception
    {
        Fixture fixture = new Fixture();
        fixture.controller.crearReserva(
                1,
                fixture.cliente,
                fixture.hotel,
                LocalDate.of(2026, 11, 10),
                LocalDate.of(2026, 11, 13),
                2,
                List.of(fixture.habitacion)
        );

        assertTrue(fixture.controller.cancelarReserva(1));
        assertFalse(fixture.controller.cancelarReserva(1));
        assertThrows(
                ReservaNoEncontradaException.class,
                () -> fixture.controller.cancelarReserva(99)
        );
    }

    private static class Fixture
    {
        private final Datos datos = new Datos();
        private final Cliente cliente = new Cliente(
                1,
                "Leonhard",
                "Euler",
                "123456789",
                "euler@test.com",
                "07001",
                TipoDocumento.DNI,
                "12345678A"
        );
        private final Hotel hotel = new Hotel(
                1,
                "Hotel Test",
                "Palma",
                "07001"
        );
        private final Habitacion habitacion = new Suite(
                true,
                false,
                1,
                101,
                2,
                100.0
        );
        private final ReservaController controller;

        private Fixture()
        {
            datos.agregarCliente(cliente);
            datos.agregarHotel(hotel);
            hotel.agregarHabitacion(habitacion);
            controller = new ReservaController(datos);
        }
    }
}
