package dbsuite.vista.controladorvista;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.Cliente;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;


import java.util.List;

import dbsuite.modelo.TipoDocumento;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import java.util.Optional;

public class VC_Clientes {

    private Controlador controlador = new Controlador();

    @FXML
    private ListView<Cliente> lv_lista_clientes;

    @FXML
    private ListView<String> lv_datos_cliente;

    @FXML
    private TextField tf_buscar_nombreapellido;

    @FXML
    private TextField tf_buscar_id;

    @FXML
    private void initialize() {

        configurarListaClientes();
        configurarSeleccionCliente();
        cargarClientes();

    }

    private void cargarClientes() {

        List<Cliente> clientes = controlador.listarClientes();

        ObservableList<Cliente> listaObservable =
                FXCollections.observableArrayList(clientes);

        lv_lista_clientes.setItems(listaObservable);

    }

    private void configurarListaClientes() {

        lv_lista_clientes.setCellFactory(lista -> new ListCell<Cliente>() {

            @Override
            protected void updateItem(Cliente cliente, boolean empty) {

                super.updateItem(cliente, empty);

                if (empty || cliente == null) {
                    setText(null);
                } else {
                    setText(
                            cliente.getIdCliente() + " - " +
                                    cliente.getNombre() + " " +
                                    cliente.getApellido()
                    );
                }
            }
        });
    }

    private void mostrarDatosCliente(Cliente cliente) {

        lv_datos_cliente.getItems().clear();

        if (cliente != null) {

            lv_datos_cliente.getItems().addAll(
                    "ID: " + cliente.getIdCliente(),
                    "Nombre: " + cliente.getNombre(),
                    "Apellido: " + cliente.getApellido(),
                    "Teléfono: " + cliente.getTelefono(),
                    "Email: " + cliente.getEmail(),
                    "Código postal: " + cliente.getCodigoPostal(),
                    "Tipo de documento: " + cliente.getTipoDocumento(),
                    "Número de documento: " + cliente.getNumeroDocumento()
            );

        }
    }

    private void configurarSeleccionCliente() {

        lv_lista_clientes.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, anterior, seleccionado) -> {

                    mostrarDatosCliente(seleccionado);

                });
    }

    @FXML
    private void buscarCliente() {

        String texto = tf_buscar_nombreapellido.getText().trim();
        String id = tf_buscar_id.getText().trim();

        // Limpiar la selección anterior
        lv_lista_clientes.getSelectionModel().clearSelection();
        lv_datos_cliente.getItems().clear();

        // BUSCAR POR ID
        if (!id.isEmpty()) {

            try {
                int idCliente = Integer.parseInt(id);

                Cliente cliente = controlador.buscarClientePorId(idCliente);

                lv_lista_clientes.getItems().clear();

                if (cliente != null) {
                    lv_lista_clientes.getItems().add(cliente);
                }

            } catch (NumberFormatException e) {
                mostrarAviso("El ID debe ser un número entero.");
            }

            // BUSCAR POR NOMBRE O APELLIDO
        } else if (!texto.isEmpty()) {

            List<Cliente> clientes =
                    controlador.buscarClientePorNombreApellido(texto);

            lv_lista_clientes.getItems().setAll(clientes);

            // MOSTRAR TODOS LOS CLIENTES
        } else {

            cargarClientes();

        }
    }

    private void mostrarAviso(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.WARNING);

        alerta.setTitle("Aviso");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);

        alerta.showAndWait();
    }

    @FXML
    private void nuevoCliente() {

        Optional<Cliente> resultado = mostrarFormularioCliente(null);

        resultado.ifPresent(cliente -> {

            if (controlador.agregarCliente(cliente)) {

                tf_buscar_nombreapellido.clear();
                tf_buscar_id.clear();

                cargarClientes();

            } else {

                mostrarAviso("No se ha podido registrar el cliente.");

            }
        });
    }

    @FXML
    private void modificarCliente() {

        Cliente seleccionado = lv_lista_clientes
                .getSelectionModel()
                .getSelectedItem();

        if (seleccionado == null) {

            mostrarAviso("Debes seleccionar un cliente.");
            return;

        }

        Optional<Cliente> resultado =
                mostrarFormularioCliente(seleccionado);

        resultado.ifPresent(cliente -> {

            if (controlador.modificarCliente(cliente)) {

                buscarCliente();

            } else {

                mostrarAviso("No se ha podido modificar el cliente.");

            }
        });
    }

    private Optional<Cliente> mostrarFormularioCliente(Cliente clienteOriginal) {

        Dialog<Cliente> dialogo = new Dialog<>();

        if (clienteOriginal == null) {
            dialogo.setTitle("Nuevo cliente");
            dialogo.setHeaderText("Introduce los datos del nuevo cliente");
        } else {
            dialogo.setTitle("Modificar cliente");
            dialogo.setHeaderText("Modifica los datos del cliente");
        }

        // BOTONES

        ButtonType botonGuardar = new ButtonType(
                "Guardar",
                ButtonBar.ButtonData.OK_DONE
        );

        dialogo.getDialogPane().getButtonTypes().addAll(
                botonGuardar,
                ButtonType.CANCEL
        );

        // CAMPOS DEL FORMULARIO

        TextField nombre = new TextField();
        TextField apellido = new TextField();
        TextField telefono = new TextField();
        TextField email = new TextField();
        TextField codigoPostal = new TextField();
        TextField numeroDocumento = new TextField();

        ComboBox<TipoDocumento> tipoDocumento = new ComboBox<>();

        tipoDocumento.getItems().addAll(TipoDocumento.values());
        tipoDocumento.setValue(TipoDocumento.DNI);

        // CARGAR DATOS SI ESTAMOS MODIFICANDO

        if (clienteOriginal != null) {

            nombre.setText(clienteOriginal.getNombre());
            apellido.setText(clienteOriginal.getApellido());
            telefono.setText(clienteOriginal.getTelefono());
            email.setText(clienteOriginal.getEmail());
            codigoPostal.setText(clienteOriginal.getCodigoPostal());
            numeroDocumento.setText(clienteOriginal.getNumeroDocumento());
            tipoDocumento.setValue(clienteOriginal.getTipoDocumento());

        }

        // ORGANIZAR FORMULARIO

        GridPane formulario = new GridPane();

        formulario.setHgap(15);
        formulario.setVgap(15);
        formulario.setPadding(new Insets(20));

        formulario.add(new Label("Nombre:"), 0, 0);
        formulario.add(nombre, 1, 0);

        formulario.add(new Label("Apellido:"), 0, 1);
        formulario.add(apellido, 1, 1);

        formulario.add(new Label("Teléfono:"), 0, 2);
        formulario.add(telefono, 1, 2);

        formulario.add(new Label("Email:"), 0, 3);
        formulario.add(email, 1, 3);

        formulario.add(new Label("Código postal:"), 0, 4);
        formulario.add(codigoPostal, 1, 4);

        formulario.add(new Label("Tipo de documento:"), 0, 5);
        formulario.add(tipoDocumento, 1, 5);

        formulario.add(new Label("Número de documento:"), 0, 6);
        formulario.add(numeroDocumento, 1, 6);

        dialogo.getDialogPane().setContent(formulario);

        // VALIDAR CAMPOS

        Button guardar = (Button) dialogo.getDialogPane()
                .lookupButton(botonGuardar);

        guardar.disableProperty().bind(
                nombre.textProperty().isEmpty()
                        .or(apellido.textProperty().isEmpty())
                        .or(telefono.textProperty().isEmpty())
                        .or(email.textProperty().isEmpty())
                        .or(codigoPostal.textProperty().isEmpty())
                        .or(numeroDocumento.textProperty().isEmpty())
                        .or(tipoDocumento.valueProperty().isNull())
        );

        // CREAR OBJETO CLIENTE

        dialogo.setResultConverter(boton -> {

            if (boton == botonGuardar) {

                Cliente cliente = new Cliente();

                // CONSERVAR ID SI ESTAMOS MODIFICANDO

                if (clienteOriginal != null) {
                    cliente.setIdCliente(clienteOriginal.getIdCliente());
                }

                cliente.setNombre(nombre.getText().trim());
                cliente.setApellido(apellido.getText().trim());
                cliente.setTelefono(telefono.getText().trim());
                cliente.setEmail(email.getText().trim());
                cliente.setCodigoPostal(codigoPostal.getText().trim());
                cliente.setTipoDocumento(tipoDocumento.getValue());
                cliente.setNumeroDocumento(numeroDocumento.getText().trim());

                return cliente;
            }

            return null;
        });

        return dialogo.showAndWait();
    }

    @FXML
    private void eliminarCliente() {

        // OBTENER CLIENTE SELECCIONADO

        Cliente seleccionado = lv_lista_clientes
                .getSelectionModel()
                .getSelectedItem();

        if (seleccionado == null) {
            mostrarAviso("Debes seleccionar un cliente.");
            return;
        }

        // SOLICITAR CONFIRMACIÓN

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Eliminar cliente");
        confirmacion.setHeaderText("¿Deseas eliminar este cliente?");

        confirmacion.setContentText(
                seleccionado.getNombre() + " " +
                        seleccionado.getApellido() +
                        "\nEsta acción no se puede deshacer."
        );

        Optional<ButtonType> respuesta = confirmacion.showAndWait();

        // ELIMINAR CLIENTE

        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {

            boolean eliminado = controlador.eliminarCliente(
                    seleccionado.getIdCliente()
            );

            if (eliminado) {

                buscarCliente();

            } else {

                mostrarAviso("No se ha podido eliminar el cliente.");

            }
        }
    }
}