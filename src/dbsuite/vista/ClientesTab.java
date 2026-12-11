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

import java.util.List;

public class ClientesTab extends Tab {

    private final Controlador controlador;
    private final ObservableList<Cliente> clientesObservable = FXCollections.observableArrayList();
    private final TableView<Cliente> tablaClientes = new TableView<>();

    private TextField txtNombre;
    private TextField txtApellido;
    private TextField txtTelefono;
    private TextField txtEmail;
    private TextField txtCp;
    private ComboBox<TipoDocumento> cmbTipoDoc;
    private TextField txtNumDoc;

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

        pane.setTop(crearBarraBusqueda());

        configurarTabla();
        pane.setCenter(tablaClientes);

        pane.setBottom(crearFormularioYAcciones());
        return pane;
    }

    private HBox crearBarraBusqueda() {
        TextField txtBuscarId = new TextField();
        txtBuscarId.setPromptText("ID cliente");
        txtBuscarId.setPrefWidth(100);

        Button btnBuscarId = new Button("Buscar ID");
        btnBuscarId.setOnAction(e -> buscarPorId(txtBuscarId.getText().trim()));

        TextField txtBuscarTexto = new TextField();
        txtBuscarTexto.setPromptText("Nombre o apellido");
        txtBuscarTexto.setPrefWidth(180);

        Button btnBuscarTexto = new Button("Buscar nombre/apellido");
        btnBuscarTexto.setOnAction(e -> buscarPorNombreOApellido(txtBuscarTexto.getText().trim()));

        Button btnTodos = new Button("Mostrar todos");
        btnTodos.setOnAction(e -> {
            txtBuscarId.clear();
            txtBuscarTexto.clear();
            refrescarTabla();
        });

        HBox barra = new HBox(8,
                new Label("ID:"), txtBuscarId, btnBuscarId,
                new Label("Nombre/Apellido:"), txtBuscarTexto, btnBuscarTexto,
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
        txtNombre.setPromptText("Nombre");

        txtApellido = new TextField();
        txtApellido.setPromptText("Apellido");

        txtTelefono = new TextField();
        txtTelefono.setPromptText("Teléfono");

        txtEmail = new TextField();
        txtEmail.setPromptText("Email");

        txtCp = new TextField();
        txtCp.setPromptText("Código postal");

        cmbTipoDoc = new ComboBox<>();
        cmbTipoDoc.getItems().addAll(TipoDocumento.values());
        cmbTipoDoc.getSelectionModel().selectFirst();

        txtNumDoc = new TextField();
        txtNumDoc.setPromptText("Nº documento");

        form.addRow(0, new Label("Nombre:"), txtNombre, new Label("Apellido:"), txtApellido);
        form.addRow(1, new Label("Teléfono:"), txtTelefono, new Label("Email:"), txtEmail);
        form.addRow(2, new Label("C.P.:"), txtCp, new Label("Tipo Doc.:"), cmbTipoDoc);
        form.addRow(3, new Label("Nº Doc.:"), txtNumDoc);

        Button btnAgregar = new Button("Añadir");
        btnAgregar.setOnAction(e -> agregarCliente());

        Button btnModificar = new Button("Modificar");
        btnModificar.setOnAction(e -> modificarCliente());

        Button btnEliminar = new Button("Eliminar");
        btnEliminar.setOnAction(e -> eliminarClienteSeleccionado());

        Button btnLimpiar = new Button("Limpiar");
        btnLimpiar.setOnAction(e -> limpiarCampos());

        HBox botones = new HBox(8, btnAgregar, btnModificar, btnEliminar, btnLimpiar);
        return new VBox(form, botones);
    }

    private void configurarTabla() {
        TableColumn<Cliente, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idCliente"));

        TableColumn<Cliente, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<Cliente, String> colApellido = new TableColumn<>("Apellido");
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));

        TableColumn<Cliente, String> colTelefono = new TableColumn<>("Teléfono");
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));

        TableColumn<Cliente, String> colEmail = new TableColumn<>("Email");
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<Cliente, String> colCp = new TableColumn<>("Código Postal");
        colCp.setCellValueFactory(new PropertyValueFactory<>("codigoPostal"));

        TableColumn<Cliente, TipoDocumento> colTipoDoc = new TableColumn<>("Tipo Doc.");
        colTipoDoc.setCellValueFactory(new PropertyValueFactory<>("tipoDocumento"));

        TableColumn<Cliente, String> colNumDoc = new TableColumn<>("Nº Doc.");
        colNumDoc.setCellValueFactory(new PropertyValueFactory<>("numeroDocumento"));

        tablaClientes.getColumns().addAll(colId, colNombre, colApellido, colTelefono, colEmail, colCp, colTipoDoc, colNumDoc);
        tablaClientes.setItems(clientesObservable);

        // Al seleccionar una fila, carga sus datos en el formulario para modificarlos
        tablaClientes.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, sel) -> {
            if (sel != null) {
                rellenarFormulario(sel);
            }
        });
    }

    private void agregarCliente() {
        Cliente nuevo = construirClienteDesdeFormulario(null);
        if (controlador.agregarCliente(nuevo)) {
            refrescarTabla();
            limpiarCampos();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Cliente añadido correctamente.");
        } else {
            mostrarAlerta(Alert.AlertType.WARNING, "No se pudo añadir el cliente.");
        }
    }

    private void modificarCliente() {
        Cliente seleccionado = tablaClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona primero un cliente en la tabla.");
            return;
        }

        Cliente actualizado = construirClienteDesdeFormulario(seleccionado);
        // Ajusta el nombre del método a tu Controlador (p. ej. modificarCliente / actualizarCliente)
        if (controlador.modificarCliente(actualizado)) {
            refrescarTabla();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Cliente modificado correctamente.");
        } else {
            mostrarAlerta(Alert.AlertType.WARNING, "No se pudo modificar el cliente.");
        }
    }

    private void eliminarClienteSeleccionado() {
        Cliente seleccionado = tablaClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona primero un cliente en la tabla.");
            return;
        }

        Alert confirm = new Alert(
                Alert.AlertType.CONFIRMATION,
                "¿Eliminar al cliente " + seleccionado.getNombre() + " " + seleccionado.getApellido() + "?",
                ButtonType.YES,
                ButtonType.NO
        );
        if (confirm.showAndWait().orElse(ButtonType.NO) != ButtonType.YES) {
            return;
        }

        // Ajusta el nombre del método a tu Controlador (p. ej. eliminarCliente / borrarCliente)
        if (controlador.eliminarCliente(seleccionado.getIdCliente())) {
            refrescarTabla();
            limpiarCampos();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Cliente eliminado correctamente.");
        } else {
            mostrarAlerta(Alert.AlertType.WARNING, "No se pudo eliminar el cliente.");
        }
    }

    private void buscarPorId(String textoId) {
        if (textoId.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Introduce un ID de cliente.");
            return;
        }

        try {
            int id = Integer.parseInt(textoId);
            // Ajusta el nombre del método a tu Controlador (p. ej. buscarClientePorId / obtenerCliente)
            Cliente encontrado = controlador.buscarClientePorId(id);
            if (encontrado != null) {
                clientesObservable.setAll(encontrado);
                tablaClientes.getSelectionModel().select(encontrado);
            } else {
                clientesObservable.clear();
                mostrarAlerta(Alert.AlertType.INFORMATION, "No se encontró ningún cliente con ID " + id + ".");
            }
        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "El ID debe ser un número entero.");
        }
    }

    private void buscarPorNombreOApellido(String texto) {
        if (texto.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Introduce un nombre o apellido para buscar.");
            return;
        }

        // Ajusta el nombre del método a tu Controlador (p. ej. buscarClientesPorNombreOApellido / buscarClientes)
        List<Cliente> resultados = controlador.buscarClientePorNombreApellido(texto);
        clientesObservable.setAll(resultados);
        if (resultados.isEmpty()) {
            mostrarAlerta(Alert.AlertType.INFORMATION, "No hay clientes que coincidan con \"" + texto + "\".");
        }
    }

    private Cliente construirClienteDesdeFormulario(Cliente base) {
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String email = txtEmail.getText().trim();
        String codigoPostal = txtCp.getText().trim();
        TipoDocumento tipoDoc = cmbTipoDoc.getValue();
        String numDoc = txtNumDoc.getText().trim();

        if (base != null) {
            base.setNombre(nombre);
            base.setApellido(apellido);
            base.setTelefono(telefono);
            base.setEmail(email);
            base.setCodigoPostal(codigoPostal);
            base.setTipoDocumento(tipoDoc);
            base.setNumeroDocumento(numDoc);

            return base;
        }

        // Sustituye los argumentos por los que acepte el constructor público de Cliente
        return new Cliente(nombre, apellido, telefono, email, codigoPostal, tipoDoc, numDoc);
    }

    private void rellenarFormulario(Cliente cliente) {
        txtNombre.setText(cliente.getNombre() != null ? cliente.getNombre() : "");
        txtApellido.setText(cliente.getApellido() != null ? cliente.getApellido() : "");
        txtTelefono.setText(cliente.getTelefono() != null ? cliente.getTelefono() : "");
        txtEmail.setText(cliente.getEmail() != null ? cliente.getEmail() : "");
        txtCp.setText(cliente.getCodigoPostal() != null ? cliente.getCodigoPostal() : "");
        if (cliente.getTipoDocumento() != null) {
            cmbTipoDoc.setValue(cliente.getTipoDocumento());
        }
        txtNumDoc.setText(cliente.getNumeroDocumento() != null ? cliente.getNumeroDocumento() : "");
    }

    private void limpiarCampos() {
        txtNombre.clear();
        txtApellido.clear();
        txtTelefono.clear();
        txtEmail.clear();
        txtCp.clear();
        txtNumDoc.clear();
        if (!cmbTipoDoc.getItems().isEmpty()) {
            cmbTipoDoc.getSelectionModel().selectFirst();
        }
        tablaClientes.getSelectionModel().clearSelection();
    }

    private void refrescarTabla() {
        clientesObservable.setAll(controlador.listarClientes());
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje) {
        Alert alert = new Alert(tipo, mensaje, ButtonType.OK);
        alert.showAndWait();
    }
}
