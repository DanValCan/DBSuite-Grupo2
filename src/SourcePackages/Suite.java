package SourcePackages;

public class Suite extends Habitacion
{
    private Boolean kingBed;
    private Boolean twinBed;

    public Suite(Boolean kingBed, Boolean twinBed, int idHabitacion, int numeroHabitacion,
                 int capacidad, double precioPorNoche){
        super(idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
        this.kingBed = kingBed;
        this.twinBed = twinBed;
    }

    public Boolean getKingBed()
    {
        return kingBed;
    }

    public void setKingBed(Boolean kingBed)
    {
        this.kingBed = kingBed;
    }

    public Boolean getTwinBed()
    {
        return twinBed;
    }

    public void setTwinBed(Boolean twinBed)
    {
        this.twinBed = twinBed;
    }

    @Override
    public String toString()
    {
        return "SourcePackages.Suite{" +
                "kingBed=" + kingBed +
                ", twinBed=" + twinBed +
                "} " + super.toString();
    }
}
