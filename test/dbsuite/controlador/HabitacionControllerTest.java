package dbsuite.controlador;

import dbsuite.modelo.*;
import dbsuite.modelo.dao.DAOException;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HabitacionControllerTest
{
    @Test
    void habitacionNoDisponibleCuandoLasFechasSeSolapan() throws DAOException
    {
        Escenario escenario = new Escenario();

        boolean disponible =
                escenario.controller.estaHabitacionDisponible(
                        escenario.habitacion,
                        LocalDate.of(2026, 11, 12),
                        LocalDate.of(2026, 11, 14)
                );

        assertFalse(disponible);
    }

    @Test
    void habitacionDisponibleElDiaDelCheckout() throws DAOException
    {
        Escenario escenario = new Escenario();

        boolean disponible =
                escenario.controller.estaHabitacionDisponible(
                        escenario.habitacion,
                        LocalDate.of(2026, 11, 15),
                        LocalDate.of(2026, 11, 20)
                );

        assertTrue(disponible);
    }

    /**
     * Un hotel con una habitación ya reservada del 10 al 15 de noviembre.
     */
    private static class Escenario
    {
        private final ReservaDAOEnMemoria reservaDAO = new ReservaDAOEnMemoria();
        private final HabitacionDAOEnMemoria habitacionDAO =
                new HabitacionDAOEnMemoria(reservaDAO.getReservas());
        private final HabitacionController controller =
                new HabitacionController(habitacionDAO, reservaDAO);

        private final Hotel hotel = new Hotel(1, "Hotel Test", "Palma", "07001");
        private final Habitacion habitacion = new Suite(true, false, 1, 101, 2, 100.0);

        private Escenario() throws DAOException
        {
            controller.agregarHabitacion(hotel, habitacion);

            Cliente cliente = new Cliente(
                    1, "Leonhard", "Euler", "123456789",
                    "euler@test.com", "07001",
                    TipoDocumento.DNI, "12345678A"
            );

            Reserva reserva = new Reserva(
                    1, cliente, hotel,
                    LocalDate.of(2026, 11, 10),
                    LocalDate.of(2026, 11, 15),
                    2, 500.0, EstadoReserva.CONFIRMADA
            );
            reserva.setHabitaciones(List.of(habitacion));

            reservaDAO.agregar(reserva);
        }
    }
}
