package dbsuite.modelo;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "habitaciones")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipoHabitacion")
public abstract class Habitacion {
    @ManyToOne(optional = false)
    @JoinColumn(name = "idHotel", nullable = false)
    private Hotel hotel;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idHabitacion;
    @Column(name = "numeroHabitacion", nullable = false)
    private int numeroHabitacion;
    @Column(name = "capacidad", nullable = false)
    private int capacidad;
    @Column(name = "precioPorNoche", precision = 10, scale = 2, nullable = false)
    private BigDecimal precioPorNoche;

    protected Habitacion() {

    }

    public Habitacion(int numeroHabitacion, int capacidad, BigDecimal precioPorNoche, Hotel hotel) {
        this.numeroHabitacion = numeroHabitacion;
        this.capacidad = capacidad;
        this.precioPorNoche = precioPorNoche;
        this.hotel = hotel;
    }

    public Habitacion(int idHabitacion, int numeroHabitacion, int capacidad, BigDecimal precioPorNoche, Hotel hotel) {

        this.idHabitacion = idHabitacion;
        this.numeroHabitacion = numeroHabitacion;
        this.capacidad = capacidad;
        this.precioPorNoche = precioPorNoche;
        this.hotel = hotel;
    }

    protected String datosHabitacion() {
        return "ID: %d | Nº: %d | Capacidad: %d | %.2f €/noche | idHotel: %d".formatted(idHabitacion, numeroHabitacion, capacidad, precioPorNoche, hotel.getIdHotel()

        );
    }

    protected String siNo(boolean valor) {
        return valor ? "Sí" : "No";
    }

    public int getIdHotel() {
        return hotel.getIdHotel();
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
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

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public BigDecimal getPrecioPorNoche() {
        return precioPorNoche;
    }

    public void setPrecioPorNoche(BigDecimal precioPorNoche) {
        this.precioPorNoche = precioPorNoche;
    }

    @Override
    public String toString() {
        return "Habitación | " + datosHabitacion();
    }
}
