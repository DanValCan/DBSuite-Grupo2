package dbsuite.controlador;

import dbsuite.modelo.Hotel;
import dbsuite.modelo.dao.implementaciones.HotelesDAO;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests de HotelController")
class HotelControllerTest {
    private Controlador controlador;
    private String marca;

    @BeforeEach
    void setUp() {
        controlador = new Controlador();

        marca = "JUnit" + UUID.randomUUID()
                .toString().substring(0, 8);
    }

    @AfterEach
    void tearDown() {
        // Limpiar los hoteles creados durante el test
        List<Hotel> hoteles =
                controlador.buscarHotelesPorCiudad(marca);

        HotelesDAO dao = new HotelesDAO();

        for (Hotel hotel : hoteles) {
            dao.eliminarHotel(hotel.getIdHotel());
        }
    }

    private Hotel crearHotel() {
        return new Hotel(
                "Hotel " + marca,
                marca,
                "28001"
        );
    }

    private Hotel registrarHotel() {
        Hotel hotel = crearHotel();

        controlador.agregarHotel(hotel);

        List<Hotel> encontrados =
                controlador.buscarHotelesPorCiudad(marca);

        assertFalse(encontrados.isEmpty());

        return encontrados.get(0);
    }

    @Test
    @DisplayName("Añadir hotel correctamente")
    void agregarHotel() {
        Hotel hotel = crearHotel();

        controlador.agregarHotel(hotel);

        List<Hotel> encontrados =
                controlador.buscarHotelesPorCiudad(marca);

        assertFalse(encontrados.isEmpty());

        Hotel registrado = encontrados.get(0);

        assertEquals("Hotel " + marca, registrado.getNombre());
        assertEquals(marca, registrado.getCiudad());
        assertEquals("28001", registrado.getCodigoPostal());
    }

    @Test
    @DisplayName("Listar hoteles correctamente")
    void listarHoteles() {
        Hotel registrado = registrarHotel();

        List<Hotel> hoteles = controlador.listarHoteles();

        assertNotNull(hoteles);

        assertTrue(
                hoteles.stream().anyMatch(
                        h -> h.getIdHotel() == registrado.getIdHotel()
                )
        );
    }

    @Test
    @DisplayName("Buscar hotel existente por ID")
    void buscarHotelExistente() {
        Hotel registrado = registrarHotel();

        Hotel encontrado =
                controlador.buscarHotelPorId(registrado.getIdHotel());

        assertNotNull(encontrado);
        assertEquals(registrado.getIdHotel(), encontrado.getIdHotel());
        assertEquals("Hotel " + marca, encontrado.getNombre());
        assertEquals(marca, encontrado.getCiudad());
    }

    @Test
    @DisplayName("Buscar hotel inexistente por ID")
    void buscarHotelInexistente() {
        Hotel encontrado = controlador.buscarHotelPorId(-1);

        assertNull(encontrado);
    }

    @Test
    @DisplayName("Buscar hoteles por ciudad")
    void buscarHotelesPorCiudad() {
        registrarHotel();

        List<Hotel> encontrados =
                controlador.buscarHotelesPorCiudad(marca);

        assertFalse(encontrados.isEmpty());

        assertTrue(
                encontrados.stream().anyMatch(
                        h -> h.getCiudad().equals(marca)
                )
        );
    }

    @Test
    @DisplayName("Buscar hoteles por ciudad inexistente")
    void buscarHotelesPorCiudadInexistente() {
        List<Hotel> encontrados =
                controlador.buscarHotelesPorCiudad(
                        "CiudadInexistente" + marca
                );

        assertTrue(encontrados.isEmpty());
    }
}
