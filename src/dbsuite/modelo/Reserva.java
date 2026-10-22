package dbsuite.modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Reserva
{

//--RELACIONES---------------------------------------------------------------------------------------------------------
    private Cliente cliente;
    private Hotel hotel;
    private ArrayList<Habitacion> habitaciones = new ArrayList<>();

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private int idReserva;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private int numeroPersonas;
    private EstadoReserva estado;

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public Reserva(int idReserva, LocalDate fechaEntrada, LocalDate fechaSalida, int numeroPersonas, EstadoReserva estado, ArrayList<Habitacion> habitaciones) {
        this.idReserva = idReserva;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numeroPersonas = numeroPersonas;
        this.estado = estado;
        this.habitaciones = habitaciones;
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public Cliente getCliente() {
        return cliente;
    }
    public Hotel getHotel() {
        return hotel;
    }
    public List<Habitacion> getHabitaciones() {
        return habitaciones;
    }
    public int getIdReserva() {
        return idReserva;
    }
    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }
    public LocalDate getFechaSalida() {
        return fechaSalida;
    }
    public int getNumeroPersonas() {
        return numeroPersonas;
    }
    public EstadoReserva getEstado() {
        return estado;
    }


//--SETTERS------------------------------------------------------------------------------------------------------------
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }
    public void setHabitaciones(ArrayList<Habitacion> habitaciones) {
        this.habitaciones = habitaciones;
    }
    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }
    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }
    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }
    public void setNumeroPersonas(int numeroPersonas) {
        this.numeroPersonas = numeroPersonas;
    }
    public void setEstado(EstadoReserva estado) {
        this.estado = estado;
    }

//--TO STRING----------------------------------------------------------------------------------------------------------
    @Override
    public String toString() {
        return "Reserva{" +
                "cliente=" + cliente +
                ", hotel=" + hotel +
                ", habitaciones=" + habitaciones +
                ", idReserva=" + idReserva +
                ", fechaEntrada=" + fechaEntrada +
                ", fechaSalida=" + fechaSalida +
                ", numeroPersonas=" + numeroPersonas +
                ", estado=" + estado +
                '}';
    }

//--MÉTODOS------------------------------------------------------------------------------------------------------------
    public double calcularImporteTotal() {

        long noches = ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);

        for (Habitacion h : habitaciones) {
            System.out.println("Precio noche: " + h.getPrecioPorNoche());
        }

        double importeTotal = 0.0;

        for (Habitacion habitacion : habitaciones) {

            importeTotal += habitacion.calcularPrecio(
                    (int) noches,
                    numeroPersonas);
        }

        return importeTotal;
    }

    public void agregarHabitacion(Habitacion habitacion) {
        this.habitaciones.add(habitacion);
    }
}