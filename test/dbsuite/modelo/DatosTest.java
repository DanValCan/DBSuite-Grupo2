package dbsuite.modelo;

import static org.junit.jupiter.api.Assertions.*;

class DatosTest {

    @org.junit.jupiter.api.Test
    void agregarReserva() {

        Datos datos = new Datos();

        Reserva reserva = new Reserva(
                1,
                java.time.LocalDate.of(2026, 10, 25),
                java.time.LocalDate.of(2026, 10, 27),
                2,
                170.0,
                EstadoReserva.CONFIRMADA
        );

        datos.agregarReserva(reserva);

        assertSame(reserva, datos.buscarReservaPorId(1));
    }

    @org.junit.jupiter.api.Test
    void cancelarReserva() {

        Datos datos = new Datos();

        Reserva reserva = new Reserva(
                1,
                java.time.LocalDate.of(2026, 10, 25),
                java.time.LocalDate.of(2026, 10, 27),
                2,
                170.0,
                EstadoReserva.CONFIRMADA
        );

        datos.agregarReserva(reserva);

        datos.cancelarReserva(1);

        assertEquals(EstadoReserva.CANCELADA, reserva.getEstado());
    }
    @org.junit.jupiter.api.Test
    void reservaConFechasIncorrectas() {

        Datos datos = new Datos();

        Reserva reserva = new Reserva(
                2,
                java.time.LocalDate.of(2026, 10, 27),
                java.time.LocalDate.of(2026, 10, 25),
                2,
                170.0,
                EstadoReserva.CONFIRMADA
        );

        assertThrows(IllegalArgumentException.class, () -> {
            datos.agregarReserva(reserva);
        });
    }

    @org.junit.jupiter.api.Test
    void reservaSuperaCapacidadHabitacion() {

        dbsuite.controlador.Controlador controlador =
                new dbsuite.controlador.Controlador();

        controlador.agregarHotel(1, "Hotel Prueba", "Barcelona", "08001");

        controlador.crearHabitacion(
                1, 3, 1, 101, 2, 85.0, true, false
        );

        controlador.agregarCliente(
                1, "Juan", "García", "Calle Mayor 10",
                "600123456", "juan@ejemplo.com", "08001",
                TipoDocumento.DNI, "12345678Z"
        );

        assertThrows(CapacidadHabitacionException.class, () -> {
            controlador.agregarReserva(
                    1, 1, 1, 1,
                    java.time.LocalDate.of(2026, 10, 25),
                    java.time.LocalDate.of(2026, 10, 27),
                    3,
                    EstadoReserva.CONFIRMADA
            );
        });
    }

}