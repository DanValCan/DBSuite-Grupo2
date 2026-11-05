package dbsuite.modelo.dao.interfaces;

import dbsuite.modelo.Hotel;

import java.util.List;

public interface IHotelesDAO {
    public boolean agregarHotel(Hotel hotel);
    public List<Hotel> listarHoteles();
    public Hotel buscarHotelPorId(int id);
    public List<Hotel>getHotelesPorCiudad(String ciudad);
    public boolean actualizarHotel(Hotel hotel);
    public boolean eliminarHotel(int idHotel);
}
