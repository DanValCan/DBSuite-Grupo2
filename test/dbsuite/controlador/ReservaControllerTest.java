package dbsuite.controlador;

import dbsuite.modelo.*;
import dbsuite.modelo.dao.implementaciones.ClientesDAO;
import dbsuite.modelo.dao.implementaciones.HabitacionesDAO;
import dbsuite.modelo.dao.implementaciones.HotelesDAO;
import dbsuite.modelo.dao.implementaciones.ReservasDAO;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests de ReservaController")
class ReservaControllerTest {

    private Datos datos;
    private ReservaController reservaController;
    private ClienteController clienteController;
    private HotelController hotelController;
    private HabitacionController habitacionController;

    private Cliente cliente;
    private Hotel hotel;
    private Suite suite;

    private LocalDate entrada;
    private LocalDate salida;

    @BeforeEach
    void setUp() {

        datos = new Datos();

        reservaController = new ReservaController(datos);
        clienteController = new ClienteController(datos);
        hotelController = new HotelController(datos);
        habitacionController = new HabitacionController(datos);

        entrada = LocalDate.of(2030, 6, 10);
        salida = LocalDate.of(2030, 6, 15);

        crearCliente();
        crearHotel();
        crearHabitacion();
    }

    private void crearCliente() {

        String identificador = UUID.randomUUID()
                .toString()
                .substring(0, 8);

        cliente = new Cliente(
                "ClienteTest",
                "Reservas",
                "600000000",
                identificador + "@test.com",
                "28001",
                TipoDocumento.DNI,
                identificador
        );

        assertTrue(clienteController.agregarCliente(cliente));

        // Recuperamos el cliente con el ID generado por MySQL.
        cliente = clienteController.buscarClientePorId(
                cliente.getIdCliente()
        );
    }

    private void crearHotel() {

        String identificador = UUID.randomUUID()
                .toString()
                .substring(0, 8);

        hotel = new Hotel(
                "HotelTest" + identificador,
                "Madrid",
                "28001"
        );

        hotelController.agregarHotel(hotel);

        // Recuperamos el hotel con su ID generado.
        hotel = hotelController.buscarHotelPorId(hotel.getIdHotel());
    }

    private void crearHabitacion() {

        suite = new Suite(
                true,
                false,
                901,
                2,
                100.0,
                hotel.getIdHotel()
        );

        assertTrue(habitacionController.agregarHabitacion(hotel, suite));

        // Recuperamos la habitación con su ID generado.
        List<Habitacion> habitaciones =
                habitacionController.listarHabitaciones(hotel);

        suite = habitaciones.stream()
                .filter(h -> h.getNumeroHabitacion() == 901)
                .map(h -> (Suite) h)
                .findFirst()
                .orElseThrow();
    }

    @AfterEach
    void tearDown() {

        // Eliminar las reservas del cliente de prueba.
        ReservasDAO reservasDAO = new ReservasDAO();

        if (cliente != null) {
            List<Reserva> reservas =
                    reservaController.buscarReservasPorCliente(cliente.getIdCliente());

            for (Reserva reserva : reservas) {
                reservasDAO.eliminarReserva(reserva.getIdReserva());
            }
        }

        // Eliminar la habitación de prueba.
        if (suite != null) {
            HabitacionesDAO habitacionesDAO = new HabitacionesDAO();
            habitacionesDAO.eliminarHabitacion(suite.getIdHabitacion());
        }

        // Eliminar el hotel temporal.
        if (hotel != null) {
            HotelesDAO hotelesDAO = new HotelesDAO();
            hotelesDAO.eliminarHotel(hotel.getIdHotel());
        }

        // Eliminar el cliente temporal.
        if (cliente != null) {
            ClientesDAO clientesDAO = new ClientesDAO();
            clientesDAO.eliminarCliente(cliente.getIdCliente());
        }
    }

    @Test
    @DisplayName("Crear una reserva correctamente")
    void crearReservaCorrectamente() throws Exception {

        Reserva reserva = reservaController.crearReserva(
                cliente,
                entrada,
                salida,
                2,
                List.of(suite)
        );

        assertNotNull(reserva);
        assertTrue(reserva.getIdReserva() > 0);
        assertEquals(cliente.getIdCliente(), reserva.getIdCliente());
        assertEquals(EstadoReserva.CONFIRMADA, reserva.getEstado());
        assertEquals(500.0, reserva.getImporteTotal(), 0.01);
    }

    @Test
    @DisplayName("Rechazar fechas inválidas")
    void rechazarFechasInvalidas() {

        assertThrows(
                FechaReservaInvalidaException.class,
                () -> reservaController.crearReserva(
                        cliente,
                        salida,
                        entrada,
                        2,
                        List.of(suite)
                )
        );
    }

    @Test
    @DisplayName("Rechazar una habitación ocupada")
    void rechazarHabitacionOcupada() throws Exception {

        Reserva primera = reservaController.crearReserva(
                cliente,
                entrada,
                salida,
                2,
                List.of(suite)
        );

        assertNotNull(primera);

        assertThrows(
                HabitacionNoDisponibleException.class,
                () -> reservaController.crearReserva(
                        cliente,
                        entrada.plusDays(1),
                        salida.plusDays(1),
                        2,
                        List.of(suite)
                )
        );
    }

    @Test
    @DisplayName("Rechazar capacidad insuficiente")
    void rechazarCapacidadInsuficiente() throws FechaReservaInvalidaException, HabitacionNoDisponibleException {

        assertNull(
                reservaController.crearReserva(
                        cliente,
                        entrada,
                        salida,
                        3,
                        List.of(suite)
                )
        );
    }

    @Test
    @DisplayName("Rechazar habitaciones duplicadas")
    void rechazarHabitacionesDuplicadas() throws FechaReservaInvalidaException, HabitacionNoDisponibleException {

        assertNull(
                reservaController.crearReserva(
                        cliente,
                        entrada,
                        salida,
                        2,
                        List.of(suite, suite)
                )
        );
    }

    @Test
    @DisplayName("Cancelar una reserva correctamente")
    void cancelarReservaCorrectamente() throws Exception {

        Reserva reserva = reservaController.crearReserva(
                cliente,
                entrada,
                salida,
                2,
                List.of(suite)
        );

        assertNotNull(reserva);

        assertTrue(
                reservaController.cancelarReserva(reserva.getIdReserva())
        );

        Reserva cancelada = reservaController.buscarReservaPorId(
                reserva.getIdReserva()
        );

        assertEquals(EstadoReserva.CANCELADA, cancelada.getEstado());
    }

    @Test
    @DisplayName("No cancelar dos veces una reserva")
    void noCancelarReservaDosVeces() throws Exception {

        Reserva reserva = reservaController.crearReserva(
                cliente,
                entrada,
                salida,
                2,
                List.of(suite)
        );

        assertNotNull(reserva);

        assertTrue(reservaController.cancelarReserva(reserva.getIdReserva()));

        assertFalse(reservaController.cancelarReserva(reserva.getIdReserva()));
    }

    @Test
    @DisplayName("Buscar una reserva por ID")
    void buscarReservaPorId() throws Exception {

        Reserva creada = reservaController.crearReserva(
                cliente,
                entrada,
                salida,
                2,
                List.of(suite)
        );

        assertNotNull(creada);

        Reserva encontrada = reservaController.buscarReservaPorId(
                creada.getIdReserva()
        );

        assertNotNull(encontrada);
        assertEquals(creada.getIdReserva(), encontrada.getIdReserva());
    }

    @Test
    @DisplayName("Lanzar excepción al cancelar una reserva inexistente")
    void cancelarReservaInexistente() {

        assertThrows(
                ReservaNoEncontradaException.class,
                () -> reservaController.cancelarReserva(-1)
        );
    }

    @Test
    @DisplayName("Liberar habitación al cancelar una reserva")
    void habitacionDisponibleTrasCancelar() throws Exception {

        Reserva primera = reservaController.crearReserva(
                cliente,
                entrada,
                salida,
                2,
                List.of(suite)
        );

        assertNotNull(primera);

        assertTrue(
                reservaController.cancelarReserva(primera.getIdReserva())
        );

        Reserva segunda = reservaController.crearReserva(
                cliente,
                entrada,
                salida,
                2,
                List.of(suite)
        );

        assertNotNull(segunda);
    }

    @Test
    @DisplayName("Listar reservas")
    void listarReservas() throws Exception {

        Reserva creada = reservaController.crearReserva(
                cliente,
                entrada,
                salida,
                2,
                List.of(suite)
        );

        assertNotNull(creada);

        assertTrue(
                reservaController.listarReservas().stream()
                        .anyMatch(r -> r.getIdReserva() == creada.getIdReserva())
        );
    }

    @Test
    @DisplayName("Buscar reservas por cliente")
    void buscarReservasPorCliente() throws Exception {

        Reserva creada = reservaController.crearReserva(
                cliente,
                entrada,
                salida,
                2,
                List.of(suite)
        );

        assertNotNull(creada);

        assertTrue(
                reservaController.buscarReservasPorCliente(cliente.getIdCliente())
                        .stream()
                        .anyMatch(r -> r.getIdReserva() == creada.getIdReserva())
        );
    }

    @Test
    @DisplayName("Modificar una reserva manteniendo su habitación")
    void modificarReservaCorrectamente() throws Exception {

        Reserva reserva = reservaController.crearReserva(
                cliente,
                entrada,
                salida,
                2,
                List.of(suite)
        );

        assertNotNull(reserva);

        Reserva nuevosDatos = new Reserva(
                reserva.getIdReserva(),
                cliente.getIdCliente(),
                entrada.plusDays(1),
                salida.plusDays(1),
                2,
                0,
                EstadoReserva.CONFIRMADA
        );

        Reserva modificada = reservaController.modificarReserva(
                reserva.getIdReserva(),
                nuevosDatos,
                List.of(suite)
        );

        assertNotNull(modificada);
        assertEquals(entrada.plusDays(1), modificada.getFechaEntrada());
        assertEquals(salida.plusDays(1), modificada.getFechaSalida());

        assertEquals(100.0, suite.getPrecioPorNoche(), 0.01);
        assertEquals(5, ChronoUnit.DAYS.between(
                entrada.plusDays(1),
                salida.plusDays(1)
        ));
       
        assertEquals(500.0, modificada.getImporteTotal(), 0.01);
    }
}
