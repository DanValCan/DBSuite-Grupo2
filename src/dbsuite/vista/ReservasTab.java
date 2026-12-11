package dbsuite.vista;

import dbsuite.controlador.*;
import dbsuite.modelo.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.time.LocalDate;
import java.util.List;

public class ReservasTab extends Tab {

    private final Controlador controlador;
    private final ObservableList<Reserva> reservasObservable = FXCollections.observableArrayList();
    private final ObservableList<Cliente> clientesObservable = FXCollections.observableArrayList();
    private final ObservableList<Habitacion> habitacionesObservable = FXCollections.observableArrayList();

    private final TableView<Reserva> tablaReservas = new TableView<>();
    private final ComboBox<Cliente> cmbCliente = new ComboBox<>();
    private final ComboBox<Habitacion> cmbHabitacion = new ComboBox<>();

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

        configurarTabla();
        pane.setCenter(tablaReservas);

        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(8);
        form.setPadding(new Insets(12, 0, 0, 0));

        cmbCliente.setItems(clientesObservable);
        cmbHabitacion.setItems(habitacionesObservable);

        DatePicker dpEntrada = new DatePicker(LocalDate.now().plusDays(1));
        DatePicker dpSalida = new DatePicker(LocalDate.now().plusDays(3));

        TextField txtHuespedes = new TextField();
        txtHuespedes.setPromptText("Nº huéspedes");

        Button btnCrear = new Button("Crear reserva");
        btnCrear.setOnAction(e -> {
            Cliente cliente = cmbCliente.getValue();
            Habitacion habitacion = cmbHabitacion.getValue();
            LocalDate entrada = dpEntrada.getValue();
            LocalDate salida = dpSalida.getValue();

            if (cliente == null || habitacion == null || entrada == null || salida == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Completa cliente, habitación y fechas.");
                return;
            }

            try {
                int huespedes = Integer.parseInt(txtHuespedes.getText().trim());
                Reserva creada = controlador.crearReserva(
                        cliente,
                        entrada,
                        salida,
                        huespedes,
                        List.of(habitacion)
                );

                if (creada != null) {
                    refrescarReservas();
                    txtHuespedes.clear();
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

        Button btnCancelar = new Button("Cancelar seleccionada");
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

        form.addRow(0, new Label("Cliente:"), cmbCliente, new Label("Habitación:"), cmbHabitacion);
        form.addRow(1, new Label("Entrada:"), dpEntrada, new Label("Salida:"), dpSalida);
        form.addRow(2, new Label("Huéspedes:"), txtHuespedes, new HBox(8, btnCrear, btnCancelar, btnRefrescar));

        pane.setBottom(new VBox(form));
        return pane;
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
    }

    public void cargarSelectores() {
        clientesObservable.setAll(controlador.listarClientes());
        if (!clientesObservable.isEmpty() && cmbCliente.getValue() == null) {
            cmbCliente.getSelectionModel().selectFirst();
        }

        habitacionesObservable.clear();
        for (Hotel hotel : controlador.listarHoteles()) {
            habitacionesObservable.addAll(controlador.listarHabitaciones(hotel));
        }
        if (!habitacionesObservable.isEmpty() && cmbHabitacion.getValue() == null) {
            cmbHabitacion.getSelectionModel().selectFirst();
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
