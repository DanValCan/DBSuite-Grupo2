package dbsuite.modelo.dao;

import dbsuite.modelo.Hotel;

import java.util.List;

// Solo tiene cuatro metodos ya que el menu de hoteles no deja editar ni borrar y no ponemos
// metodos que luego no use nadie
public interface HotelDAO {

    void insertar(Hotel hotel) throws DAOException;

    Hotel buscarPorId(int idHotel) throws DAOException;

    List<Hotel> listar() throws DAOException;

    List<Hotel> buscarPorCiudad(String ciudad) throws DAOException;
}
