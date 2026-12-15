package dbsuite.modelo;

import jakarta.persistence.*;


@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCliente;
    @Column(name = "nombre", length = 50, nullable = false)
    private String nombre;
    @Column(name = "apellido", length = 50, nullable = false)
    private String apellido;
    @Column(name = "telefono", length = 20, nullable = false)
    private String telefono;
    @Column(name = "email", length = 100, nullable = false, unique = true)
    private String email;
    @Column(name = "codigoPostal", length = 20, nullable = false)
    private String codigoPostal;
    @Enumerated(EnumType.STRING)
    @Column(name = "tipoDocumento", nullable = false)
    private TipoDocumento tipoDocumento;
    @Column(name = "numeroDocumento", length = 30, nullable = false, unique = true)
    private String numeroDocumento;

    protected Cliente() {
    }

    public Cliente(String nombre, String apellido, String telefono, String email, String codigoPostal, TipoDocumento tipoDocumento, String numeroDocumento) {

        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
        this.codigoPostal = codigoPostal;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
    }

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
        return "Cliente | ID: %d | %s %s | Tel: %s | Email: %s | CP: %s | %s: %s".formatted(idCliente, nombre, apellido, telefono, email, codigoPostal, tipoDocumento, numeroDocumento);
    }
}
