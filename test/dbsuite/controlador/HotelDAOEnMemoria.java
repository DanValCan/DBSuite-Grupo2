package dbsuite.controlador;

import dbsuite.modelo.Hotel;
import dbsuite.modelo.dao.HotelDAO;

import java.util.ArrayList;
import java.util.List;

class HotelDAOEnMemoria implements HotelDAO
{
    private final List<Hotel> hoteles = new ArrayList<>();
    private int siguienteId = 1;

    @Override
    public void insertar(Hotel hotel)
    {
        hotel.setIdHotel(siguienteId++);
        hoteles.add(hotel);
    }

    void agregar(Hotel hotel)
    {
        hoteles.add(hotel);
    }

    @Override
    public Hotel buscarPorId(int idHotel)
    {
        for (Hotel hotel : hoteles)
        {
            if (hotel.getIdHotel() == idHotel)
            {
                return hotel;
            }
        }

        return null;
    }

    @Override
    public List<Hotel> listar()
    {
        return new ArrayList<>(hoteles);
    }

    @Override
    public List<Hotel> buscarPorCiudad(String ciudad)
    {
        List<Hotel> encontrados = new ArrayList<>();

        for (Hotel hotel : hoteles)
        {
            if (hotel.getCiudad().toLowerCase().contains(ciudad.toLowerCase()))
            {
                encontrados.add(hotel);
            }
        }

        return encontrados;
    }
}
