package SourcePackages;

public class DobleTerraza extends Habitacion
{
    private boolean balcon;
    private boolean terraza;

    public DobleTerraza(boolean balcon, boolean terraza, int idHabitacion, int numeroHabitacion,
                        int capacidad, double precioPorNoche){
        super(idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
        this.balcon = balcon;
        this.terraza = terraza;
    }

    public boolean isBalcon()
    {
        return balcon;
    }

    public void setBalcon(boolean balcon)
    {
        this.balcon = balcon;
    }

    public boolean isTerraza()
    {
        return terraza;
    }

    public void setTerraza(boolean terraza)
    {
        this.terraza = terraza;
    }

    @Override
    public String toString()
    {
        return "SourcePackages.DobleTerraza{" +
                "balcon=" + balcon +
                ", terraza=" + terraza +
                "} " + super.toString();
    }
}
