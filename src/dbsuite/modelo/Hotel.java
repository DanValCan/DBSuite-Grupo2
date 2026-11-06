package dbsuite.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Hotel
{
    private final List<Habitacion> habitaciones = new ArrayList<>();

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
        return Collections.unmodifiableList(habitaciones);
    }

    public void setHabitaciones(List<Habitacion> habitaciones)
    {
        List<Habitacion> nuevasHabitaciones =
                new ArrayList<>(Objects.requireNonNull(habitaciones));

        for (Habitacion habitacion : this.habitaciones)
        {
            habitacion.setHotel(null);
        }

        this.habitaciones.clear();

        for (Habitacion habitacion : nuevasHabitaciones)
        {
            agregarHabitacion(habitacion);
        }
    }

    public void agregarHabitacion(Habitacion habitacion)
    {
        Objects.requireNonNull(habitacion);

        if (habitacion.getHotel() != null
                && habitacion.getHotel() != this)
        {
            throw new IllegalArgumentException(
                    "La habitación ya pertenece a otro hotel."
            );
        }

        if (!habitaciones.contains(habitacion))
        {
            habitaciones.add(habitacion);
            habitacion.setHotel(this);
        }
    }

    public boolean eliminarHabitacion(Habitacion habitacion)
    {
        if (!habitaciones.remove(habitacion))
        {
            return false;
        }

        habitacion.setHotel(null);
        return true;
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
<<<<<<< HEAD
        return "Hotel{" +
                "habitaciones=" + habitaciones +
                ", reservas=" + reservas +
                ", idHotel=" + idHotel +
                ", nombre='" + nombre + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", codigoPostal='" + codigoPostal + '\'' +
                '}';
=======
        return "Hotel | ID: %d | %s | Ciudad: %s | CP: %s"
                .formatted(
                        idHotel,
                        nombre,
                        ciudad,
                        codigoPostal
                );
>>>>>>> e7d57bdf0004de695bf5f8b28c4ec6956399fd03
    }
}
