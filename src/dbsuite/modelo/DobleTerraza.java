package dbsuite.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("DobleTerraza")
public class DobleTerraza extends Habitacion {
    @Column
    private boolean balcon;
    @Column
    private boolean terraza;

    protected DobleTerraza() {

    }

    public DobleTerraza(boolean balcon, boolean terraza, int numeroHabitacion, int capacidad, BigDecimal precioPorNoche, Hotel hotel) {
        super(numeroHabitacion, capacidad, precioPorNoche, hotel);
        this.balcon = balcon;
        this.terraza = terraza;
    }

    public DobleTerraza(boolean balcon, boolean terraza, int idHabitacion, int numeroHabitacion, int capacidad, BigDecimal precioPorNoche, Hotel hotel) {
        super(idHabitacion, numeroHabitacion, capacidad, precioPorNoche, hotel);
        this.balcon = balcon;
        this.terraza = terraza;
    }

    public boolean isBalcon() {
        return balcon;
    }

    public void setBalcon(boolean balcon) {
        this.balcon = balcon;
    }

    public boolean isTerraza() {
        return terraza;
    }

    public void setTerraza(boolean terraza) {
        this.terraza = terraza;
    }

    @Override
    public String toString() {
        return "Doble terraza | " + datosHabitacion() + " | Balcón: " + siNo(balcon) + " | Terraza: " + siNo(terraza);
    }
}
