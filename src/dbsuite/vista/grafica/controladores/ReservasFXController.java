package dbsuite.vista.grafica.controladores;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.*;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReservasFXController {

    private Controlador controlador;

    private final Map<Integer, String> nombresClientes =
            new HashMap<>();

    private final Map<Integer, String> nombresHoteles =
            new HashMap<>();

    private final Map<Integer, List<Habitacion>> habitacionesReservas =
            new HashMap<>();

    // Componentes de búsqueda
    @FXML
    private ComboBox<String> comboTipoBusqueda;

    @FXML
    private TextField campoBusqueda;

    @FXML
    private ComboBox<Cliente> comboCliente;

    @FXML
    private ComboBox<Hotel> comboHotel;

    @FXML
    private DatePicker campoFecha;

    @FXML
    private ComboBox<EstadoReserva> comboEstado;

    // Tabla de reservas
    @FXML
    private TableView<Reserva> tablaReservas;

    @FXML
    private TableColumn<Reserva, Integer> columnaId;

    @FXML
    private TableColumn<Reserva, String> columnaCliente;

    @FXML
    private TableColumn<Reserva, String> columnaHotel;

    @FXML
    private TableColumn<Reserva, String> columnaHabitaciones;

    @FXML
    private TableColumn<Reserva, String> columnaFechaEntrada;

    @FXML
    private TableColumn<Reserva, String> columnaFechaSalida;

    @FXML
    private TableColumn<Reserva, Integer> columnaPersonas;

    @FXML
    private TableColumn<Reserva, Double> columnaImporte;

    @FXML
    private TableColumn<Reserva, EstadoReserva> columnaEstado;

    @FXML
    private Label labelResultados;

    // Botones
    @FXML
    private Button botonBuscar;

    @FXML
    private Button botonMostrarTodas;

    @FXML
    private Button botonAgregar;

    @FXML
    private Button botonModificar;

    @FXML
    private Button botonCancelar;

    // Inicialización del controlador gráfico
    @FXML
    public void initialize() {

        configurarTabla();
        configurarSelectores();
        configurarBusqueda();

        botonBuscar.setOnAction(
                event -> buscarReservas()
        );

        botonMostrarTodas.setOnAction(
                event -> mostrarTodas()
        );

        campoBusqueda.setOnAction(
                event -> buscarReservas()
        );

        botonAgregar.setOnAction(
                event -> abrirFormularioReserva(null)
        );

        botonModificar.setOnAction(
                event -> modificarReserva()
        );

        botonCancelar.setOnAction(
                event -> cancelarReserva()
        );

        actualizarCamposBusqueda();
    }

    // Recibir el controlador principal
    public void setControlador(Controlador controlador) {

        this.controlador = controlador;

        cargarSelectores();
        cargarReservas();
    }

    // Configurar las columnas de la tabla
    private void configurarTabla() {

        columnaId.setCellValueFactory(
                new PropertyValueFactory<>("idReserva")
        );

        columnaPersonas.setCellValueFactory(
                new PropertyValueFactory<>("numeroPersonas")
        );

        columnaImporte.setCellValueFactory(
                new PropertyValueFactory<>("importeTotal")
        );

        columnaEstado.setCellValueFactory(
                new PropertyValueFactory<>("estado")
        );

        columnaCliente.setCellValueFactory(datos ->
                new SimpleStringProperty(
                        obtenerNombreCliente(datos.getValue())
                )
        );

        columnaHotel.setCellValueFactory(datos ->
                new SimpleStringProperty(
                        obtenerNombreHotel(datos.getValue())
                )
        );

        columnaHabitaciones.setCellValueFactory(datos ->
                new SimpleStringProperty(
                        obtenerNumerosHabitaciones(datos.getValue())
                )
        );

        columnaFechaEntrada.setCellValueFactory(datos ->
                new SimpleStringProperty(
                        formatearFecha(datos.getValue().getFechaEntrada())
                )
        );

        columnaFechaSalida.setCellValueFactory(datos ->
                new SimpleStringProperty(
                        formatearFecha(datos.getValue().getFechaSalida())
                )
        );

        columnaImporte.setCellFactory(columna -> new TableCell<>() {

            @Override
            protected void updateItem(Double importe, boolean empty) {

                super.updateItem(importe, empty);

                if (empty || importe == null) {

                    setText(null);

                } else {

                    setText(String.format("%.2f €", importe));
                }
            }
        });
    }

    // Configurar los selectores
    private void configurarSelectores() {

        comboCliente.setConverter(new StringConverter<>() {

            @Override
            public String toString(Cliente cliente) {

                if (cliente == null) {
                    return "";
                }

                return cliente.getNombre() + " "
                        + cliente.getApellido()
                        + " (ID: " + cliente.getIdCliente() + ")";
            }

            @Override
            public Cliente fromString(String texto) {
                return null;
            }
        });

        comboHotel.setConverter(new StringConverter<>() {

            @Override
            public String toString(Hotel hotel) {

                if (hotel == null) {
                    return "";
                }

                return hotel.getNombre() + " - " + hotel.getCiudad();
            }

            @Override
            public Hotel fromString(String texto) {
                return null;
            }
        });

        comboEstado.getItems().setAll(
                EstadoReserva.values()
        );
    }

    // Cargar clientes y hoteles
    private void cargarSelectores() {

        List<Cliente> clientes = controlador.listarClientes();
        List<Hotel> hoteles = controlador.listarHoteles();

        comboCliente.getItems().setAll(clientes);
        comboHotel.getItems().setAll(hoteles);

        nombresClientes.clear();
        nombresHoteles.clear();

        for (Cliente cliente : clientes) {

            nombresClientes.put(
                    cliente.getIdCliente(),
                    cliente.getNombre() + " " + cliente.getApellido()
            );
        }

        for (Hotel hotel : hoteles) {

            nombresHoteles.put(
                    hotel.getIdHotel(),
                    hotel.getNombre()
            );
        }
    }

    // Configurar los tipos de búsqueda
    private void configurarBusqueda() {

        comboTipoBusqueda.getItems().setAll(
                "ID",
                "Cliente",
                "Hotel",
                "Fecha de entrada",
                "Fecha de salida",
                "Estado"
        );

        comboTipoBusqueda.setValue("ID");

        comboTipoBusqueda.valueProperty().addListener(
                (observable, anterior, nuevo) ->
                        actualizarCamposBusqueda()
        );
    }

    // Mostrar el componente correspondiente al filtro
    private void actualizarCamposBusqueda() {

        String tipo = comboTipoBusqueda.getValue();

        campoBusqueda.clear();
        comboCliente.getSelectionModel().clearSelection();
        comboHotel.getSelectionModel().clearSelection();
        comboEstado.getSelectionModel().clearSelection();
        campoFecha.setValue(null);

        boolean mostrarId = "ID".equals(tipo);
        boolean mostrarCliente = "Cliente".equals(tipo);
        boolean mostrarHotel = "Hotel".equals(tipo);
        boolean mostrarEstado = "Estado".equals(tipo);

        boolean mostrarFecha = "Fecha de entrada".equals(tipo)
                || "Fecha de salida".equals(tipo);

        campoBusqueda.setVisible(mostrarId);
        campoBusqueda.setManaged(mostrarId);

        comboCliente.setVisible(mostrarCliente);
        comboCliente.setManaged(mostrarCliente);

        comboHotel.setVisible(mostrarHotel);
        comboHotel.setManaged(mostrarHotel);

        campoFecha.setVisible(mostrarFecha);
        campoFecha.setManaged(mostrarFecha);

        comboEstado.setVisible(mostrarEstado);
        comboEstado.setManaged(mostrarEstado);

        campoBusqueda.setPromptText("Introducir ID...");
    }

    // Cargar todas las reservas
    private void cargarReservas() {

        if (controlador == null) {
            return;
        }

        mostrarReservas(controlador.listarReservas());
    }

    // Mostrar una lista de reservas
    private void mostrarReservas(List<Reserva> reservas) {

        habitacionesReservas.clear();

        if (reservas == null) {

            tablaReservas.getItems().clear();

            actualizarContador();
            return;
        }

        for (Reserva reserva : reservas) {

            List<Habitacion> habitaciones =
                    controlador.obtenerHabitacionesPorReserva(reserva);

            habitacionesReservas.put(
                    reserva.getIdReserva(),
                    habitaciones == null ? List.of() : habitaciones
            );
        }

        tablaReservas.getItems().setAll(reservas);
        tablaReservas.refresh();

        actualizarContador();
    }

    // Obtener el nombre completo del cliente
    private String obtenerNombreCliente(Reserva reserva) {

        return nombresClientes.getOrDefault(
                reserva.getIdCliente(),
                "Cliente no encontrado"
        );
    }

    // Obtener el nombre del hotel
    private String obtenerNombreHotel(Reserva reserva) {

        List<Habitacion> habitaciones =
                habitacionesReservas.getOrDefault(
                        reserva.getIdReserva(),
                        List.of()
                );

        if (habitaciones.isEmpty()) {
            return "Sin hotel asociado";
        }

        return habitaciones.stream()
                .map(habitacion -> nombresHoteles.getOrDefault(
                        habitacion.getIdHotel(),
                        "Hotel no encontrado"
                ))
                .distinct()
                .collect(Collectors.joining(", "));
    }

    // Obtener los números de las habitaciones
    private String obtenerNumerosHabitaciones(Reserva reserva) {

        List<Habitacion> habitaciones =
                habitacionesReservas.getOrDefault(
                        reserva.getIdReserva(),
                        List.of()
                );

        if (habitaciones.isEmpty()) {
            return "Sin habitaciones";
        }

        return habitaciones.stream()
                .map(Habitacion::getNumeroHabitacion)
                .sorted()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));
    }

    // Formatear las fechas
    private String formatearFecha(LocalDate fecha) {

        if (fecha == null) {
            return "";
        }

        return fecha.format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy")
        );
    }

    // Actualizar el contador
    private void actualizarContador() {

        labelResultados.setText(
                "Reservas mostradas: "
                        + tablaReservas.getItems().size()
        );
    }

    // Ejecutar la búsqueda seleccionada
    private void buscarReservas() {

        if (controlador == null) {
            return;
        }

        String tipo = comboTipoBusqueda.getValue();

        if (tipo == null) {

            mostrarAviso("Selecciona un tipo de búsqueda.");
            return;
        }

        try {

            switch (tipo) {

                case "ID" -> {

                    String texto = campoBusqueda.getText().trim();

                    if (texto.isEmpty()) {

                        mostrarAviso("Introduce el ID de la reserva.");
                        return;
                    }

                    int id = Integer.parseInt(texto);

                    if (id <= 0) {

                        mostrarAviso("El ID debe ser mayor que cero.");
                        return;
                    }

                    Reserva reserva =
                            controlador.buscarReservaPorId(id);

                    mostrarReservas(
                            reserva == null
                                    ? List.of()
                                    : List.of(reserva)
                    );
                }

                case "Cliente" -> {

                    Cliente cliente = comboCliente.getValue();

                    if (cliente == null) {

                        mostrarAviso("Selecciona un cliente.");
                        return;
                    }

                    mostrarReservas(
                            controlador.buscarReservasPorCliente(
                                    cliente.getIdCliente()
                            )
                    );
                }

                case "Hotel" -> {

                    Hotel hotel = comboHotel.getValue();

                    if (hotel == null) {

                        mostrarAviso("Selecciona un hotel.");
                        return;
                    }

                    mostrarReservas(
                            controlador.buscarReservasPorHotel(
                                    hotel.getIdHotel()
                            )
                    );
                }

                case "Fecha de entrada" -> {

                    LocalDate fecha = campoFecha.getValue();

                    if (fecha == null) {

                        mostrarAviso("Selecciona una fecha de entrada.");
                        return;
                    }

                    mostrarReservas(
                            controlador.buscarReservasPorFechaEntrada(
                                    fecha
                            )
                    );
                }

                case "Fecha de salida" -> {

                    LocalDate fecha = campoFecha.getValue();

                    if (fecha == null) {

                        mostrarAviso("Selecciona una fecha de salida.");
                        return;
                    }

                    mostrarReservas(
                            controlador.buscarReservasPorFechaSalida(
                                    fecha
                            )
                    );
                }

                case "Estado" -> {

                    EstadoReserva estado = comboEstado.getValue();

                    if (estado == null) {

                        mostrarAviso("Selecciona un estado.");
                        return;
                    }

                    mostrarReservas(
                            controlador.buscarReservasPorEstado(
                                    estado
                            )
                    );
                }

                default -> mostrarAviso(
                        "Tipo de búsqueda no válido."
                );
            }

        } catch (NumberFormatException e) {

            mostrarAviso("Introduce un ID numérico válido.");

        } catch (RuntimeException e) {

            e.printStackTrace();

            mostrarAviso(
                    "Se produjo un error al buscar las reservas."
            );
        }
    }

    // Restablecer filtros y mostrar todas las reservas
    private void mostrarTodas() {

        actualizarCamposBusqueda();
        cargarReservas();
    }

    // Abrir el formulario de creación o modificación
    private void abrirFormularioReserva(Reserva reserva) {

        if (controlador == null) {
            return;
        }

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/fxml/formularioReserva.fxml"
                    )
            );

            Parent vista = loader.load();

            FormularioReservaController formularioController =
                    loader.getController();

            formularioController.setControlador(controlador);

            if (reserva != null) {

                formularioController.setReserva(reserva);
            }

            Stage ventana = new Stage();

            ventana.setTitle(
                    reserva == null
                            ? "Añadir reserva"
                            : "Modificar reserva"
            );

            ventana.initOwner(
                    tablaReservas.getScene().getWindow()
            );

            ventana.initModality(Modality.WINDOW_MODAL);

            ventana.setScene(new Scene(vista));

            ventana.setResizable(true);

            ventana.showAndWait();

            if (formularioController.isGuardado()) {

                cargarSelectores();
                mostrarTodas();
            }

        } catch (IOException | RuntimeException e) {

            e.printStackTrace();

            mostrarAviso(
                    "No se pudo abrir el formulario de reservas."
            );
        }
    }

    // Modificar la reserva seleccionada
    private void modificarReserva() {

        Reserva reserva =
                tablaReservas.getSelectionModel().getSelectedItem();

        if (reserva == null) {

            mostrarAviso("Selecciona una reserva de la tabla.");
            return;
        }

        if (reserva.getEstado() == EstadoReserva.CANCELADA) {

            mostrarAviso(
                    "No se puede modificar una reserva cancelada."
            );

            return;
        }

        abrirFormularioReserva(reserva);
    }

    // Cancelar la reserva seleccionada
    private void cancelarReserva() {

        if (controlador == null) {
            return;
        }

        Reserva reserva =
                tablaReservas.getSelectionModel().getSelectedItem();

        if (reserva == null) {

            mostrarAviso("Selecciona una reserva de la tabla.");
            return;
        }

        if (reserva.getEstado() == EstadoReserva.CANCELADA) {

            mostrarAviso("La reserva seleccionada ya está cancelada.");
            return;
        }

        Alert confirmacion = new Alert(
                Alert.AlertType.CONFIRMATION
        );

        confirmacion.setTitle("Cancelar reserva");

        confirmacion.setHeaderText(
                "¿Quieres cancelar la reserva con ID "
                        + reserva.getIdReserva() + "?"
        );

        confirmacion.setContentText(
                "La reserva permanecerá registrada, pero sus "
                        + "habitaciones volverán a estar disponibles "
                        + "para las fechas correspondientes si no "
                        + "existen otras reservas activas."
        );

        confirmacion.initOwner(
                tablaReservas.getScene().getWindow()
        );

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
                != ButtonType.OK) {

            return;
        }

        try {

            boolean cancelada = controlador.cancelarReserva(
                    reserva.getIdReserva()
            );

            if (cancelada) {

                mostrarTodas();

            } else {

                mostrarAviso("No se pudo cancelar la reserva.");
            }

        } catch (Exception e) {

            e.printStackTrace();

            mostrarAviso(
                    "No se pudo cancelar la reserva: " + e.getMessage()
            );
        }
    }

    // Mostrar mensajes de advertencia
    private void mostrarAviso(String mensaje) {

        Alert aviso = new Alert(Alert.AlertType.WARNING);

        aviso.setTitle("Aviso");
        aviso.setHeaderText(null);
        aviso.setContentText(mensaje);

        aviso.initOwner(
                tablaReservas.getScene().getWindow()
        );

        aviso.showAndWait();
    }
}
