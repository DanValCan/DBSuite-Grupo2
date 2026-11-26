package dbsuite.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Entity
@Table(name = "reservas")
public class Reserva
{
    @Column(name = "idCliente", nullable = false)
    private int idCliente;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idReserva", nullable = false)
    private int idReserva;
    @Column(name = "fechaEntrada", nullable = false)
    private LocalDate fechaEntrada;
    @Column(name = "fechaSalida", nullable = false)
    private LocalDate fechaSalida;
    @Column(name = "numeroPersonas")
    private int numeroPersonas;
    @Column(name = "importeTotal")
    private double importeTotal;
    @Enumerated(EnumType.STRING)
    @Column(name = "estadoReserva", nullable = false, length = 30)
    private EstadoReserva estado;

    public Reserva(){}

    //sin idHotel se determinara por set en el sql
    public Reserva(int idCliente,
                   LocalDate fechaEntrada,
                   LocalDate fechaSalida,
                   int numeroPersonas,
                   double importeTotal,
                   EstadoReserva estado) {

        this.idCliente = idCliente;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numeroPersonas = numeroPersonas;
        this.importeTotal = importeTotal;
        this.estado = estado;
    }
    
    public Reserva(int idReserva,
                   int idCliente,
                   LocalDate fechaEntrada,
                   LocalDate fechaSalida,
                   int numeroPersonas,
                   double importeTotal,
                   EstadoReserva estado) {

        this.idReserva = idReserva;
        this.idCliente = idCliente;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numeroPersonas = numeroPersonas;
        this.importeTotal = importeTotal;
        this.estado = estado;
    }

    private String formatearFechaEspana(LocalDate fecha) {

        if (fecha == null) return "";

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        return fecha.format(formato);
    }

    public int getIdCliente() {
        return idCliente;
    }
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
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
    public String toString()
    {
        return "Reserva | ID: %d | %s → %s | Personas: %d | Total: %.2f € | Estado: %s"
                .formatted(
                        idReserva,
                        formatearFechaEspana(fechaEntrada),
                        formatearFechaEspana(fechaSalida),
                        numeroPersonas,
                        importeTotal,
                        estado
                );
    }
}
