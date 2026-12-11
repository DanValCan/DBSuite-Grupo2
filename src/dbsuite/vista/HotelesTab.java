package dbsuite.vista;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.Hotel;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.List;

public class HotelesTab extends Tab {

    private final Controlador controlador;
    private final ObservableList<Hotel> hotelesObservable = FXCollections.observableArrayList();
    private final TableView<Hotel> tablaHoteles = new TableView<>();

    private TextField txtNombre;
    private TextField txtCiudad;
    private TextField txtCp;

    public HotelesTab(Controlador controlador) {
        super("Hoteles");
        this.controlador = controlador;
        setClosable(false);
        setContent(crearContenido());
        refrescarTabla();
    }

    private BorderPane crearContenido() {
        BorderPane pane = new BorderPane();
        pane.setPadding(new Insets(12));

        pane.setTop(crearBarraBusqueda());

        configurarTabla();
        pane.setCenter(tablaHoteles);

        pane.setBottom(crearFormularioYAcciones());
        return pane;
    }

    private HBox crearBarraBusqueda() {
        TextField txtBuscarId = new TextField();
        txtBuscarId.setPromptText("ID hotel");
        txtBuscarId.setPrefWidth(100);

        Button btnBuscarId = new Button("Buscar ID");
        btnBuscarId.setOnAction(e -> buscarHotelPorId(txtBuscarId.getText().trim()));

        TextField txtBuscarCiudad = new TextField();
        txtBuscarCiudad.setPromptText("Ciudad");
        txtBuscarCiudad.setPrefWidth(180);

        Button btnBuscarCiudad = new Button("Buscar ciudad");
        btnBuscarCiudad.setOnAction(e -> buscarHotelesPorCiudad(txtBuscarCiudad.getText().trim()));

        Button btnTodos = new Button("Mostrar todos");
        btnTodos.setOnAction(e -> {
            txtBuscarId.clear();
            txtBuscarCiudad.clear();
            refrescarTabla();
        });

        HBox barra = new HBox(8,
                new Label("ID:"), txtBuscarId, btnBuscarId,
                new Label("Ciudad:"), txtBuscarCiudad, btnBuscarCiudad,
                btnTodos
        );
        barra.setPadding(new Insets(0, 0, 10, 0));
        return barra;
    }

    private VBox crearFormularioYAcciones() {
        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(8);
        form.setPadding(new Insets(12, 0, 8, 0));

        txtNombre = new TextField();
        txtNombre.setPromptText("Nombre del hotel");

        txtCiudad = new TextField();
        txtCiudad.setPromptText("Ciudad");

        txtCp = new TextField();
        txtCp.setPromptText("Código postal");

        form.addRow(0, new Label("Nombre:"), txtNombre, new Label("Ciudad:"), txtCiudad);
        form.addRow(1, new Label("C.P.:"), txtCp);

        Button btnAgregar = new Button("Añadir");
        btnAgregar.setOnAction(e -> agregarHotel());

        Button btnLimpiar = new Button("Limpiar");
        btnLimpiar.setOnAction(e -> limpiarCampos());

        HBox botones = new HBox(8, btnAgregar, btnLimpiar);
        return new VBox(form, botones);
    }

    private void configurarTabla() {
        TableColumn<Hotel, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idHotel"));

        TableColumn<Hotel, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<Hotel, String> colCiudad = new TableColumn<>("Ciudad");
        colCiudad.setCellValueFactory(new PropertyValueFactory<>("ciudad"));

        TableColumn<Hotel, String> colCp = new TableColumn<>("C.P.");
        colCp.setCellValueFactory(new PropertyValueFactory<>("codigoPostal"));

        tablaHoteles.getColumns().addAll(colId, colNombre, colCiudad, colCp);
        tablaHoteles.setItems(hotelesObservable);

        tablaHoteles.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, sel) -> {
            if (sel != null) {
                rellenarFormulario(sel);
            }
        });
    }

    private void agregarHotel() {
        try {
            Hotel nuevo = new Hotel(
                    txtNombre.getText().trim(),
                    txtCiudad.getText().trim(),
                    txtCp.getText().trim()
            );
            controlador.agregarHotel(nuevo);
            refrescarTabla();
            limpiarCampos();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Hotel añadido correctamente.");
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al añadir hotel: " + ex.getMessage());
        }
    }

    private void buscarHotelPorId(String textoId) {
        if (textoId.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Introduce un ID de hotel.");
            return;
        }

        try {
            int id = Integer.parseInt(textoId);
            Hotel encontrado = controlador.buscarHotelPorId(id);
            if (encontrado != null) {
                hotelesObservable.setAll(encontrado);
                tablaHoteles.getSelectionModel().select(encontrado);
            } else {
                hotelesObservable.clear();
                mostrarAlerta(Alert.AlertType.INFORMATION, "No se encontró ningún hotel con ID " + id + ".");
            }
        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "El ID debe ser un número entero.");
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al buscar hotel: " + ex.getMessage());
        }
    }

    private void buscarHotelesPorCiudad(String ciudad) {
        if (ciudad.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Introduce una ciudad para buscar.");
            return;
        }

        try {
            List<Hotel> resultados = controlador.buscarHotelesPorCiudad(ciudad);
            hotelesObservable.setAll(resultados);
            if (resultados.isEmpty()) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "No hay hoteles en \"" + ciudad + "\".");
            }
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al buscar hoteles por ciudad: " + ex.getMessage());
        }
    }

    private void rellenarFormulario(Hotel hotel) {
        txtNombre.setText(hotel.getNombre() != null ? hotel.getNombre() : "");
        txtCiudad.setText(hotel.getCiudad() != null ? hotel.getCiudad() : "");
        txtCp.setText(hotel.getCodigoPostal() != null ? hotel.getCodigoPostal() : "");
    }

    private void limpiarCampos() {
        txtNombre.clear();
        txtCiudad.clear();
        txtCp.clear();
        tablaHoteles.getSelectionModel().clearSelection();
    }

    public void refrescarTabla() {
        hotelesObservable.setAll(controlador.listarHoteles());
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje) {
        Alert alert = new Alert(tipo, mensaje, ButtonType.OK);
        alert.showAndWait();
    }
}
