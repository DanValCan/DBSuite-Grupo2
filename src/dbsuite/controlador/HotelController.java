package dbsuite.controlador;

import dbsuite.modelo.Hotel;
import dbsuite.modelo.dao.DAOException;
import dbsuite.modelo.dao.HotelDAO;

import java.util.List;

public class HotelController
{
    // El mas simple de los cuatro ya que todos sus metodos son una linea que delega en el DAO
    private final HotelDAO hotelDAO;

    public HotelController(HotelDAO hotelDAO)
    {
        this.hotelDAO = hotelDAO;
    }

    public List<Hotel> listarHoteles() throws DAOException
    {
        return hotelDAO.listar();
    }

    public List<Hotel> buscarHotelesPorCiudad(String ciudad) throws DAOException
    {
        return hotelDAO.buscarPorCiudad(ciudad);
    }

    public void agregarHotel(Hotel hotel) throws DAOException
    {
        hotelDAO.insertar(hotel);
    }

    public Hotel buscarHotelPorId(int idHotel) throws DAOException
    {
        return hotelDAO.buscarPorId(idHotel);
    }
}
