package dbsuite.modelo;

import java.util.ArrayList;
import java.util.List;

public abstract class Habitacion
{

//--RELACIONES---------------------------------------------------------------------------------------------------------
    private Hotel hotel;
    private List<Reserva> reservas = new ArrayList<>();

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private int idHabitacion;
    private int numeroHabitacion;
    private int capacidad;
    private double precioPorNoche;

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public Habitacion(int idHabitacion, int numeroHabitacion, int capacidad, double precioPorNoche) {
        this.idHabitacion = idHabitacion;
        this.numeroHabitacion = numeroHabitacion;
        this.capacidad = capacidad;
        this.precioPorNoche = precioPorNoche;
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public Hotel getHotel() {
        return hotel;
    }
    public List<Reserva> getReservas() {
        return reservas;
    }
    public int getIdHabitacion() {
        return idHabitacion;
    }
    public int getNumeroHabitacion() {
        return numeroHabitacion;
    }
    public int getCapacidad() {
        return capacidad;
    }
    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

//--SETTERS------------------------------------------------------------------------------------------------------------
    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }
    public void setReservas(List<Reserva> reservas) {
        this.reservas = reservas;
    }
    public void setIdHabitacion(int idHabitacion) {
        this.idHabitacion = idHabitacion;
    }
    public void setNumeroHabitacion(int numeroHabitacion) {
        this.numeroHabitacion = numeroHabitacion;
    }
    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    public void setPrecioPorNoche(double precioPorNoche) {
        this.precioPorNoche = precioPorNoche;
    }

//--TO STRING----------------------------------------------------------------------------------------------------------
    @Override
    public String toString() {
        return "Habitacion{" +
                "idHabitacion=" + idHabitacion +
                ", numeroHabitacion=" + numeroHabitacion +
                ", capacidad=" + capacidad +
                ", precioPorNoche=" + precioPorNoche +
                '}';
    }

//--MÉTODOS------------------------------------------------------------------------------------------------------------
    public void addReserva(Reserva reserva) {
        reservas.add(reserva);
    }
    public void removeReserva(Reserva reserva) {
        reservas.remove(reserva);
    }
    public abstract double calcularPrecio(int noches, int numeroPersonas);

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (obj == null ||
                getClass() != obj.getClass()) {
            return false;
        }

        Habitacion otra = (Habitacion) obj;

        return idHabitacion == otra.idHabitacion;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(idHabitacion);
    }
}