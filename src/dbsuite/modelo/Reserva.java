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
    //private double importeTotal;
    private EstadoReserva estado;

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public Reserva(int idReserva, LocalDate fechaEntrada, LocalDate fechaSalida, int numeroPersonas /*double importeTotal*/, EstadoReserva estado, ArrayList<Habitacion> habitaciones) {
        this.idReserva = idReserva;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numeroPersonas = numeroPersonas;
        //this.importeTotal = importeTotal;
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
    /*public double getImporteTotal() {
        return importeTotal;
    }*/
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
    /*public void setImporteTotal(double importeTotal) {
        this.importeTotal = importeTotal;
    }*/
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
                //", importeTotal=" + importeTotal +
                ", estado=" + estado +
                '}';
    }

//--MÉTODOS------------------------------------------------------------------------------------------------------------
    /*public void addHabitacion(Habitacion habitacion) {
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
    }*/
    public double calcularImporteTotal() {

        long noches = ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);

        System.out.println("Tamaño de habitaciones: " + habitaciones.size());
        System.out.println("Número de noches: " + noches);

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