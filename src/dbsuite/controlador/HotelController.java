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

    public List<Hotel> buscarHotelesPorCiudad(String ciudad)
    {
        List<Hotel> encontrados = new ArrayList<>();

        for(Hotel hotel : datos.getHoteles())
        {
            if(hotel.getCiudad().equalsIgnoreCase(ciudad))
            {
                encontrados.add(hotel);
            }
        }
        return encontrados;
    }

    public void agregarHotel(Hotel hotel)
    {
        datos.getHoteles().add(hotel);
    }

    public Hotel buscarHotelPorId(int idHotel)
    {
        for(Hotel hotel : datos.getHoteles())
        {
            if(hotel.getIdHotel() == idHotel)
            {
                return hotel;
            }
        }
        return null;
    }
}
