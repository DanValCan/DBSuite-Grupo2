package dbsuite.modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Reserva
{

    // Relaciones
    private Cliente cliente;
    private Hotel hotel;
    private List<Habitacion> habitaciones = new ArrayList<>();

    // Atributos
    private int idReserva;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private int numeroPersonas;
    private double importeTotal;
    private EstadoReserva estado;

    public Reserva(int idReserva,
                   LocalDate fechaEntrada,
                   LocalDate fechaSalida,
                   int numeroPersonas,
                   double importeTotal,
                   EstadoReserva estado) {

        this.idReserva = idReserva;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numeroPersonas = numeroPersonas;
        this.importeTotal = importeTotal;
        this.estado = estado;
    }

    public void addHabitacion(Habitacion habitacion) {
        habitaciones.add(habitacion);
    }

    public void removeHabitacion(Habitacion habitacion) {
        habitaciones.remove(habitacion);
    }

    private String formatearFechaEspana(LocalDate fecha) {

        if (fecha == null) {
            return "";
        }

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        return fecha.format(formato);
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public List<Habitacion> getHabitaciones() {
        return habitaciones;
    }

    public void setHabitaciones(List<Habitacion> habitaciones) {
        this.habitaciones = habitaciones;
    }

    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public int getNumeroPersonas() {
        return numeroPersonas;
    }

    public void setNumeroPersonas(int numeroPersonas) {
        this.numeroPersonas = numeroPersonas;
    }

    public double getImporteTotal() {
        return importeTotal;
    }

    public void setImporteTotal(double importeTotal) {
        this.importeTotal = importeTotal;
    }

    public EstadoReserva getEstado() {
        return estado;
    }

    public void setEstado(EstadoReserva estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "idReserva=" + idReserva +
                ", idCliente=" + (cliente != null ? cliente.getIdCliente() : "Sin cliente") +
                ", idHotel=" + (hotel != null ? hotel.getIdHotel() : "Sin hotel") +
                ", habitaciones=" + habitaciones +
                ", fechaEntrada=" + formatearFechaEspana(fechaEntrada) +
                ", fechaSalida=" + formatearFechaEspana(fechaSalida) +
                ", numeroPersonas=" + numeroPersonas +
                ", importeTotal=" + importeTotal +
                ", estado=" + estado +
                '}';
    }
}