package dbsuite.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "hoteles")
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idHotel;
    @Column(name = "nombre", length = 50, nullable = false)
    private String nombre;
    @Column(name = "ciudad", length = 50, nullable = false)
    private String ciudad;
    @Column(name = "codigoPostal", length = 20, nullable = false)
    private String codigoPostal;

    protected Hotel() {
    }

    public Hotel(String nombre, String ciudad, String codigoPostal) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
    }

    public Hotel(int idHotel, String nombre, String ciudad, String codigoPostal) {
        this.idHotel = idHotel;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
    }

    public int getIdHotel() {
        return idHotel;
    }

    public void setIdHotel(int idHotel) {
        this.idHotel = idHotel;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    @Override
    public String toString() {
        return "Hotel | ID: %d | %s | Ciudad: %s | CP: %s".formatted(idHotel, nombre, ciudad, codigoPostal);
    }
}
