package dbsuite.modelo;

public class Suite extends Habitacion
{

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private boolean kingBed;
    private boolean twinBed;

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public Suite(boolean kingBed, boolean twinBed, int idHabitacion, int numeroHabitacion, int capacidad,
                 double precioPorNoche){
        super(idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
        this.kingBed = kingBed;
        this.twinBed = twinBed;
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public boolean isKingBed() {
        return kingBed;
    }
    public boolean isTwinBed() {
        return twinBed;
    }

//--SETTERS------------------------------------------------------------------------------------------------------------
    public void setKingBed(boolean kingBed)
    {
        this.kingBed = kingBed;
    }
    public void setTwinBed(boolean twinBed)
    {
        this.twinBed = twinBed;
    }

//--TO STRING----------------------------------------------------------------------------------------------------------
    @Override
    public String toString() {
        return "Suite{" +
                "kingBed=" + kingBed +
                ", twinBed=" + twinBed +
                "} " + super.toString();
    }

//--MÉTODOS------------------------------------------------------------------------------------------------------------
    @Override
    public double calcularPrecio(int noches, int personas) {
        return getPrecioPorNoche() * noches * 1.30;
    }
}