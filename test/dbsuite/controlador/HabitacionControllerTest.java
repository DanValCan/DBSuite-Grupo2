package dbsuite.controlador;

import dbsuite.modelo.*;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HabitacionControllerTest
{
    @Test
    void habitacionNoDisponibleCuandoLasFechasSeSolapan()
    {
        Datos datos = new Datos();

        HabitacionController controller =
                new HabitacionController(datos);

        Hotel hotel = new Hotel(
                1,
                "Hotel Test",
                "Palma",
                "07001"
        );

        Habitacion habitacion = new Suite(
                true,
                false,
                1,
                101,
                2,
                100.0
        );

        controller.agregarHabitacion(
                hotel,
                habitacion
        );

        Cliente cliente = new Cliente(
                1,
                "Leonhard",
                "Euler",
                "123456789",
                "euler@test.com",
                "07001",
                TipoDocumento.DNI,
                "12345678A"
        );

        Reserva reserva = new Reserva(
                1,
                cliente,
                hotel,
                LocalDate.of(2026, 11, 10),
                LocalDate.of(2026, 11, 15),
                2,
                500.0,
                EstadoReserva.CONFIRMADA
        );

        reserva.setHabitaciones(List.of(habitacion));
        datos.agregarReserva(reserva);

        boolean disponible =
                controller.estaHabitacionDisponible(
                        habitacion,
                        LocalDate.of(2026, 11, 12),
                        LocalDate.of(2026, 11, 14)
                );

        assertFalse(disponible);
    }

    @Test
    void habitacionDisponibleElDiaDelCheckout()
    {
        Datos datos = new Datos();

        HabitacionController controller =
                new HabitacionController(datos);

        Hotel hotel = new Hotel(
                1,
                "Hotel Test",
                "Palma",
                "07001"
        );

        Habitacion habitacion = new Suite(
                true,
                false,
                1,
                101,
                2,
                100.0
        );

        controller.agregarHabitacion(
                hotel,
                habitacion
        );

        Cliente cliente = new Cliente(
                1,
                "Leonhard",
                "Euler",
                "123456789",
                "euler@test.com",
                "07001",
                TipoDocumento.DNI,
                "12345678A"
        );

        Reserva reserva = new Reserva(
                1,
                cliente,
                hotel,
                LocalDate.of(2026, 11, 10),
                LocalDate.of(2026, 11, 15),
                2,
                500.0,
                EstadoReserva.CONFIRMADA
        );

        reserva.setHabitaciones(List.of(habitacion));
        datos.agregarReserva(reserva);

        boolean disponible =
                controller.estaHabitacionDisponible(
                        habitacion,
                        LocalDate.of(2026, 11, 15),
                        LocalDate.of(2026, 11, 20)
                );

        assertTrue(disponible);
    }
}
