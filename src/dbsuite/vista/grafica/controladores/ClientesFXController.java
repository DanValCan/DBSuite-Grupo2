package dbsuite.vista.grafica.controladores;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.Cliente;
import dbsuite.modelo.TipoDocumento;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class ClientesFXController {

    private Controlador controlador;

    @FXML
    private ComboBox<String> comboTipoBusqueda;

    @FXML
    private TextField campoBusqueda;

    @FXML
    private TableView<Cliente> tablaClientes;

    @FXML
    private TableColumn<Cliente, Integer> columnaId;

    @FXML
    private TableColumn<Cliente, String> columnaNombre;

    @FXML
    private TableColumn<Cliente, String> columnaApellido;

    @FXML
    private TableColumn<Cliente, String> columnaTelefono;

    @FXML
    private TableColumn<Cliente, String> columnaEmail;

    @FXML
    private TableColumn<Cliente, String> columnaCodigoPostal;

    @FXML
    private TableColumn<Cliente, TipoDocumento> columnaTipoDocumento;

    @FXML
    private TableColumn<Cliente, String> columnaNumeroDocumento;

    @FXML
    private Button botonBuscar;

    @FXML
    private Button botonMostrarTodos;

    @FXML
    private Button botonAgregar;

    @FXML
    private Button botonModificar;

    @FXML
    private Button botonEliminar;

    @FXML
    private void initialize() {

        configurarTabla();
        configurarBusqueda();

        botonBuscar.setOnAction(event -> buscarClientes());
        botonMostrarTodos.setOnAction(event -> mostrarTodos());
        botonAgregar.setOnAction(event -> agregarCliente());
        botonModificar.setOnAction(event -> modificarCliente());
        botonEliminar.setOnAction(event -> eliminarCliente());

        campoBusqueda.setOnAction(event -> buscarClientes());

    }

    private void configurarTabla() {

        columnaId.setCellValueFactory(
                new PropertyValueFactory<>("idCliente"));

        columnaNombre.setCellValueFactory(
                new PropertyValueFactory<>("nombre"));

        columnaApellido.setCellValueFactory(
                new PropertyValueFactory<>("apellido"));

        columnaTelefono.setCellValueFactory(
                new PropertyValueFactory<>("telefono"));

        columnaEmail.setCellValueFactory(
                new PropertyValueFactory<>("email"));

        columnaCodigoPostal.setCellValueFactory(
                new PropertyValueFactory<>("codigoPostal"));

        columnaTipoDocumento.setCellValueFactory(
                new PropertyValueFactory<>("tipoDocumento"));

        columnaNumeroDocumento.setCellValueFactory(
                new PropertyValueFactory<>("numeroDocumento"));

    }

    private void configurarBusqueda() {

        comboTipoBusqueda.getItems().addAll(
                "ID",
                "Nombre o apellido"
        );

        comboTipoBusqueda.setValue("Nombre o apellido");

    }

    public void setControlador(Controlador controlador) {

        this.controlador = controlador;

        cargarClientes();

    }

    private void cargarClientes() {

        tablaClientes.getItems().setAll(
                controlador.listarClientes()
        );

    }

    private void buscarClientes() {

        String texto = campoBusqueda.getText().trim();

        if (texto.isEmpty()) {
            cargarClientes();
            return;
        }

        if ("ID".equals(comboTipoBusqueda.getValue())) {

            try {

                int id = Integer.parseInt(texto);

                Cliente cliente = controlador.buscarClientePorId(id);

                tablaClientes.getItems().clear();

                if (cliente != null) {
                    tablaClientes.getItems().add(cliente);
                }

            } catch (NumberFormatException e) {

                mostrarAviso("Introduce un ID numérico válido.");

            }

        } else {

            tablaClientes.getItems().setAll(
                    controlador.buscarClientePorNombreApellido(texto)
            );

        }

    }

    private void mostrarTodos() {

        campoBusqueda.clear();
        cargarClientes();

    }

    private void agregarCliente() {

        abrirFormularioCliente(null);

    }

    private void modificarCliente() {

        Cliente clienteSeleccionado =
                tablaClientes.getSelectionModel().getSelectedItem();

        if (clienteSeleccionado == null) {

            mostrarAviso("Selecciona el cliente que deseas modificar.");
            return;

        }

        abrirFormularioCliente(clienteSeleccionado);

    }

    private void eliminarCliente() {

        Cliente clienteSeleccionado =
                tablaClientes.getSelectionModel().getSelectedItem();

        if (clienteSeleccionado == null) {

            mostrarAviso("Selecciona el cliente que deseas eliminar.");
            return;

        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Eliminar cliente");
        confirmacion.setHeaderText("Confirmar eliminación");

        confirmacion.setContentText(
                "¿Estás seguro de que deseas eliminar a "
                        + clienteSeleccionado.getNombre() + " "
                        + clienteSeleccionado.getApellido() + "?\n\n"
                        + "Esta acción no se puede deshacer."
        );

        ButtonType botonConfirmar =
                new ButtonType("Eliminar", ButtonBar.ButtonData.OK_DONE);

        ButtonType botonCancelar =
                new ButtonType("Cancelar", ButtonBar.ButtonData.CANCEL_CLOSE);

        confirmacion.getButtonTypes().setAll(
                botonConfirmar,
                botonCancelar
        );

        confirmacion.initOwner(
                tablaClientes.getScene().getWindow()
        );

        if (confirmacion.showAndWait().orElse(botonCancelar)
                != botonConfirmar) {

            return;

        }

        boolean resultado;

        try {

            resultado = controlador.eliminarCliente(
                    clienteSeleccionado.getIdCliente()
            );

        } catch (RuntimeException e) {

            mostrarAviso("Se ha producido un error al eliminar el cliente.");
            return;

        }

        if (resultado) {

            mostrarTodos();

        } else {

            mostrarAviso(
                    "No se pudo eliminar el cliente. "
                            + "Es posible que tenga reservas asociadas."
            );

        }

    }

    private void abrirFormularioCliente(Cliente cliente) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/formularioCliente.fxml")
            );

            Parent contenido = loader.load();

            FormularioClienteController formularioController =
                    loader.getController();

            formularioController.setControlador(controlador);

            if (cliente != null) {

                formularioController.setCliente(cliente);

            }

            Stage ventana = new Stage();

            ventana.setTitle(
                    cliente == null ? "Añadir cliente" : "Modificar cliente"
            );

            ventana.initOwner(tablaClientes.getScene().getWindow());
            ventana.initModality(Modality.WINDOW_MODAL);

            ventana.setScene(new Scene(contenido));
            ventana.setResizable(false);

            ventana.showAndWait();

            if (formularioController.isGuardado()) {

                mostrarTodos();

            }

        } catch (IOException e) {

            e.printStackTrace();
            mostrarAviso("No se pudo abrir el formulario de clientes.");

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