package dbsuite.modelo;

public class DobleVistaMar extends Habitacion
{

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private boolean playaGrande;
    private boolean playaPequena;

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public DobleVistaMar(boolean playaGrande, boolean playaPequena, int idHabitacion, int numeroHabitacion,
                          int capacidad, double precioPorNoche){
        super(idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
        this.playaGrande = playaGrande;
        this.playaPequena = playaPequena;
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public boolean isPlayaGrande()
    {
        return playaGrande;
    }
    public boolean isPlayaPequena()
    {
        return playaPequena;
    }

//--SETTERS------------------------------------------------------------------------------------------------------------
    public void setPlayaGrande(boolean playaGrande)
    {
        this.playaGrande = playaGrande;
    }
    public void setPlayaPequena(boolean playaPequena)
    {
        this.playaPequena = playaPequena;
    }

//--TO STRING----------------------------------------------------------------------------------------------------------
    @Override
    public String toString() {
        return "DobleVistaMar{" +
                "playaGrande=" + playaGrande +
                ", playaPequena=" + playaPequena +
                "} " + super.toString();
    }

//--MÉTODOS------------------------------------------------------------------------------------------------------------
    @Override
    public double calcularPrecio(int noches, int personas) {
        return getPrecioPorNoche() * noches * 1.15;
    }
}
