package dbsuite.controlador;

import dbsuite.modelo.Hotel;
import dbsuite.modelo.Datos;

import java.util.ArrayList;

public class ControladorHoteles {

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private Datos datosHotel = new Datos();

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public ControladorHoteles(Datos datosHotel) {
        this.datosHotel = datosHotel;
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public Datos getDatosHotel() {
        return datosHotel;
    }

//--SETTERS------------------------------------------------------------------------------------------------------------
    public void setDatosHotel(Datos datosHotel) {
        this.datosHotel = datosHotel;
    }

    //--MÉTODOS---------------------------------------------------------------------------------------------------------
    public void agregarHotel(int idHotel, String nombre, String ciudad, String codigoPostal) {
        Hotel hotel = new Hotel(idHotel, nombre, ciudad, codigoPostal);
        datosHotel.agregarHotel(hotel);
    }
    public ArrayList<Hotel> listarHoteles() { return datosHotel.getHoteles(); }
    public ArrayList<Hotel> buscarHotelesPorCiudad(String criterio) {
        return datosHotel.buscarHotelesPorCiudad(criterio);
    }
    public void habitacionesDisponibles(String habitacion) {}
    public void habitacionesCategoria(String categoria) {}
    public void numeroHabitacionesDisponibles(String numeroHabitacionesDisponibles) {}

}
