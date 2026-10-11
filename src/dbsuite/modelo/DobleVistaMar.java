package dbsuite.modelo;

public class DobleVistaMar extends Habitacion
{
    private boolean playaGrande;
    private boolean playaPequena;

    public DobleVistaMar(boolean playaGrande, boolean playaPequena, int idHabitacion, int numeroHabitacion,
                          int capacidad, double precioPorNoche){
        super(idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
        this.playaGrande = playaGrande;
        this.playaPequena = playaPequena;
    }

    public boolean isPlayaGrande()
    {
        return playaGrande;
    }

    public void setPlayaGrande(boolean playaGrande)
    {
        this.playaGrande = playaGrande;
    }

    public boolean isPlayaPequena()
    {
        return playaPequena;
    }

    public void setPlayaPequena(boolean playaPequena)
    {
        this.playaPequena = playaPequena;
    }

    @Override
    public String toString()
    {
        return "DobleVistaMar{" +
                "playaGrande=" + playaGrande +
                ", playaPequena=" + playaPequena +
                "} " + super.toString();
    }
}
