package dbsuite.controlador;

import dbsuite.modelo.*;
import dbsuite.modelo.dao.implementaciones.HotelesDAO;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests de Habitaciones")
class HabitacionControllerTest {

    private Controlador controlador;
    private Hotel hotel;
    private HotelesDAO hotelesDAO;
    private Suite suite;
    private DobleTerraza dobleTerraza;
    private DobleVistaMar dobleVistaMar;

    @BeforeEach
    void setUp() {
        controlador = new Controlador();

        // Crear un hotel temporal en la base de datos.
        hotel = new Hotel("HotelTemporal", "Pruebalandia", "00000");
        hotelesDAO = new HotelesDAO();
        hotelesDAO.agregarHotel(hotel);
        assertTrue(hotel.getIdHotel() > 0, "El hotel no ha recibido un ID válido");

        // Crear habitaciones temporales.
        suite = new Suite(true, false, 901, 2, 150.0, hotel.getIdHotel());
        dobleTerraza = new DobleTerraza(true, true, 902, 2, 100.0, hotel.getIdHotel());
        dobleVistaMar = new DobleVistaMar(true, false, 903, 3, 120.0, hotel.getIdHotel());
    }

    @AfterEach
    void tearDown() {
        // Eliminar todas las habitaciones del hotel temporal.
        List<Habitacion> habitaciones = controlador.listarHabitaciones(hotel);

        for (Habitacion habitacion : habitaciones) {
            controlador.eliminarHabitacion(habitacion.getIdHabitacion());
        }

        // Eliminar el hotel temporal de la base de datos.
        HotelesDAO hotelesDAO = new HotelesDAO();
        hotelesDAO.eliminarHotel(hotel.getIdHotel());
    }

    @Test
    @DisplayName("Agregar una habitación")
    void agregarHabitacion() {
        assertTrue(controlador.agregarHabitacion(hotel, suite));

        List<Habitacion> habitaciones = controlador.listarHabitaciones(hotel);

        assertTrue(habitaciones.stream()
                .anyMatch(h -> h.getNumeroHabitacion() == 901));
    }

    @Test
    @DisplayName("Listar habitaciones de un hotel")
    void listarHabitaciones() {
        controlador.agregarHabitacion(hotel, suite);
        controlador.agregarHabitacion(hotel, dobleTerraza);

        List<Habitacion> habitaciones = controlador.listarHabitaciones(hotel);

        assertEquals(2, habitaciones.size());
    }

    @Test
    @DisplayName("Buscar una habitación por ID")
    void buscarHabitacionPorId() {
        controlador.agregarHabitacion(hotel, suite);

        Habitacion habitacion = controlador.listarHabitaciones(hotel)
                .stream()
                .filter(h -> h.getNumeroHabitacion() == 901)
                .findFirst()
                .orElseThrow();

        Habitacion resultado = controlador.buscarHabitacionPorId(
                habitacion.getIdHabitacion());

        assertNotNull(resultado);
        assertInstanceOf(Suite.class, resultado);
    }

    @Test
    @DisplayName("Buscar una habitación inexistente")
    void buscarHabitacionInexistente() {
        assertNull(controlador.buscarHabitacionPorId(-1));
    }

    @Test
    @DisplayName("Eliminar una habitación")
    void eliminarHabitacion() {
        controlador.agregarHabitacion(hotel, suite);

        Habitacion habitacion = controlador.listarHabitaciones(hotel)
                .getFirst();

        assertTrue(controlador.eliminarHabitacion(habitacion.getIdHabitacion()));
        assertNull(controlador.buscarHabitacionPorId(habitacion.getIdHabitacion()));
    }

    @Test
    @DisplayName("Eliminar una habitación inexistente")
    void eliminarHabitacionInexistente() {
        assertFalse(controlador.eliminarHabitacion(-1));
    }

    @Test
    @DisplayName("Filtrar habitaciones por capacidad")
    void filtrarHabitacionesPorCapacidad() {
        controlador.agregarHabitacion(hotel, suite);
        controlador.agregarHabitacion(hotel, dobleVistaMar);

        List<Habitacion> resultado =
                controlador.filtrarHabitacionesPorCapacidad(hotel, 3);

        assertEquals(1, resultado.size());
        assertEquals(903, resultado.getFirst().getNumeroHabitacion());
    }

    @Test
    @DisplayName("Filtrar habitaciones por tipo")
    void filtrarHabitacionesPorTipo() {
        controlador.agregarHabitacion(hotel, suite);
        controlador.agregarHabitacion(hotel, dobleTerraza);
        controlador.agregarHabitacion(hotel, dobleVistaMar);

        List<Habitacion> resultado =
                controlador.filtrarHabitacionesPorTipo(hotel, Suite.class);

        assertEquals(1, resultado.size());
        assertInstanceOf(Suite.class, resultado.getFirst());
    }

}

