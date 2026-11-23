package dbsuite.controlador;

import dbsuite.modelo.Datos;
import dbsuite.modelo.Hotel;

import java.util.List;
import java.util.ArrayList;

public class HotelController
{
    private Datos datos;
    public HotelController(Datos datos)
    {
        this.datos = datos;
    }
    public List<Hotel> listarHoteles()
    {
        return datos.getHoteles();
    }
    public List<Hotel> buscarHotelesPorCiudad(String ciudad) {
        return datos.getHotelesPorCiudad(ciudad);
    }
    public void agregarHotel(Hotel hotel)
    {
        datos.agregarHotel(hotel);
    }
    public Hotel buscarHotelPorId(int idHotel) {
        return datos.buscarHotelPorId(idHotel);
    }
}
