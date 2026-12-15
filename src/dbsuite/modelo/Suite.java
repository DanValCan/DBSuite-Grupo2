package dbsuite.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("Suite")
public class Suite extends Habitacion {
    @Column
    private boolean kingBed;
    @Column
    private boolean twinBed;

    protected Suite() {

    }

    public Suite(boolean kingBed, boolean twinBed, int numeroHabitacion, int capacidad, BigDecimal precioPorNoche, Hotel hotel) {
        super(numeroHabitacion, capacidad, precioPorNoche, hotel);
        this.kingBed = kingBed;
        this.twinBed = twinBed;
    }

    public Suite(boolean kingBed, boolean twinBed, int idHabitacion, int numeroHabitacion, int capacidad, BigDecimal precioPorNoche, Hotel hotel) {
        super(idHabitacion, numeroHabitacion, capacidad, precioPorNoche, hotel);
        this.kingBed = kingBed;
        this.twinBed = twinBed;
    }

    public boolean isKingBed() {
        return kingBed;
    }

    public void setKingBed(boolean kingBed) {
        this.kingBed = kingBed;
    }

    public boolean isTwinBed() {
        return twinBed;
    }

    public void setTwinBed(boolean twinBed) {
        this.twinBed = twinBed;
    }

    @Override
    public String toString() {
        return "Suite | " + datosHabitacion() + " | Cama King: " + siNo(kingBed) + " | Camas Twin: " + siNo(twinBed);
    }
}