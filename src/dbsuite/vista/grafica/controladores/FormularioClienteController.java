package dbsuite.vista.grafica.controladores;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.Cliente;
import dbsuite.modelo.TipoDocumento;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class FormularioClienteController {

    private Controlador controlador;
    private Cliente clienteOriginal;
    private boolean guardado = false;

    @FXML
    private Label tituloFormulario;

    @FXML
    private TextField campoNombre;

    @FXML
    private TextField campoApellido;

    @FXML
    private TextField campoTelefono;

    @FXML
    private TextField campoEmail;

    @FXML
    private TextField campoCodigoPostal;

    @FXML
    private ComboBox<TipoDocumento> comboTipoDocumento;

    @FXML
    private TextField campoNumeroDocumento;

    @FXML
    private Button botonGuardar;

    @FXML
    private Button botonCancelar;

    @FXML
    private void initialize() {

        comboTipoDocumento.getItems().setAll(
                TipoDocumento.values()
        );

        botonGuardar.setOnAction(event -> guardarCliente());
        botonCancelar.setOnAction(event -> cerrarVentana());

    }

    public void setControlador(Controlador controlador) {

        this.controlador = controlador;

    }

    public void setCliente(Cliente cliente) {

        this.clienteOriginal = cliente;

        tituloFormulario.setText("Modificar cliente");
        botonGuardar.setText("Guardar cambios");

        campoNombre.setText(cliente.getNombre());
        campoApellido.setText(cliente.getApellido());
        campoTelefono.setText(cliente.getTelefono());
        campoEmail.setText(cliente.getEmail());
        campoCodigoPostal.setText(cliente.getCodigoPostal());
        comboTipoDocumento.setValue(cliente.getTipoDocumento());
        campoNumeroDocumento.setText(cliente.getNumeroDocumento());

    }

    private void guardarCliente() {

        String nombre = campoNombre.getText().trim();
        String apellido = campoApellido.getText().trim();
        String telefono = campoTelefono.getText().trim();
        String email = campoEmail.getText().trim();
        String codigoPostal = campoCodigoPostal.getText().trim();
        TipoDocumento tipoDocumento = comboTipoDocumento.getValue();
        String numeroDocumento = campoNumeroDocumento.getText().trim();

        if (nombre.isEmpty() || apellido.isEmpty()
                || tipoDocumento == null
                || numeroDocumento.isEmpty()) {

            mostrarAviso("Completa todos los campos obligatorios.");
            return;

        }

        if (nombre.length() > 50
                || apellido.length() > 50
                || telefono.length() > 20
                || email.length() > 100
                || codigoPostal.length() > 20
                || numeroDocumento.length() > 30) {

            mostrarAviso("Alguno de los campos supera la longitud permitida.");
            return;

        }

        if (!email.isEmpty()
                && !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            mostrarAviso("Introduce un correo electrónico válido.");
            return;

        }

        boolean resultado;

        try {

            if (clienteOriginal == null) {

                Cliente nuevoCliente = new Cliente(
                        nombre,
                        apellido,
                        telefono,
                        email.isEmpty() ? null : email,
                        codigoPostal,
                        tipoDocumento,
                        numeroDocumento
                );

                resultado = controlador.agregarCliente(nuevoCliente);

            } else {

                Cliente clienteModificado = new Cliente(
                        clienteOriginal.getIdCliente(),
                        nombre,
                        apellido,
                        telefono,
                        email.isEmpty() ? null : email,
                        codigoPostal,
                        tipoDocumento,
                        numeroDocumento
                );

                resultado = controlador.modificarCliente(clienteModificado);

            }

            if (resultado) {

                guardado = true;
                cerrarVentana();

            } else {

                mostrarAviso("No se pudo guardar el cliente. "
                        + "Comprueba que el email o el documento "
                        + "no estén registrados previamente.");

            }

        } catch (RuntimeException e) {

            mostrarAviso("Se ha producido un error al guardar el cliente.");

        }

    }

    public boolean isGuardado() {

        return guardado;

    }

    private void mostrarAviso(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("Aviso");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();

    }

    private void cerrarVentana() {

        Stage ventana = (Stage) botonCancelar.getScene().getWindow();
        ventana.close();

    }

}