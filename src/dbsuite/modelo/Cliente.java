package dbsuite.modelo;

import java.util.ArrayList;
import java.util.List;

public class Cliente
{

//--RELACIONES---------------------------------------------------------------------------------------------------------
    private List<Reserva> reservas = new ArrayList<>();

//--DECLARACIÓN DE VARIABLES-------------------------------------------------------------------------------------------
    private int idCliente;
    private String nombre;
    private String apellido;
    private String telefono;
    private String email;
    private String codigoPostal;
    private TipoDocumento tipoDocumento;
    private String numeroDocumento;

//--CONSTRUCTOR--------------------------------------------------------------------------------------------------------
    public Cliente(int idCliente, String nombre, String apellido, String telefono, String email, String codigoPostal, TipoDocumento tipoDocumento, String numeroDocumento) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
        this.codigoPostal = codigoPostal;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
    }

//--GETTERS------------------------------------------------------------------------------------------------------------
    public List<Reserva> getReservas() {
        return reservas;
    }
    public int getIdCliente() {
        return idCliente;
    }
    public String getNombre() {
        return nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public String getTelefono() {
        return telefono;
    }
    public String getEmail() {
        return email;
    }
    public String getCodigoPostal() {
        return codigoPostal;
    }
    public TipoDocumento getTipoDocumento() {
        return tipoDocumento;
    }
    public String getNumeroDocumento() {
        return numeroDocumento;
    }

//--SETTERS------------------------------------------------------------------------------------------------------------
    public void setReservas(List<Reserva> reservas) {
        this.reservas = reservas;
    }
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }
    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }
    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

//--TO STRING----------------------------------------------------------------------------------------------------------
    @Override
    public String toString() {
        return  "Id: " + idCliente + "\n" +
                "Nombre: " + nombre + "\n" +
                "Apellido: " + apellido + "\n" +
                "Telefono: " + telefono + "\n" +
                "Email: " + email + "\n" +
                "Codigo Postal: " + codigoPostal + "\n" +
                "Tipo Documento: " + tipoDocumento + "\n" +
                "Numero Documento: " + numeroDocumento + "\n";
    }

//--MÉTODOS------------------------------------------------------------------------------------------------------------
    public void addReserva(Reserva reserva) {
        reservas.add(reserva);
    }
    public void removeReserva(Reserva reserva) {
        reservas.remove(reserva);
    }
}