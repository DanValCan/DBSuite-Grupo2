package dbsuite.vista;

import dbsuite.controlador.*;
import dbsuite.modelo.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

public class ReservasTab extends Tab {

    private final Controlador controlador;
    private final ObservableList<Reserva> reservasObservable = FXCollections.observableArrayList();
    private final ObservableList<Cliente> clientesObservable = FXCollections.observableArrayList();
    private final ObservableList<Habitacion> habitacionesObservable = FXCollections.observableArrayList();
    private final ObservableList<Hotel> hotelesObservable = FXCollections.observableArrayList();

    private final TableView<Reserva> tablaReservas = new TableView<>();
    private final ComboBox<Cliente> cmbCliente = new ComboBox<>();
    private final ComboBox<Habitacion> cmbHabitacion = new ComboBox<>();

    // Campos de clase en ReservasTab (ajusta tipos genéricos si tus ComboBox usan entidades o String/Enum)
    private TextField txtIdReserva;
    private TextField txtIdCliente;
    private TextField txtNumeroPersonas;
    private ComboBox<Hotel> cmbHotelFiltro;
    private ComboBox<EstadoReserva> cmbEstadoFiltro; // o tu Enum de estado si existe
    private DatePicker dpFechaEntrada;
    private DatePicker dpFechaSalida;
    private TextField txtFiltroHotel;
    private DatePicker dpFiltroFechaEntrada;
    private DatePicker dpFiltroFechaSalida;

    public ReservasTab(Controlador controlador) {
        super("Reservas");
        this.controlador = controlador;
        setClosable(false);
        setContent(crearContenido());
        cargarSelectores();
        refrescarReservas();
    }

    private BorderPane crearContenido() {
        BorderPane pane = new BorderPane();
        pane.setPadding(new Insets(12));

        pane.setTop(crearBarrasBusquedasYEstados());

        configurarTabla();
        pane.setCenter(tablaReservas);

        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(8);
        form.setPadding(new Insets(12, 0, 0, 0));

        cmbCliente.setItems(clientesObservable);
        cmbHabitacion.setItems(habitacionesObservable);
        if (cmbEstadoFiltro != null) {
            cmbEstadoFiltro.getItems().setAll(EstadoReserva.values());
        }

        if (dpFechaEntrada == null) {
            dpFechaEntrada = new DatePicker(LocalDate.now().plusDays(1));
        }

        if (dpFechaSalida == null) {
            dpFechaSalida = new DatePicker(LocalDate.now().plusDays(3));
        }

        if (txtNumeroPersonas == null) {
            txtNumeroPersonas = new TextField();
        }
        txtNumeroPersonas.setPromptText("Nº huéspedes");

        Button btnCrear = new Button("Reservar");
        btnCrear.setOnAction(e -> {
            Cliente cliente = cmbCliente.getValue();
            Habitacion habitacion = cmbHabitacion.getValue();
            LocalDate entrada = dpFechaEntrada.getValue();
            LocalDate salida = dpFechaSalida.getValue();

            if (cliente == null || habitacion == null || entrada == null || salida == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Completa cliente, habitación y fechas.");
                return;
            }

            try {
                int huespedes = Integer.parseInt(txtNumeroPersonas.getText().trim());
                Reserva creada = controlador.crearReserva(
                        cliente,
                        entrada,
                        salida,
                        huespedes,
                        List.of(habitacion)
                );

                if (creada != null) {
                    refrescarReservas();
                    txtNumeroPersonas.clear();
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Reserva creada con ID: " + creada.getIdReserva());
                } else {
                    mostrarAlerta(Alert.AlertType.WARNING, "No se pudo crear la reserva (revisa capacidad o habitaciones).");
                }
            } catch (NumberFormatException ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Introduce un número de huéspedes válido.");
            } catch (FechaReservaInvalidaException | HabitacionNoDisponibleException ex) {
                mostrarAlerta(Alert.AlertType.ERROR, ex.getMessage());
            }
        });

        Button btnModificar = new Button("Modificar");
        btnModificar.setOnAction(e -> modificarReserva());

        Button btnCancelar = new Button("Cancelar");
        btnCancelar.setOnAction(e -> {
            Reserva seleccionada = tablaReservas.getSelectionModel().getSelectedItem();
            if (seleccionada == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Selecciona una reserva de la tabla.");
                return;
            }

            try {
                if (controlador.cancelarReserva(seleccionada.getIdReserva())) {
                    refrescarReservas();
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Reserva cancelada.");
                } else {
                    mostrarAlerta(Alert.AlertType.WARNING, "La reserva ya estaba cancelada o no pudo cancelarse.");
                }
            } catch (ReservaNoEncontradaException ex) {
                mostrarAlerta(Alert.AlertType.ERROR, ex.getMessage());
            }
        });

        Button btnRefrescar = new Button("Actualizar");
        btnRefrescar.setOnAction(e -> {
            cargarSelectores();
            refrescarReservas();
        });

        for (Button btn : List.of(btnCrear, btnModificar, btnCancelar, btnRefrescar)) {
            btn.setMinWidth(Region.USE_PREF_SIZE);
            btn.setPrefWidth(Region.USE_COMPUTED_SIZE);
        }

        HBox barraBotones = new HBox(8, btnCrear, btnModificar, btnCancelar, btnRefrescar);
        barraBotones.setAlignment(Pos.CENTER_LEFT);
        barraBotones.setMinWidth(Region.USE_PREF_SIZE);

        form.addRow(0, new Label("Cliente:"), cmbCliente, new Label("Habitación:"), cmbHabitacion);
        form.addRow(1, new Label("Entrada:"), dpFechaEntrada, new Label("Salida:"), dpFechaSalida);
        form.addRow(2, new Label("Huéspedes:"), txtNumeroPersonas, barraBotones);

        pane.setBottom(new VBox(form));
        return pane;
    }

    private VBox crearBarrasBusquedasYEstados() {
        // 1. Barra de búsqueda por ID, Cliente y Hotel
        txtIdReserva = new TextField();
        txtIdReserva.setPromptText("ID reserva");
        txtIdReserva.setPrefWidth(95);
        Button btnBuscarId = new Button("Buscar ID");
        btnBuscarId.setOnAction(e -> buscarReservasPorId());

        txtIdCliente = new TextField();
        txtIdCliente.setPromptText("ID cliente");
        txtIdCliente.setPrefWidth(95);
        Button btnBuscarCliente = new Button("Buscar cliente");
        btnBuscarCliente.setOnAction(e -> buscarReservasPorCliente());

        /*txtFiltroHotel = new TextField();
        txtFiltroHotel.setPromptText("Hotel / ID hotel");
        txtFiltroHotel.setPrefWidth(130);*/

        cmbHotelFiltro = new ComboBox<>(hotelesObservable);
        cmbHotelFiltro.setPromptText("Hotel");
        cmbHotelFiltro.setPrefWidth(150);
        Button btnBuscarHotel = new Button("Buscar hotel");
        btnBuscarHotel.setOnAction(e -> buscarReservasPorHotel());

        HBox filaTexto = new HBox(8,
                txtIdReserva, btnBuscarId,
                txtIdCliente, btnBuscarCliente,
                cmbHotelFiltro, btnBuscarHotel
        );
        filaTexto.setAlignment(Pos.CENTER_LEFT);

        // 2. Barra de búsqueda por fechas y por EstadoReserva
        dpFiltroFechaEntrada = new DatePicker();
        dpFiltroFechaEntrada.setPromptText("Entrada");
        dpFiltroFechaEntrada.setPrefWidth(125);
        Button btnBuscarEntrada = new Button("Por entrada");
        btnBuscarEntrada.setOnAction(e -> buscarReservasPorFechaEntrada());

        dpFiltroFechaSalida = new DatePicker();
        dpFiltroFechaSalida.setPromptText("Salida");
        dpFiltroFechaSalida.setPrefWidth(125);
        Button btnBuscarSalida = new Button("Por salida");
        btnBuscarSalida.setOnAction(e -> buscarReservasPorFechaSalida());

        cmbEstadoFiltro = new ComboBox<>();
        cmbEstadoFiltro.setPromptText("Estado");
        cmbEstadoFiltro.getItems().setAll(EstadoReserva.values());
        cmbEstadoFiltro.setPrefWidth(145);
        Button btnBuscarEstado = new Button("Por estado");
        btnBuscarEstado.setOnAction(e -> buscarReservasPorEstado());

        Button btnLimpiar = new Button("Limpiar filtros");
        btnLimpiar.setOnAction(e -> limpiarFiltrosYRefrescar());

        HBox filaFiltros = new HBox(8,
                dpFiltroFechaEntrada, btnBuscarEntrada,
                dpFiltroFechaSalida, btnBuscarSalida,
                cmbEstadoFiltro, btnBuscarEstado,
                btnLimpiar
        );
        filaFiltros.setAlignment(Pos.CENTER_LEFT);

        Button btnCrear = new Button("Crear reserva");
        btnCrear.setOnAction(e -> crearReserva());

        Button btnModificar = new Button("Modificar reserva");
        btnModificar.setOnAction(e -> modificarReserva());

        Button btnCancelar = new Button("Cancelar reserva");
        btnCancelar.setOnAction(e -> cancelarReserva());

        HBox filaAcciones = new HBox(8,
                btnCrear,
                btnModificar,
                btnCancelar
        );
        filaAcciones.setAlignment(Pos.CENTER_LEFT);

        VBox contenedorBarras = new VBox(8, filaTexto, filaFiltros);
        contenedorBarras.setPadding(new Insets(8));
        return contenedorBarras;
    }

    private void limpiarFiltrosYRefrescar() {
        if (txtIdReserva != null) txtIdReserva.clear();
        if (txtIdCliente != null) txtIdCliente.clear();
        if (cmbHotelFiltro != null) cmbHotelFiltro.setValue(null);
        //if (txtFiltroHotel != null) txtFiltroHotel.clear();
        if (dpFiltroFechaEntrada != null) dpFiltroFechaEntrada.setValue(null);
        if (dpFiltroFechaSalida != null) dpFiltroFechaSalida.setValue(null);
        if (cmbEstadoFiltro != null) cmbEstadoFiltro.setValue(null);

        refrescarReservas();
    }

    private void configurarTabla() {
        TableColumn<Reserva, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idReserva"));

        TableColumn<Reserva, Integer> colCliente = new TableColumn<>("ID Cliente");
        colCliente.setCellValueFactory(new PropertyValueFactory<>("idCliente"));

        TableColumn<Reserva, LocalDate> colEntrada = new TableColumn<>("Entrada");
        colEntrada.setCellValueFactory(new PropertyValueFactory<>("fechaEntrada"));

        TableColumn<Reserva, LocalDate> colSalida = new TableColumn<>("Salida");
        colSalida.setCellValueFactory(new PropertyValueFactory<>("fechaSalida"));

        TableColumn<Reserva, Double> colImporte = new TableColumn<>("Importe");
        colImporte.setCellValueFactory(new PropertyValueFactory<>("importeTotal"));

        TableColumn<Reserva, EstadoReserva> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        tablaReservas.getColumns().addAll(colId, colCliente, colEntrada, colSalida, colImporte, colEstado);
        tablaReservas.setItems(reservasObservable);
        tablaReservas.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, reserva) -> {
            if (reserva == null) {
                return;
            }

            if (dpFechaEntrada != null) {
                dpFechaEntrada.setValue(reserva.getFechaEntrada());
            }
            if (dpFechaSalida != null) {
                dpFechaSalida.setValue(reserva.getFechaSalida());
            }
            if (txtNumeroPersonas != null) {
                txtNumeroPersonas.setText(String.valueOf(reserva.getNumeroPersonas()));
            }
            if (cmbCliente != null && cmbCliente.getItems() != null) {
                cmbCliente.getItems().stream()
                        .filter(c -> c != null && c.getIdCliente() == reserva.getIdCliente())
                        .findFirst()
                        .ifPresent(cmbCliente::setValue);
            }
        });
    }

    private void buscarReservasPorId() {
        String texto = txtIdReserva.getText().trim();
        if (texto.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Introduce un ID de reserva.");
            return;
        }
        try {
            int idReserva = Integer.parseInt(texto);
            // Ajusta el nombre del método en Controlador si devuelve Reserva o List<Reserva>
            Reserva res = controlador.buscarReservaPorId(idReserva);
            reservasObservable.setAll(res != null ? List.of(res) : List.of());
        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.WARNING, "El ID de reserva debe ser numérico.");
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al buscar por ID: " + ex.getMessage());
        }
    }

    private void buscarReservasPorCliente() {
        String texto = txtIdCliente.getText().trim();
        if (texto.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Introduce el ID del cliente.");
            return;
        }
        try {
            int idCliente = Integer.parseInt(texto);
            List<Reserva> resultado = controlador.buscarReservasPorCliente(idCliente);
            reservasObservable.setAll(resultado != null ? resultado : Collections.emptyList());
        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.WARNING, "El ID de cliente debe ser numérico.");
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al buscar por cliente: " + ex.getMessage());
        }
    }

    private void buscarReservasPorHotel() {
        if (cmbHotelFiltro == null || cmbHotelFiltro.getValue() == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona un hotel para filtrar.");
            return;
        }

        Hotel hotelSeleccionado = cmbHotelFiltro.getValue();
        if (hotelSeleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona un hotel para filtrar.");
            return;
        }

        try {
            // Ajusta el método del controlador si recibe Hotel o hotelSeleccionado.getIdHotel()
            int idHotel = hotelSeleccionado.getIdHotel(); // Ajusta al nombre real del getter de ID en Hotel
            reservasObservable.setAll(controlador.buscarReservasPorHotel(idHotel));
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al buscar reservas por hotel: " + ex.getMessage());
        }
    }

    private void buscarReservasPorFechaEntrada() {
        if (dpFiltroFechaEntrada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "El filtro de fecha de entrada no está inicializado.");
            return;
        }

        LocalDate fecha = dpFiltroFechaEntrada.getValue();
        if (fecha == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona una fecha de entrada para buscar.");
            return;
        }

        try {
            reservasObservable.setAll(controlador.buscarReservasPorFechaEntrada(fecha));
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al buscar por fecha de entrada: " + ex.getMessage());
        }
    }

    private void buscarReservasPorFechaSalida() {
        if (dpFiltroFechaSalida == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "El filtro de fecha de salida no está inicializado.");
            return;
        }

        LocalDate fecha = dpFiltroFechaSalida.getValue();
        if (fecha == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona una fecha de salida para buscar.");
            return;
        }

        try {
            reservasObservable.setAll(controlador.buscarReservasPorFechaSalida(fecha));
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al buscar por fecha de salida: " + ex.getMessage());
        }
    }

    private void buscarReservasPorEstado() {
        EstadoReserva estado = cmbEstadoFiltro.getValue();
        if (estado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona un estado.");
            return;
        }
        try {
            List<Reserva> resultado = controlador.buscarReservasPorEstado(estado);
            reservasObservable.setAll(resultado != null ? resultado : Collections.emptyList());
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al buscar por estado: " + ex.getMessage());
        }
    }

    private void crearReserva() {
        Cliente cliente = cmbCliente.getValue(); // o el campo/selector de Cliente que uses
        LocalDate fechaEntrada = dpFechaEntrada.getValue();
        LocalDate fechaSalida = dpFechaSalida.getValue();
        String textoPersonas = txtNumeroPersonas.getText().trim();
        Habitacion hab = cmbHabitacion.getValue();
        List<Habitacion> habitaciones = (hab != null) ? List.of(hab) : List.of();

        if (cliente == null || fechaEntrada == null || fechaSalida == null || textoPersonas.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Completa el cliente, las fechas y el número de personas.");
            return;
        }

        if (habitaciones.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona al menos una habitación.");
            return;
        }

        try {
            int numeroPersonas = Integer.parseInt(textoPersonas);

            Reserva creada = controlador.crearReserva(
                    cliente,
                    fechaEntrada,
                    fechaSalida,
                    numeroPersonas,
                    habitaciones
            );

            refrescarReservas();
            if (creada != null) {
                tablaReservas.getSelectionModel().select(creada);
            }
            mostrarAlerta(Alert.AlertType.INFORMATION, "Reserva creada correctamente.");

        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.WARNING, "El número de personas debe ser un entero válido.");
        } catch (FechaReservaInvalidaException | HabitacionNoDisponibleException ex) {
            mostrarAlerta(Alert.AlertType.WARNING, ex.getMessage());
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error inesperado al crear la reserva: " + ex.getMessage());
        }
    }

    private void modificarReserva() {
        Reserva seleccionada = tablaReservas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona una reserva en la tabla para modificarla.");
            return;
        }

        Cliente cliente = cmbCliente.getValue();
        Habitacion hab = cmbHabitacion.getValue();
        LocalDate fechaEntrada = dpFechaEntrada.getValue();
        LocalDate fechaSalida = dpFechaSalida.getValue();
        String textoPersonas = txtNumeroPersonas.getText().trim();

        if (cliente == null || fechaEntrada == null || fechaSalida == null || textoPersonas.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Completa el cliente, las fechas y el número de personas.");
            return;
        }

        List<Habitacion> habitaciones = (hab != null) ? List.of(hab) : List.of();
        if (habitaciones.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona una habitación.");
            return;
        }

        try {
            int numeroPersonas = Integer.parseInt(textoPersonas);

            /*Reserva nuevosDatos = new Reserva();
            nuevosDatos.setIdCliente(cliente.getIdCliente()); // ajusta al getter de ID de Cliente
            nuevosDatos.setFechaEntrada(fechaEntrada);
            nuevosDatos.setFechaSalida(fechaSalida);
            nuevosDatos.setNumeroPersonas(numeroPersonas);*/

            Reserva nuevosDatos = new Reserva();
            nuevosDatos.setIdCliente(cliente.getIdCliente());
            nuevosDatos.setFechaEntrada(fechaEntrada);
            nuevosDatos.setFechaSalida(fechaSalida);
            nuevosDatos.setNumeroPersonas(numeroPersonas);
            nuevosDatos.setEstado(seleccionada.getEstado()); // <-- Evita que estado vaya a null

            // Ajusta el getter de ID de Reserva si en tu clase se llama distinto a getIdReserva()
            Reserva actualizada = controlador.modificarReserva(
                    seleccionada.getIdReserva(),
                    nuevosDatos,
                    habitaciones
            );

            refrescarReservas();
            if (actualizada != null) {
                tablaReservas.getSelectionModel().select(actualizada);
            }
            mostrarAlerta(Alert.AlertType.INFORMATION, "Reserva modificada correctamente.");

        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.WARNING, "El número de personas debe ser un entero válido.");
        } catch (ReservaNoEncontradaException | FechaReservaInvalidaException | HabitacionNoDisponibleException ex) {
            mostrarAlerta(Alert.AlertType.WARNING, ex.getMessage());
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al modificar la reserva: " + ex.getMessage());
        }
    }

    private void cancelarReserva() {
        Reserva seleccionada = tablaReservas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona una reserva de la tabla para cancelarla.");
            return;
        }

        // Opcional: pedir confirmación antes de cancelar
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar cancelación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Seguro que deseas cancelar la reserva #" + seleccionada.getIdReserva() + "?");

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
            return;
        }

        try {
            // Ajusta getIdReserva() si el getter de ID en tu clase Reserva tiene otro nombre
            boolean cancelada = controlador.cancelarReserva(seleccionada.getIdReserva());

            if (cancelada) {
                refrescarReservas();
                mostrarAlerta(Alert.AlertType.INFORMATION, "Reserva cancelada correctamente.");
            } else {
                mostrarAlerta(Alert.AlertType.WARNING, "No se pudo cancelar la reserva.");
            }

        } catch (ReservaNoEncontradaException ex) {
            mostrarAlerta(Alert.AlertType.WARNING, ex.getMessage());
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al cancelar la reserva: " + ex.getMessage());
        }
    }

    public void cargarSelectores() {
        clientesObservable.setAll(controlador.listarClientes());
        if (!clientesObservable.isEmpty() && cmbCliente.getValue() == null) {
            cmbCliente.getSelectionModel().selectFirst();
        }

        List<Hotel> hoteles = controlador.listarHoteles();
        habitacionesObservable.clear();
        for (Hotel hotel : hoteles) {
            habitacionesObservable.addAll(controlador.listarHabitaciones(hotel));
        }
        if (!habitacionesObservable.isEmpty() && cmbHabitacion.getValue() == null) {
            cmbHabitacion.getSelectionModel().selectFirst();
        }

        if (cmbHotelFiltro != null) {
            Hotel hotelSeleccionado = cmbHotelFiltro.getValue();
            hotelesObservable.setAll(hoteles);
            if (hotelSeleccionado != null && hotelesObservable.contains(hotelSeleccionado)) {
                cmbHotelFiltro.setValue(hotelSeleccionado);
            }
        }
    }

    public void refrescarReservas() {
        reservasObservable.setAll(controlador.listarReservas());
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje) {
        Alert alert = new Alert(tipo, mensaje, ButtonType.OK);
        alert.showAndWait();
    }
}
