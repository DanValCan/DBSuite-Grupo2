package dbsuite.vista.grafica.controladores;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.Hotel;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class HotelesFXController {

    private Controlador controlador;

    @FXML
    private ComboBox<String> comboTipoBusqueda;

    @FXML
    private TextField campoBusqueda;

    @FXML
    private TableView<Hotel> tablaHoteles;

    @FXML
    private TableColumn<Hotel, Integer> columnaId;

    @FXML
    private TableColumn<Hotel, String> columnaNombre;

    @FXML
    private TableColumn<Hotel, String> columnaCiudad;

    @FXML
    private TableColumn<Hotel, String> columnaCodigoPostal;

    @FXML
    private Button botonBuscar;

    @FXML
    private Button botonMostrarTodos;

    @FXML
    private Button botonAgregar;

    @FXML
    public void initialize() {

        configurarTabla();
        configurarBusqueda();

        botonBuscar.setOnAction(event -> buscarHoteles());
        botonMostrarTodos.setOnAction(event -> mostrarTodos());
        campoBusqueda.setOnAction(event -> buscarHoteles());
        botonAgregar.setOnAction(event -> agregarHotel());
    }

    private void configurarTabla() {

        columnaId.setCellValueFactory(
                new PropertyValueFactory<>("idHotel"));

        columnaNombre.setCellValueFactory(
                new PropertyValueFactory<>("nombre"));

        columnaCiudad.setCellValueFactory(
                new PropertyValueFactory<>("ciudad"));

        columnaCodigoPostal.setCellValueFactory(
                new PropertyValueFactory<>("codigoPostal"));
    }

    private void configurarBusqueda() {

        comboTipoBusqueda.getItems().addAll(
                "ID",
                "Ciudad"
        );

        comboTipoBusqueda.setValue("Ciudad");
    }

    public void setControlador(Controlador controlador) {

        this.controlador = controlador;
        cargarHoteles();
    }

    private void cargarHoteles() {

        tablaHoteles.getItems().setAll(
                controlador.listarHoteles()
        );
    }

    private void buscarHoteles() {

        String texto = campoBusqueda.getText().trim();

        if (texto.isEmpty()) {
            cargarHoteles();
            return;
        }

        if ("ID".equals(comboTipoBusqueda.getValue())) {

            try {

                int id = Integer.parseInt(texto);

                Hotel hotel = controlador.buscarHotelPorId(id);

                tablaHoteles.getItems().clear();

                if (hotel != null) {
                    tablaHoteles.getItems().add(hotel);
                }

            } catch (NumberFormatException e) {

                mostrarAviso("Introduce un ID numérico válido.");
            }

        } else {

            tablaHoteles.getItems().setAll(
                    controlador.buscarHotelesPorCiudad(texto)
            );
        }
    }

    private void mostrarTodos() {

        campoBusqueda.clear();
        cargarHoteles();
    }

    private void agregarHotel() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/formularioHotel.fxml")
            );

            Parent contenido = loader.load();

            FormularioHotelController formularioController =
                    loader.getController();

            formularioController.setControlador(controlador);

            Stage ventana = new Stage();

            ventana.setTitle("Añadir hotel");
            ventana.initOwner(tablaHoteles.getScene().getWindow());
            ventana.initModality(Modality.WINDOW_MODAL);
            ventana.setScene(new Scene(contenido));
            ventana.setResizable(false);

            ventana.showAndWait();

            if (formularioController.isGuardado()) {

                mostrarTodos();

            }

        } catch (IOException e) {

            e.printStackTrace();
            mostrarAviso("No se pudo abrir el formulario de hoteles.");

        }
    }

    private void mostrarAviso(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.WARNING);

        alerta.setTitle("Aviso");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);

        alerta.showAndWait();
    }
}