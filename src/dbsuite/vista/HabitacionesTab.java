package dbsuite.vista;

import dbsuite.controlador.Controlador;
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

public class HabitacionesTab extends Tab {

    private final Controlador controlador;
    private final ObservableList<Hotel> hotelesObservable = FXCollections.observableArrayList();
    private final ObservableList<Habitacion> habitacionesObservable = FXCollections.observableArrayList();
    private final ComboBox<Hotel> cmbHotel = new ComboBox<>();
    private final TableView<Habitacion> tablaHabitaciones = new TableView<>();

    public HabitacionesTab(Controlador controlador) {
        super("Habitaciones");
        this.controlador = controlador;
        setClosable(false);
        setContent(crearContenido());
        cargarHoteles();
    }

    private BorderPane crearContenido() {
        BorderPane pane = new BorderPane();
        pane.setPadding(new Insets(12));

        cmbHotel.setItems(hotelesObservable);
        cmbHotel.setOnAction(e -> refrescarHabitaciones());

        Button btnRecargarHoteles = new Button("Recargar hoteles");
        btnRecargarHoteles.setOnAction(e -> cargarHoteles());

        HBox topBar = new HBox(8, new Label("Hotel:"), cmbHotel, btnRecargarHoteles);
        topBar.setPadding(new Insets(0, 0, 10, 0));
        pane.setTop(topBar);

        configurarTabla();
        pane.setCenter(tablaHabitaciones);

        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(8);
        form.setPadding(new Insets(12, 0, 0, 0));

        ComboBox<String> cmbTipo = new ComboBox<>();
        cmbTipo.getItems().addAll("Suite", "DobleTerraza", "DobleVistaMar");
        cmbTipo.getSelectionModel().selectFirst();

        TextField txtNumero = new TextField();
        txtNumero.setPromptText("Nº habitación");

        TextField txtCapacidad = new TextField();
        txtCapacidad.setPromptText("Capacidad");

        TextField txtPrecio = new TextField();
        txtPrecio.setPromptText("Precio / noche");

        CheckBox chkExtra1 = new CheckBox("Jacuzzi / Terraza / Vistas");

        Button btnAgregar = new Button("Añadir habitación");
        btnAgregar.setOnAction(e -> {
            Hotel hotelSeleccionado = cmbHotel.getValue();
            if (hotelSeleccionado == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Selecciona un hotel primero.");
                return;
            }

            try {
                int numero = Integer.parseInt(txtNumero.getText().trim());
                int capacidad = Integer.parseInt(txtCapacidad.getText().trim());
                double precio = Double.parseDouble(txtPrecio.getText().trim());
                boolean extra = chkExtra1.isSelected();

                Habitacion habitacion = switch (cmbTipo.getValue()) {
                    case "Suite" -> new Suite(extra, false, numero, capacidad, precio, hotelSeleccionado.getIdHotel());
                    case "DobleTerraza" -> new DobleTerraza(extra, false, numero, capacidad, precio, hotelSeleccionado.getIdHotel());
                    case "DobleVistaMar" -> new DobleVistaMar(extra, false, numero, capacidad, precio, hotelSeleccionado.getIdHotel());
                    default -> throw new IllegalArgumentException("Tipo no soportado");
                };

                if (controlador.agregarHabitacion(hotelSeleccionado, habitacion)) {
                    refrescarHabitaciones();
                    txtNumero.clear();
                    txtCapacidad.clear();
                    txtPrecio.clear();
                    chkExtra1.setSelected(false);
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Habitación añadida correctamente.");
                } else {
                    mostrarAlerta(Alert.AlertType.WARNING, "No se pudo añadir la habitación.");
                }
            } catch (NumberFormatException ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Revisa número, capacidad y precio.");
            }
        });

        form.addRow(0, new Label("Tipo:"), cmbTipo, new Label("Número:"), txtNumero);
        form.addRow(1, new Label("Capacidad:"), txtCapacidad, new Label("Precio:"), txtPrecio);
        form.addRow(2, chkExtra1, btnAgregar);

        pane.setBottom(new VBox(form));
        return pane;
    }

    private void configurarTabla() {
        TableColumn<Habitacion, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("idHabitacion"));

        TableColumn<Habitacion, Integer> colNumero = new TableColumn<>("Número");
        colNumero.setCellValueFactory(new PropertyValueFactory<>("numeroHabitacion"));

        TableColumn<Habitacion, Integer> colCapacidad = new TableColumn<>("Capacidad");
        colCapacidad.setCellValueFactory(new PropertyValueFactory<>("capacidad"));

        TableColumn<Habitacion, Double> colPrecio = new TableColumn<>("Precio/Noche");
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precioPorNoche"));

        tablaHabitaciones.getColumns().addAll(colId, colNumero, colCapacidad, colPrecio);
        tablaHabitaciones.setItems(habitacionesObservable);
    }

    public void cargarHoteles() {
        Hotel previo = cmbHotel.getValue();
        hotelesObservable.setAll(controlador.listarHoteles());
        if (!hotelesObservable.isEmpty()) {
            cmbHotel.getSelectionModel().select(previo != null ? previo : hotelesObservable.get(0));
            refrescarHabitaciones();
        } else {
            habitacionesObservable.clear();
        }
    }

    public void refrescarHabitaciones() {
        Hotel hotelSeleccionado = cmbHotel.getValue();
        if (hotelSeleccionado != null) {
            habitacionesObservable.setAll(controlador.listarHabitaciones(hotelSeleccionado));
        } else {
            habitacionesObservable.clear();
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje) {
        Alert alert = new Alert(tipo, mensaje, ButtonType.OK);
        alert.showAndWait();
    }
}
