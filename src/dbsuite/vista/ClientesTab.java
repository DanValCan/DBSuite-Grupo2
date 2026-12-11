package dbsuite.vista;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.Cliente;
import dbsuite.modelo.TipoDocumento;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ClientesTab extends Tab {

    private final Controlador controlador;
    private final ObservableList<Cliente> clientesObservable = FXCollections.observableArrayList();
    private final TableView<Cliente> tablaClientes = new TableView<>();

    public ClientesTab(Controlador controlador) {
        super("Clientes");
        this.controlador = controlador;
        setClosable(false);
        setContent(crearContenido());
        refrescarTabla();
    }

    private BorderPane crearContenido() {
        BorderPane pane = new BorderPane();
        pane.setPadding(new Insets(12));

        configurarTabla();
        pane.setCenter(tablaClientes);

        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(8);
        form.setPadding(new Insets(12, 0, 0, 0));

        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Nombre");

        TextField txtApellido = new TextField();
        txtApellido.setPromptText("Apellido");

        TextField txtTelefono = new TextField();
        txtTelefono.setPromptText("Teléfono");

        TextField txtEmail = new TextField();
        txtEmail.setPromptText("Email");

        TextField txtCp = new TextField();
        txtCp.setPromptText("Código postal");

        ComboBox<TipoDocumento> cmbTipoDoc = new ComboBox<>();
        cmbTipoDoc.getItems().setAll(TipoDocumento.values());
        cmbTipoDoc.getSelectionModel().selectFirst();

        TextField txtNumDoc = new TextField();
        txtNumDoc.setPromptText("Nº documento");

        Button btnAgregar = new Button("Añadir");
        btnAgregar.setOnAction(e -> {
            Cliente nuevo = new Cliente(
                    txtNombre.getText().trim(),
                    txtApellido.getText().trim(),
                    txtTelefono.getText().trim(),
                    txtEmail.getText().trim(),
                    txtCp.getText().trim(),
                    cmbTipoDoc.getValue(),
                    txtNumDoc.getText().trim()
            );

            if (controlador.agregarCliente(nuevo)) {
                refrescarTabla();
                txtNombre.clear();
                txtApellido.clear();
                txtTelefono.clear();
                txtEmail.clear();
                txtCp.clear();
                txtNumDoc.clear();
                mostrarAlerta(Alert.AlertType.INFORMATION, "Cliente añadido correctamente.");
            } else {
                mostrarAlerta(Alert.AlertType.WARNING, "No se pudo añadir el cliente.");
            }
        });

        Button btnRefrescar = new Button("Actualizar lista");
        btnRefrescar.setOnAction(e -> refrescarTabla());

        form.addRow(0, new Label("Nombre:"), txtNombre, new Label("Apellido:"), txtApellido);
        form.addRow(1, new Label("Teléfono:"), txtTelefono, new Label("Email:"), txtEmail);
        form.addRow(2, new Label("C.P.:"), txtCp, new Label("Tipo doc.:"), cmbTipoDoc);
        form.addRow(3, new Label("Nº doc.:"), txtNumDoc, new HBox(8, btnAgregar, btnRefrescar));

        VBox bottomBox = new VBox(form);
        pane.setBottom(bottomBox);

        return pane;
    }

    private void configurarTabla() {
        TableColumn<Cliente, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idCliente"));

        TableColumn<Cliente, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<Cliente, String> colApellido = new TableColumn<>("Apellido");
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));

        TableColumn<Cliente, String> colEmail = new TableColumn<>("Email");
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<Cliente, TipoDocumento> colTipoDoc = new TableColumn<>("Tipo Doc.");
        colTipoDoc.setCellValueFactory(new PropertyValueFactory<>("tipoDocumento"));

        TableColumn<Cliente, String> colNumDoc = new TableColumn<>("Nº Doc.");
        colNumDoc.setCellValueFactory(new PropertyValueFactory<>("numeroDocumento"));

        tablaClientes.getColumns().addAll(colId, colNombre, colApellido, colEmail, colTipoDoc, colNumDoc);
        tablaClientes.setItems(clientesObservable);
    }

    private void refrescarTabla() {
        clientesObservable.setAll(controlador.listarClientes());
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje) {
        Alert alert = new Alert(tipo, mensaje, ButtonType.OK);
        alert.showAndWait();
    }
}
