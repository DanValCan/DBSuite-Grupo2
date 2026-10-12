package dbsuite.modelo;

import java.util.ArrayList;
import java.util.List;

public class Hotel
{

    // Relaciones
    private List<Habitacion> habitaciones = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();

    // Atributos
    private int idHotel;
    private String nombre;
    private String ciudad;
    private String codigoPostal;

    public Hotel(int idHotel, String nombre, String ciudad, String codigoPostal)
    {
        this.idHotel = idHotel;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
    }

    public List<Habitacion> getHabitaciones()
    {
        return habitaciones;
    }

    public void setHabitaciones(List<Habitacion> habitaciones)
    {
        this.habitaciones = habitaciones;
    }

    public List<Reserva> getReservas()
    {
        return reservas;
    }

    public void setReservas(List<Reserva> reservas)
    {
        this.reservas = reservas;
    }

    public int getIdHotel()
    {
        return idHotel;
    }

    public void setIdHotel(int idHotel)
    {
        this.idHotel = idHotel;
    }

    public String getNombre()
    {
        return nombre;
    }

    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }

    public String getCiudad()
    {
        return ciudad;
    }

    public void setCiudad(String ciudad)
    {
        this.ciudad = ciudad;
    }

    public String getCodigoPostal()
    {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal)
    {
        this.codigoPostal = codigoPostal;
    }

    @Override
    public String toString()
    {
        return "SourcePackages.Hotel{" +
                "habitaciones=" + habitaciones +
                ", reservas=" + reservas +
                ", idHotel=" + idHotel +
                ", nombre='" + nombre + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", codigoPostal='" + codigoPostal + '\'' +
                '}';
    }
}
