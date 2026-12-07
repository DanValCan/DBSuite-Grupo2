package dbsuite.vista.grafica.controladores;

import dbsuite.controlador.Controlador;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class PrincipalController {

    private final Controlador controlador = new Controlador();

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

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/clientes.fxml"));

            Parent vistaClientes = loader.load();

            ClientesFXController clientesController =
                    loader.getController();

            clientesController.setControlador(controlador);

            tituloSeccion.setText("Clientes");

            contenidoPrincipal.getChildren().setAll(vistaClientes);

        } catch (IOException e) {

            Alert alerta = new Alert(Alert.AlertType.ERROR);

            alerta.setTitle("Error");
            alerta.setHeaderText(
                    "No se pudo cargar la pantalla de clientes");
            alerta.setContentText(e.getMessage());

            alerta.showAndWait();
        }
    }

    @FXML
    private void mostrarHoteles() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/hoteles.fxml"));

            Parent vistaHoteles = loader.load();

            HotelesFXController hotelesController =
                    loader.getController();

            hotelesController.setControlador(controlador);

            tituloSeccion.setText("Hoteles");

            contenidoPrincipal.getChildren().setAll(vistaHoteles);

        } catch (IOException e) {

            Alert alerta = new Alert(Alert.AlertType.ERROR);

            alerta.setTitle("Error");
            alerta.setHeaderText(
                    "No se pudo cargar la pantalla de hoteles");
            alerta.setContentText(e.getMessage());

            alerta.showAndWait();
        }
    }

    @FXML
    private void mostrarHabitaciones() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/habitaciones.fxml"));

            Parent vistaHabitaciones = loader.load();

            HabitacionesFXController habitacionesController =
                    loader.getController();

            habitacionesController.setControlador(controlador);

            tituloSeccion.setText("Habitaciones");

            contenidoPrincipal.getChildren().setAll(vistaHabitaciones);

        } catch (IOException e) {

            Alert alerta = new Alert(Alert.AlertType.ERROR);

            alerta.setTitle("Error");
            alerta.setHeaderText(
                    "No se pudo cargar la pantalla de habitaciones");
            alerta.setContentText(e.getMessage());

            alerta.showAndWait();
        }
    }

    @FXML
    private void mostrarReservas() {

        mostrarSeccion("Reservas");
    }

    private void mostrarSeccion(String titulo) {

        tituloSeccion.setText(titulo);

        Label mensaje = new Label(
                "Gestión de " + titulo.toLowerCase());

        mensaje.getStyleClass().add("titulo-bienvenida");

        contenidoPrincipal.getChildren().setAll(mensaje);
    }

    @FXML
    private void salir() {

        Platform.exit();
    }
}