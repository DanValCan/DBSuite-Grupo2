package dbsuite.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Suite")
public class Suite extends Habitacion
{
    @Column(name = "kingBed")
    private boolean kingBed;
    @Column(name = "twinBed")
    private boolean twinBed;

    public Suite(){
        super();
    }

    public Suite(boolean kingBed, boolean twinBed, int numeroHabitacion,
                 int capacidad, double precioPorNoche, int idHotel){
        super(numeroHabitacion, capacidad, precioPorNoche, idHotel);
        this.kingBed = kingBed;
        this.twinBed = twinBed;
    }

    public Suite(boolean kingBed, boolean twinBed, int idHabitacion, int numeroHabitacion,
                 int capacidad, double precioPorNoche, int idHotel){
        super(idHabitacion, numeroHabitacion, capacidad, precioPorNoche, idHotel);
        this.kingBed = kingBed;
        this.twinBed = twinBed;
    }

    public boolean isKingBed()
    {
        return kingBed;
    }

    public void setKingBed(boolean kingBed)
    {
        this.kingBed = kingBed;
    }

    public boolean isTwinBed()
    {
        return twinBed;
    }

    public void setTwinBed(boolean twinBed)
    {
        this.twinBed = twinBed;
    }

    @Override
    public String toString()
    {
        return "Suite | "
                + datosHabitacion()
                + " | Cama King: " + siNo(kingBed)
                + " | Camas Twin: " + siNo(twinBed);
    }
}