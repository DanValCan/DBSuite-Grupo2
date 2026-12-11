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

public class HotelesTab extends Tab {

    private final Controlador controlador;
    private final ObservableList<Hotel> hotelesObservable = FXCollections.observableArrayList();
    private final TableView<Hotel> tablaHoteles = new TableView<>();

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

        configurarTabla();
        pane.setCenter(tablaHoteles);

        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(8);
        form.setPadding(new Insets(12, 0, 0, 0));

        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Nombre del hotel");

        TextField txtCiudad = new TextField();
        txtCiudad.setPromptText("Ciudad");

        TextField txtCp = new TextField();
        txtCp.setPromptText("Código postal");

        Button btnAgregar = new Button("Añadir");
        btnAgregar.setOnAction(e -> {
            Hotel nuevo = new Hotel(
                    txtNombre.getText().trim(),
                    txtCiudad.getText().trim(),
                    txtCp.getText().trim()
            );

            try{
                controlador.agregarHotel(nuevo);
                refrescarTabla();
                txtNombre.clear();
                txtCiudad.clear();
                txtCp.clear();
                mostrarAlerta(Alert.AlertType.INFORMATION, "Hotel añadido correctamente.");
            } catch (Exception ex){
                mostrarAlerta(Alert.AlertType.WARNING, "No se pudo añadir el hotel.");
            }
        });

        Button btnRefrescar = new Button("Actualizar lista");
        btnRefrescar.setOnAction(e -> refrescarTabla());

        form.addRow(0, new Label("Nombre:"), txtNombre, new Label("Ciudad:"), txtCiudad);
        form.addRow(1, new Label("C.P.:"), txtCp, new HBox(8, btnAgregar, btnRefrescar));

        pane.setBottom(new VBox(form));
        return pane;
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
    }

    public void refrescarTabla() {
        hotelesObservable.setAll(controlador.listarHoteles());
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje) {
        Alert alert = new Alert(tipo, mensaje, ButtonType.OK);
        alert.showAndWait();
    }
}
