package dbsuite.vista.grafica.controladores;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class PrincipalController {

    @FXML
    private Label tituloSeccion;

    @FXML
    private StackPane contenidoPrincipal;

    @FXML
    private VBox contenidoInicio;

    @FXML
    private void mostrarInicio() {
        tituloSeccion.setText("Inicio");
        contenidoPrincipal.getChildren().setAll(contenidoInicio);
    }

    @FXML
    private void mostrarClientes() {
        mostrarSeccion("Clientes");
    }

    @FXML
    private void mostrarHoteles() {
        mostrarSeccion("Hoteles");
    }

    @FXML
    private void mostrarHabitaciones() {
        mostrarSeccion("Habitaciones");
    }

    @FXML
    private void mostrarReservas() {
        mostrarSeccion("Reservas");
    }

    private void mostrarSeccion(String titulo) {
        tituloSeccion.setText(titulo);

        Label mensaje = new Label("Gestión de " + titulo.toLowerCase());
        mensaje.getStyleClass().add("titulo-bienvenida");

        contenidoPrincipal.getChildren().setAll(mensaje);
    }

    @FXML
    private void salir() {
        Platform.exit();
    }
}