package dbsuite.controlador;

import dbsuite.modelo.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class IntegridadDatosTest
{
    @Test
    void lasColeccionesPublicasSonDeSoloLectura()
    {
        Datos datos = new Datos();
        Cliente cliente = crearCliente();
        Hotel hotel = crearHotel();
        Habitacion habitacion = crearHabitacion();
        Reserva reserva = crearReserva(cliente, hotel, habitacion);

        datos.agregarCliente(cliente);
        datos.agregarHotel(hotel);
        datos.agregarReserva(reserva);
        hotel.agregarHabitacion(habitacion);

        assertAll(
                () -> assertThrows(
                        UnsupportedOperationException.class,
                        () -> datos.getClientes().clear()
                ),
                () -> assertThrows(
                        UnsupportedOperationException.class,
                        () -> datos.getReservas().clear()
                ),
                () -> assertThrows(
                        UnsupportedOperationException.class,
                        () -> hotel.getHabitaciones().clear()
                ),
                () -> assertThrows(
                        UnsupportedOperationException.class,
                        () -> reserva.getHabitaciones().clear()
                )
        );
    }

    @Test
    void noEliminaEntidadesReferenciadasPorUnaReserva()
    {
        Datos datos = new Datos();
        Cliente cliente = crearCliente();
        Hotel hotel = crearHotel();
        Habitacion habitacion = crearHabitacion();
        Reserva reserva = crearReserva(cliente, hotel, habitacion);

        datos.agregarCliente(cliente);
        datos.agregarHotel(hotel);
        datos.agregarReserva(reserva);
        hotel.agregarHabitacion(habitacion);

        ClienteController clienteController =
                new ClienteController(datos);
        HabitacionController habitacionController =
                new HabitacionController(datos);

        assertFalse(clienteController.eliminarCliente(cliente.getIdCliente()));
        assertFalse(habitacionController.eliminarHabitacion(
                hotel,
                habitacion.getIdHabitacion()
        ));
        assertSame(cliente, clienteController.buscarClientePorId(1));
        assertSame(
                habitacion,
                habitacionController.buscarHabitacionPorId(hotel, 1)
        );
    }

    @Test
    void eliminaEntidadesSinReferencias()
    {
        Datos datos = new Datos();
        Cliente cliente = crearCliente();
        Hotel hotel = crearHotel();
        Habitacion habitacion = crearHabitacion();

        datos.agregarCliente(cliente);
        datos.agregarHotel(hotel);
        hotel.agregarHabitacion(habitacion);

        ClienteController clienteController =
                new ClienteController(datos);
        HabitacionController habitacionController =
                new HabitacionController(datos);

        assertTrue(clienteController.eliminarCliente(cliente.getIdCliente()));
        assertTrue(habitacionController.eliminarHabitacion(
                hotel,
                habitacion.getIdHabitacion()
        ));
        assertNull(habitacion.getHotel());
    }

    private Cliente crearCliente()
    {
        return new Cliente(
                1,
                "Leonhard",
                "Euler",
                "123456789",
                "euler@test.com",
                "07001",
                TipoDocumento.DNI,
                "12345678A"
        );
    }

    private Hotel crearHotel()
    {
        return new Hotel(1, "Hotel Test", "Palma", "07001");
    }

    private Habitacion crearHabitacion()
    {
        return new Suite(true, false, 1, 101, 2, 100.0);
    }

    private Reserva crearReserva(
            Cliente cliente,
            Hotel hotel,
            Habitacion habitacion)
    {
        Reserva reserva = new Reserva(
                1,
                cliente,
                hotel,
                LocalDate.of(2026, 11, 10),
                LocalDate.of(2026, 11, 13),
                2,
                300.0,
                EstadoReserva.CONFIRMADA
        );
        reserva.setHabitaciones(List.of(habitacion));
        return reserva;
    }
}
