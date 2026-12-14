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

    // Mostrar la pantalla de inicio
    @FXML
    private void mostrarInicio() {

        tituloSeccion.setText("Inicio");

        contenidoPrincipal.getChildren().setAll(contenidoInicio);
    }

    // Mostrar la pantalla de clientes
    @FXML
    private void mostrarClientes() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/clientes.fxml")
            );

            Parent vista = loader.load();

            ClientesFXController clientesController =
                    loader.getController();

            clientesController.setControlador(controlador);

            tituloSeccion.setText("Clientes");

            contenidoPrincipal.getChildren().setAll(vista);

        } catch (IOException e) {

            e.printStackTrace();

            Alert alerta = new Alert(Alert.AlertType.ERROR);

            alerta.setTitle("Error");
            alerta.setHeaderText(
                    "No se pudo cargar la pantalla de clientes"
            );
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    // Mostrar la pantalla de hoteles
    @FXML
    private void mostrarHoteles() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/hoteles.fxml")
            );

            Parent vista = loader.load();

            HotelesFXController hotelesController =
                    loader.getController();

            hotelesController.setControlador(controlador);

            tituloSeccion.setText("Hoteles");

            contenidoPrincipal.getChildren().setAll(vista);

        } catch (IOException e) {

            e.printStackTrace();

            Alert alerta = new Alert(Alert.AlertType.ERROR);

            alerta.setTitle("Error");
            alerta.setHeaderText(
                    "No se pudo cargar la pantalla de hoteles"
            );
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    // Mostrar la pantalla de habitaciones
    @FXML
    private void mostrarHabitaciones() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/habitaciones.fxml")
            );

            Parent vista = loader.load();

            HabitacionesFXController habitacionesController =
                    loader.getController();

            habitacionesController.setControlador(controlador);

            tituloSeccion.setText("Habitaciones");

            contenidoPrincipal.getChildren().setAll(vista);

        } catch (IOException e) {

            e.printStackTrace();

            Alert alerta = new Alert(Alert.AlertType.ERROR);

            alerta.setTitle("Error");
            alerta.setHeaderText(
                    "No se pudo cargar la pantalla de habitaciones"
            );
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    // Mostrar la pantalla de reservas
    @FXML
    private void mostrarReservas() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/reservas.fxml")
            );

            Parent vista = loader.load();

            ReservasFXController reservasController =
                    loader.getController();

            reservasController.setControlador(controlador);

            tituloSeccion.setText("Reservas");

            contenidoPrincipal.getChildren().setAll(vista);

        } catch (IOException e) {

            e.printStackTrace();

            Alert alerta = new Alert(Alert.AlertType.ERROR);

            alerta.setTitle("Error");
            alerta.setHeaderText(
                    "No se pudo cargar la pantalla de reservas"
            );
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }

    // Cerrar la aplicación
    @FXML
    private void salir() {

        Platform.exit();
    }
}
