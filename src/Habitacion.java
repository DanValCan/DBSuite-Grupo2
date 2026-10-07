import java.util.ArrayList;
import java.util.List;

public class Habitacion
{

    // Relaciones
    private Hotel hotel;
    private List<Reserva> reservas = new ArrayList<>();

    // Atributos
    private int idHabitacion;
    private int numeroHabitacion;
    private CategoriaHabitacion categoria;
    private int capacidad;
    private double precioPorNoche;

    public Habitacion(int idHabitacion, int numeroHabitacion,
                      CategoriaHabitacion categoria,
                      int capacidad, double precioPorNoche) {

        this.idHabitacion = idHabitacion;
        this.numeroHabitacion = numeroHabitacion;
        this.categoria = categoria;
        this.capacidad = capacidad;
        this.precioPorNoche = precioPorNoche;
    }

    public void addReserva(Reserva reserva) {
        reservas.add(reserva);
    }

    public void removeReserva(Reserva reserva) {
        reservas.remove(reserva);
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(List<Reserva> reservas) {
        this.reservas = reservas;
    }

    public int getIdHabitacion() {
        return idHabitacion;
    }

    public void setIdHabitacion(int idHabitacion) {
        this.idHabitacion = idHabitacion;
    }

    public int getNumeroHabitacion() {
        return numeroHabitacion;
    }

    public void setNumeroHabitacion(int numeroHabitacion) {
        this.numeroHabitacion = numeroHabitacion;
    }

    public CategoriaHabitacion getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaHabitacion categoria) {
        this.categoria = categoria;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

    public void setPrecioPorNoche(double precioPorNoche) {
        this.precioPorNoche = precioPorNoche;
    }

    @Override
    public String toString() {
        return "Habitacion{" +
                "idHabitacion=" + idHabitacion +
                ", numeroHabitacion=" + numeroHabitacion +
                ", categoria=" + categoria +
                ", capacidad=" + capacidad +
                ", precioPorNoche=" + precioPorNoche +
                '}';
    }
}