package dbsuite.modelo;

public abstract class Habitacion
{

    // Relaciones
    private Hotel hotel;

    // Atributos
    private int idHabitacion;
    private int numeroHabitacion;
    private int capacidad;
    private double precioPorNoche;

    public Habitacion(int idHabitacion, int numeroHabitacion,
                      int capacidad, double precioPorNoche)
    {

        this.idHabitacion = idHabitacion;
        this.numeroHabitacion = numeroHabitacion;
        this.capacidad = capacidad;
        this.precioPorNoche = precioPorNoche;
    }

    public Hotel getHotel()
    {
        return hotel;
    }

    public void setHotel(Hotel hotel)
    {
        this.hotel = hotel;
    }

    public int getIdHabitacion()
    {
        return idHabitacion;
    }

    public void setIdHabitacion(int idHabitacion)
    {
        this.idHabitacion = idHabitacion;
    }

    public int getNumeroHabitacion()
    {
        return numeroHabitacion;
    }

    public void setNumeroHabitacion(int numeroHabitacion)
    {
        this.numeroHabitacion = numeroHabitacion;
    }

    public int getCapacidad()
    {
        return capacidad;
    }

    public void setCapacidad(int capacidad)
    {
        this.capacidad = capacidad;
    }

    public double getPrecioPorNoche()
    {
        return precioPorNoche;
    }

    public void setPrecioPorNoche(double precioPorNoche)
    {
        this.precioPorNoche = precioPorNoche;
    }

    @Override
    public String toString()
    {
        return "Habitacion{" +
                "idHabitacion=" + idHabitacion +
                ", numeroHabitacion=" + numeroHabitacion +
                ", capacidad=" + capacidad +
                ", precioPorNoche=" + precioPorNoche +
                '}';
    }
}