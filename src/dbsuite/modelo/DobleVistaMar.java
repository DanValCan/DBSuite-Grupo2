package dbsuite.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("DobleVistaMar")
public class DobleVistaMar extends Habitacion
{
    @Column(name = "playaGrande")
    private boolean playaGrande;
    @Column(name = "playaPequena")
    private boolean playaPequena;

    public DobleVistaMar(){
        super();
    }

    public DobleVistaMar(boolean playaGrande, boolean playaPequena, int numeroHabitacion,
                          int capacidad, double precioPorNoche, int idHotel){
        super(numeroHabitacion, capacidad, precioPorNoche, idHotel);
        this.playaGrande = playaGrande;
        this.playaPequena = playaPequena;
    }
    public DobleVistaMar(boolean playaGrande, boolean playaPequena, int idHabitacion, int numeroHabitacion,
                          int capacidad, double precioPorNoche, int idHotel){
        super(idHabitacion, numeroHabitacion, capacidad, precioPorNoche, idHotel);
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
        return "Doble vista mar | "
                + datosHabitacion()
                + " | Playa grande: " + siNo(playaGrande)
                + " | Playa pequeña: " + siNo(playaPequena);
    }
}
