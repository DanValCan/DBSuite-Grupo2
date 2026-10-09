package dbsuite;

import java.util.ArrayList;
import java.util.List;

public class Cliente
{

    // Relaciones
    private List<Reserva> reservas = new ArrayList<>();

    // Atributos
    private int idCliente;
    private String nombre;
    private String apellido;
    private String telefono;
    private String email;
    private String codigoPostal;
    private TipoDocumento tipoDocumento;
    private String numeroDocumento;

    public Cliente(int idCliente, String nombre, String apellido,
                   String telefono, String email, String codigoPostal,
                   TipoDocumento tipoDocumento, String numeroDocumento) {

        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
        this.codigoPostal = codigoPostal;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
    }

    public void addReserva(Reserva reserva) {
        reservas.add(reserva);
    }

    public void removeReserva(Reserva reserva) {
        reservas.remove(reserva);
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(List<Reserva> reservas) {
        this.reservas = reservas;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public TipoDocumento getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    @Override
    public String toString() {
        return "SourcePackages.Cliente{" +
                "idCliente=" + idCliente +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", telefono='" + telefono + '\'' +
                ", email='" + email + '\'' +
                ", codigoPostal='" + codigoPostal + '\'' +
                ", tipoDocumento=" + tipoDocumento +
                ", numeroDocumento='" + numeroDocumento + '\'' +
                '}';
    }

    public void imprimirClientes(){

        if(idCliente>0){
            if(idCliente == 1){
                System.out.println("");
                System.out.println("    Listado de Clientes: ");
                System.out.println("    ------------------");
            }
            System.out.println("    Id: " + idCliente);
            System.out.println("    Nombre: " + nombre);
            System.out.println("    Apellido: " + apellido);
            System.out.println("    Telefono: " + telefono);
            System.out.println("    Email: " + email);
            System.out.println("    CodigoPostal: " + codigoPostal);
            System.out.println("    TipoDocumento: " + tipoDocumento);
            System.out.println("    NumeroDocumento: " + numeroDocumento);
            System.out.println("");
        }
        else{
            System.out.println(" No existen clientes en el sistema. ");
        }
    }
}