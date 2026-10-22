package dbsuite.modelo;

public class DobleTerraza extends Habitacion
{

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private boolean balcon;
    private boolean terraza;

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public DobleTerraza(boolean balcon, boolean terraza, int idHabitacion, int numeroHabitacion, int capacidad, double precioPorNoche){
        super(idHabitacion, numeroHabitacion, capacidad, precioPorNoche);
        this.balcon = balcon;
        this.terraza = terraza;
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public boolean isBalcon() {
        return balcon;
    }
    public boolean isTerraza() {
        return terraza;
    }

//--SETTERS------------------------------------------------------------------------------------------------------------
    public void setBalcon(boolean balcon) {
        this.balcon = balcon;
    }
    public void setTerraza(boolean terraza) {
        this.terraza = terraza;
    }

//--TO STRING----------------------------------------------------------------------------------------------------------
    @Override
    public String toString() {
        return "DobleTerraza{" +
                "balcon=" + balcon +
                ", terraza=" + terraza +
                "} " + super.toString();
    }
//--MÉTODOS------------------------------------------------------------------------------------------------------------
    @Override
    public double calcularPrecio(int noches, int numeroPersonas) {
        return getPrecioPorNoche() * noches;
    }
}
