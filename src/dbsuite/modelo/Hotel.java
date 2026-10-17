package dbsuite.modelo;

import java.util.ArrayList;
import java.util.List;

public class Hotel
{

//--RELACIONES---------------------------------------------------------------------------------------------------------
    private ArrayList<Habitacion> habitaciones = new ArrayList<>();
    private ArrayList<Reserva> reservas = new ArrayList<>();

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private int idHotel;
    private String nombre;
    private String ciudad;
    private String codigoPostal;

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public Hotel(int idHotel, String nombre, String ciudad, String codigoPostal)
    {
        this.idHotel = idHotel;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public List<Habitacion> getHabitaciones() {
        return habitaciones;
    }
    public ArrayList<Reserva> getReservas() {
        return reservas;
    }
    public int getIdHotel() {
        return idHotel;
    }
    public String getNombre() {
        return nombre;
    }
    public String getCiudad() {
        return ciudad;
    }
    public String getCodigoPostal() {
        return codigoPostal;
    }

//--SETTERS------------------------------------------------------------------------------------------------------------
    public void setHabitaciones(ArrayList<Habitacion> habitaciones) {
        this.habitaciones = habitaciones;
    }
    public void setReservas(ArrayList<Reserva> reservas) {
        this.reservas = reservas;
    }
    public void setIdHotel(int idHotel) {
        this.idHotel = idHotel;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

//--TO STRING------------------------------------------------------------------------------------------------------------
    @Override
    public String toString() {
        return "Hotel{" +
                "habitaciones=" + habitaciones +
                ", reservas=" + reservas +
                ", idHotel=" + idHotel +
                ", nombre='" + nombre + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", codigoPostal='" + codigoPostal + '\'' +
                '}';
    }
}
