package dbsuite.modelo;

public abstract class Habitacion
{
    private int idHotel;

    private int idHabitacion;
    private int numeroHabitacion;
    private int capacidad;
    private double precioPorNoche;

    public Habitacion(int numeroHabitacion,
                      int capacidad, double precioPorNoche, int idHotel)
    {
        this.numeroHabitacion = numeroHabitacion;
        this.capacidad = capacidad;
        this.precioPorNoche = precioPorNoche;
        this.idHotel = idHotel;
    }

    public Habitacion(int idHabitacion, int numeroHabitacion,
                      int capacidad, double precioPorNoche, int idHotel)
    {

        this.idHabitacion = idHabitacion;
        this.numeroHabitacion = numeroHabitacion;
        this.capacidad = capacidad;
        this.precioPorNoche = precioPorNoche;
        this.idHotel = idHotel;
    }
    protected String datosHabitacion()
    {
        return "ID: %d | Nº: %d | Capacidad: %d | %.2f €/noche | idHotel: %d"
                .formatted(
                        idHabitacion,
                        numeroHabitacion,
                        capacidad,
                        precioPorNoche,
                        idHotel

                );
    }

    protected String siNo(boolean valor)
    {
        return valor ? "Sí" : "No";
    }

    public int getIdHotel()
    {
        return idHotel;
    }

    void setIdHotel(int idHotel)
    {
        this.idHotel = idHotel;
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
        return "Habitación | " + datosHabitacion();
    }
}
