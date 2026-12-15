package dbsuite.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("DobleVistaMar")
public class DobleVistaMar extends Habitacion {
    @Column
    private boolean playaGrande;
    @Column
    private boolean playaPequena;

    protected DobleVistaMar() {

    }

    public DobleVistaMar(boolean playaGrande, boolean playaPequena, int numeroHabitacion, int capacidad, BigDecimal precioPorNoche, Hotel hotel) {
        super(numeroHabitacion, capacidad, precioPorNoche, hotel);
        this.playaGrande = playaGrande;
        this.playaPequena = playaPequena;
    }

    public DobleVistaMar(boolean playaGrande, boolean playaPequena, int idHabitacion, int numeroHabitacion, int capacidad, BigDecimal precioPorNoche, Hotel hotel) {
        super(idHabitacion, numeroHabitacion, capacidad, precioPorNoche, hotel);
        this.playaGrande = playaGrande;
        this.playaPequena = playaPequena;
    }

    public boolean isPlayaGrande() {
        return playaGrande;
    }

    public void setPlayaGrande(boolean playaGrande) {
        this.playaGrande = playaGrande;
    }

    public boolean isPlayaPequena() {
        return playaPequena;
    }

    public void setPlayaPequena(boolean playaPequena) {
        this.playaPequena = playaPequena;
    }

    @Override
    public String toString() {
        return "Doble vista mar | " + datosHabitacion() + " | Playa grande: " + siNo(playaGrande) + " | Playa pequeña: " + siNo(playaPequena);
    }
}
