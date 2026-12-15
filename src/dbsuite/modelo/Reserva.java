package dbsuite.modelo;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "reservas")
public class Reserva {

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "detallereservas", joinColumns = @JoinColumn(name = "idReserva"), inverseJoinColumns = @JoinColumn(name = "idHabitacion"))
    private List<Habitacion> habitaciones = new ArrayList<>();
    @ManyToOne(optional = false)
    @JoinColumn(name = "idCliente", nullable = false)
    private Cliente cliente;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idReserva;
    @Column(name = "fechaEntrada", nullable = false)
    private LocalDate fechaEntrada;
    @Column(name = "fechaSalida", nullable = false)
    private LocalDate fechaSalida;
    @Column(name = "numeroPersonas", nullable = false)
    private int numeroPersonas;
    @Column(name = "importeTotal", precision = 10, scale = 2, nullable = false)
    private BigDecimal importeTotal;
    @Enumerated(EnumType.STRING)
    @Column(name = "estadoReserva", nullable = false)
    private EstadoReserva estado;

    protected Reserva() {

    }

    public Reserva(Cliente cliente, LocalDate fechaEntrada, LocalDate fechaSalida, int numeroPersonas, BigDecimal importeTotal, EstadoReserva estado) {

        this.cliente = cliente;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numeroPersonas = numeroPersonas;
        this.importeTotal = importeTotal;
        this.estado = estado;
    }

    public Reserva(int idReserva, Cliente cliente, LocalDate fechaEntrada, LocalDate fechaSalida, int numeroPersonas, BigDecimal importeTotal, EstadoReserva estado) {

        this.idReserva = idReserva;
        this.cliente = cliente;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numeroPersonas = numeroPersonas;
        this.importeTotal = importeTotal;
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    private String formatearFechaEspana(LocalDate fecha) {

        if (fecha == null) return "";

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        return fecha.format(formato);
    }

    public List<Habitacion> getHabitaciones() {
        return habitaciones;
    }

    public void setHabitaciones(List<Habitacion> habitaciones) {
        this.habitaciones = habitaciones;
    }

    public void agregarHabitacion(Habitacion habitacion) {
        if (habitacion != null) {
            this.habitaciones.add(habitacion);
        }
    }

    public int getIdCliente() {
        return cliente.getIdCliente();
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

    public BigDecimal getImporteTotal() {
        return importeTotal;
    }

    public void setImporteTotal(BigDecimal importeTotal) {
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
        return "Reserva | ID: %d | %s → %s | Personas: %d | Total: %.2f € | Estado: %s".formatted(idReserva, formatearFechaEspana(fechaEntrada), formatearFechaEspana(fechaSalida), numeroPersonas, importeTotal, estado);
    }
}
