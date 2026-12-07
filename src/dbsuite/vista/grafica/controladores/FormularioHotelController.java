package dbsuite.vista.grafica.controladores;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.Hotel;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class FormularioHotelController {

    private Controlador controlador;
    private boolean guardado = false;

    @FXML
    private TextField campoNombre;

    @FXML
    private TextField campoCiudad;

    @FXML
    private TextField campoCodigoPostal;

    @FXML
    private Button botonGuardar;

    @FXML
    private Button botonCancelar;

    @FXML
    private void initialize() {

        botonGuardar.setOnAction(event -> guardarHotel());
        botonCancelar.setOnAction(event -> cerrarVentana());

    }

    public void setControlador(Controlador controlador) {

        this.controlador = controlador;

    }

    private void guardarHotel() {

        String nombre = campoNombre.getText().trim();
        String ciudad = campoCiudad.getText().trim();
        String codigoPostal = campoCodigoPostal.getText().trim();

        if (nombre.isEmpty() || ciudad.isEmpty()
                || codigoPostal.isEmpty()) {

            mostrarAviso("Completa todos los campos obligatorios.");
            return;

        }

        if (nombre.length() > 50
                || ciudad.length() > 50
                || codigoPostal.length() > 20) {

            mostrarAviso("Alguno de los campos supera la longitud permitida.");
            return;

        }

        try {

            Hotel nuevoHotel = new Hotel(
                    nombre,
                    ciudad,
                    codigoPostal
            );

            boolean resultado = controlador.agregarHotel(nuevoHotel);

            if (resultado) {

                guardado = true;
                cerrarVentana();

            } else {

                mostrarAviso("No se pudo guardar el hotel.");

            }

        } catch (RuntimeException e) {

            mostrarAviso("Se ha producido un error al guardar el hotel.");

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