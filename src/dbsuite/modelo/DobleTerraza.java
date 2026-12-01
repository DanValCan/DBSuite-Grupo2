package dbsuite.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("DobleTerraza")
public class DobleTerraza extends Habitacion
{
    @Column(name = "balcon")
    private boolean balcon;
    @Column(name = "terraza")
    private boolean terraza;

    public DobleTerraza(){
        super();
    }

    public DobleTerraza(boolean balcon, boolean terraza, int numeroHabitacion,
                        int capacidad, double precioPorNoche, int idHotel){
        super(numeroHabitacion, capacidad, precioPorNoche, idHotel);
        this.balcon = balcon;
        this.terraza = terraza;
    }

    public DobleTerraza(boolean balcon, boolean terraza, int idHabitacion, int numeroHabitacion,
                        int capacidad, double precioPorNoche, int idHotel){
        super(idHabitacion, numeroHabitacion, capacidad, precioPorNoche,  idHotel);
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
        return "Doble terraza | "
                + datosHabitacion()
                + " | Balcón: " + siNo(balcon)
                + " | Terraza: " + siNo(terraza);
    }
}
