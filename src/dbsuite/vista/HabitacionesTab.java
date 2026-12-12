package dbsuite.vista;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.*;
import javafx.beans.property.SimpleStringProperty;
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
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HabitacionesTab extends Tab {

    private final Controlador controlador;
    private final ObservableList<Hotel> hotelesObservable = FXCollections.observableArrayList();
    private final ObservableList<Habitacion> habitacionesObservable = FXCollections.observableArrayList();
    private final ComboBox<Hotel> cmbHotel = new ComboBox<>();
    private final TableView<Habitacion> tablaHabitaciones = new TableView<>();
    private final Set<Integer> idsHabitacionesDisponibles = new HashSet<>();

    private ComboBox<String> cmbTipoAlta;
    private TextField txtNumero;
    private TextField txtCapacidad;
    private TextField txtPrecio;
    private CheckBox chkExtra;
    private DatePicker dpFechaEntrada;
    private DatePicker dpFechaSalida;

    private ComboBox<String> cmbTipoFiltro;
    private Label lblContadorDisponibles;

    public HabitacionesTab(Controlador controlador) {
        super("Habitaciones");
        this.controlador = controlador;
        setClosable(false);
        setContent(crearContenido());
        cargarHoteles();
        refrescarHabitaciones();
    }

    private BorderPane crearContenido() {
        BorderPane pane = new BorderPane();
        pane.setPadding(new Insets(12));

        pane.setTop(crearBarraBusquedasYEstados());

        configurarTabla();
        pane.setCenter(tablaHabitaciones);

        pane.setBottom(crearFormularioAltaYAcciones());
        return pane;
    }

    private VBox crearBarraBusquedasYEstados() {
        // 1) Buscar por ID y capacidad
        TextField txtBuscarId = new TextField();
        txtBuscarId.setPromptText("ID hab.");
        txtBuscarId.setPrefWidth(85);

        Button btnBuscarId = new Button("Buscar ID");
        btnBuscarId.setOnAction(e -> buscarHabitacionPorId(txtBuscarId.getText().trim()));

        TextField txtCapacidadFiltro = new TextField();
        txtCapacidadFiltro.setPromptText("Capacidad mín.");
        txtCapacidadFiltro.setPrefWidth(105);

        Button btnFiltrarCapacidad = new Button("Filtrar capacidad");
        btnFiltrarCapacidad.setOnAction(e -> filtrarPorCapacidad(txtCapacidadFiltro.getText().trim()));

        Button btnMostrarTodas = new Button("Mostrar todas");
        btnMostrarTodas.setOnAction(e -> {
            txtBuscarId.clear();
            txtCapacidadFiltro.clear();
            cmbTipoFiltro.getSelectionModel().clearSelection();
            dpFechaEntrada.setValue(null);
            dpFechaSalida.setValue(null);
            lblContadorDisponibles.setText("");
            refrescarHabitaciones();
        });

        HBox fila1 = new HBox(8,
                new Label("ID:"), txtBuscarId, btnBuscarId,
                new Label("Capacidad:"), txtCapacidadFiltro, btnFiltrarCapacidad,
                btnMostrarTodas
        );

        // 2) Caja de fechas (entrada y salida)
        dpFechaEntrada = new DatePicker();
        dpFechaEntrada.setPromptText("Fecha entrada");
        dpFechaEntrada.setPrefWidth(135);

        dpFechaSalida = new DatePicker();
        dpFechaSalida.setPromptText("Fecha salida");
        dpFechaSalida.setPrefWidth(135);

        HBox fila2 = new HBox(8,
                new Label("Fecha entrada:"), dpFechaEntrada,
                new Label("Fecha salida:"), dpFechaSalida
        );

        // 3) Disponibilidad, contar disponibles, filtrar por tipo y disponibles por tipo
        Button btnDisponibles = new Button("Hab. disponibles");
        btnDisponibles.setOnAction(e -> buscarHabitacionesDisponibles());

        Button btnContarDisponibles = new Button("Contar disponibles");
        btnContarDisponibles.setOnAction(e -> contarHabitacionesDisponibles());

        cmbTipoFiltro = new ComboBox<>();
        cmbTipoFiltro.getItems().addAll("Suite", "DobleTerraza", "DobleVistaMar");
        cmbTipoFiltro.setPromptText("Tipo habitación");

        Button btnFiltrarTipo = new Button("Filtrar por tipo");
        btnFiltrarTipo.setOnAction(e -> filtrarPorTipo());

        Button btnDisponiblesTipo = new Button("Disponibles por tipo");
        btnDisponiblesTipo.setOnAction(e -> filtrarDisponiblesPorTipo());

        lblContadorDisponibles = new Label("");
        lblContadorDisponibles.setStyle("-fx-font-weight: bold;");

        HBox fila3 = new HBox(8,
                btnDisponibles,
                btnContarDisponibles,
                cmbTipoFiltro,
                btnFiltrarTipo,
                btnDisponiblesTipo,
                lblContadorDisponibles
        );

        VBox topBox = new VBox(8, fila1, fila2, fila3);
        topBox.setPadding(new Insets(0, 0, 10, 0));
        return topBox;
    }

    private VBox crearFormularioAltaYAcciones() {
        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(8);
        form.setPadding(new Insets(12, 0, 8, 0));

        //cmbHotel = new ComboBox<>();
        cmbHotel.setPromptText("Selecciona hotel");

        cmbTipoAlta = new ComboBox<>();
        cmbTipoAlta.getItems().addAll("Suite", "DobleTerraza", "DobleVistaMar");
        cmbTipoAlta.getSelectionModel().selectFirst();

        txtNumero = new TextField();
        txtNumero.setPromptText("Nº habitación");

        txtCapacidad = new TextField();
        txtCapacidad.setPromptText("Capacidad");

        txtPrecio = new TextField();
        txtPrecio.setPromptText("Precio / noche");

        chkExtra = new CheckBox("Extra (jacuzzi / terraza / vista)");

        form.addRow(0,
                new Label("Hotel:"), cmbHotel,
                new Label("Tipo:"), cmbTipoAlta,
                new Label("Número:"), txtNumero
        );
        form.addRow(1,
                new Label("Capacidad:"), txtCapacidad,
                new Label("Precio:"), txtPrecio,
                chkExtra
        );

        Button btnAgregar = new Button("Añadir habitación");
        btnAgregar.setOnAction(e -> agregarHabitacion());

        Button btnEliminar = new Button("Eliminar habitación");
        btnEliminar.setOnAction(e -> eliminarHabitacionSeleccionada());

        HBox botones = new HBox(10, btnAgregar, btnEliminar);
        return new VBox(form, botones);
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

        // 1. Columna Tipo de habitación
        TableColumn<Habitacion, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(cell -> {
            Habitacion h = cell.getValue();
            if (h == null) {
                return new SimpleStringProperty("");
            }
            if (h instanceof Suite) {
                return new SimpleStringProperty("Suite");
            }
            if (h instanceof DobleTerraza) {
                return new SimpleStringProperty("DobleTerraza");
            }
            if (h instanceof DobleVistaMar) {
                return new SimpleStringProperty("DobleVistaMar");
            }
            return new SimpleStringProperty(h.getClass().getSimpleName());
        });

        // 2. Columna Detalles / Características según subclase
        TableColumn<Habitacion, String> colDetalles = new TableColumn<>("Características");
        colDetalles.setCellValueFactory(cell -> {
            Habitacion h = cell.getValue();
            if (h == null) {
                return new SimpleStringProperty("");
            }

            // Ajusta los getters/campos a los nombres exactos de cada subclase
            if (h instanceof Suite s) {
                return new SimpleStringProperty(s.isKingBed() ? "King bed" : "Twin bed");
            }
            if (h instanceof DobleTerraza dt) {
                return new SimpleStringProperty(dt.isTerraza() ? "Terraza" : "Balcón");
            }
            if (h instanceof DobleVistaMar dvm) {
                return new SimpleStringProperty(dvm.isPlayaGrande() ? "Playa grande" : "Playa pequeña");
            }

            return new SimpleStringProperty("");
        });

        // 3. Columna ID Hotel
        TableColumn<Habitacion, String> colIdHotel = new TableColumn<>("ID Hotel");
        colIdHotel.setCellValueFactory(cell -> {
            Habitacion h = cell.getValue();
            if (h == null) {
                return new SimpleStringProperty("");
            }
            // Cambia getIdHotel() si en tu clase Hotel el método se llama distinto (p. ej. getId())
            return new SimpleStringProperty(String.valueOf(h.getIdHotel()));
        });

        tablaHabitaciones.getColumns().addAll(colId, colNumero, colCapacidad, colPrecio, colTipo, colDetalles, colIdHotel);
        tablaHabitaciones.setItems(habitacionesObservable);
    }

    private void buscarHabitacionPorId(String textoId) {
        if (textoId.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Introduce un ID de habitación.");
            return;
        }
        try {
            int id = Integer.parseInt(textoId);
            Habitacion encontrada = controlador.buscarHabitacionPorId(id);
            if (encontrada != null) {
                habitacionesObservable.setAll(encontrada);
                tablaHabitaciones.getSelectionModel().select(encontrada);
            } else {
                habitacionesObservable.clear();
                mostrarAlerta(Alert.AlertType.INFORMATION, "No se encontró habitación con ID " + id + ".");
            }
        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "El ID debe ser un número entero.");
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al buscar habitación: " + ex.getMessage());
        }
    }

    private void agregarHabitacion() {
        Hotel hotelSeleccionado = cmbHotel.getValue();
        String tipo = cmbTipoAlta.getValue();
        if (hotelSeleccionado == null || tipo == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona un hotel y un tipo de habitación.");
            return;
        }

        try {
            int numero = Integer.parseInt(txtNumero.getText().trim());
            int capacidad = Integer.parseInt(txtCapacidad.getText().trim());
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            boolean extra = chkExtra.isSelected();

            // Ajusta los constructores a los definidos en vuestras subclases de Habitacion
            Habitacion nueva = switch (tipo) {
                case "Suite" -> new Suite(extra, extra, numero, capacidad, precio, hotelSeleccionado.getIdHotel());
                case "DobleTerraza" -> new DobleTerraza(extra, false, numero, capacidad, precio, hotelSeleccionado.getIdHotel());
                case "DobleVistaMar" -> new DobleVistaMar(extra, extra, numero, capacidad, precio, hotelSeleccionado.getIdHotel());
                default -> throw new IllegalArgumentException("Tipo no soportado: " + tipo);
            };

            controlador.agregarHabitacion(hotelSeleccionado, nueva);
            refrescarHabitaciones();
            limpiarCamposAlta();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Habitación añadida correctamente.");
        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Revisa que número, capacidad sean enteros y precio sea numérico.");
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al añadir habitación: " + ex.getMessage());
        }
    }

    private void eliminarHabitacionSeleccionada() {
        Habitacion seleccionada = tablaHabitaciones.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona primero una habitación en la tabla.");
            return;
        }

        Alert confirm = new Alert(
                Alert.AlertType.CONFIRMATION,
                "¿Eliminar la habitación número " + seleccionada + "?",
                ButtonType.YES,
                ButtonType.NO
        );
        if (confirm.showAndWait().orElse(ButtonType.NO) != ButtonType.YES) {
            return;
        }

        try {
            controlador.eliminarHabitacion(seleccionada.getIdHabitacion());
            refrescarHabitaciones();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Habitación eliminada correctamente.");
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar habitación: " + ex.getMessage());
        }
    }

    private void filtrarPorCapacidad(String textoCapacidad) {
        Hotel hotelSeleccionado = cmbHotel.getValue();
        if (hotelSeleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona primero un hotel.");
            return;
        }
        if (textoCapacidad.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Introduce una capacidad para filtrar.");
            return;
        }
        try {
            int capacidad = Integer.parseInt(textoCapacidad);
            List<Habitacion> resultados = controlador.filtrarHabitacionesPorCapacidad(hotelSeleccionado, capacidad);
            habitacionesObservable.setAll(resultados);
        } catch (NumberFormatException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "La capacidad debe ser un número entero.");
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al filtrar por capacidad: " + ex.getMessage());
        }
    }

    private void buscarHabitacionesDisponibles() {
        Hotel hotelSeleccionado = cmbHotel.getValue();
        LocalDate fechaEntrada = dpFechaEntrada.getValue();
        LocalDate fechaSalida = dpFechaSalida.getValue();

        if (hotelSeleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona primero un hotel.");
            return;
        }
        if (fechaEntrada == null || fechaSalida == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona la fecha de entrada y la fecha de salida.");
            return;
        }
        if (!fechaSalida.isAfter(fechaEntrada)) {
            mostrarAlerta(Alert.AlertType.WARNING, "La fecha de salida debe ser posterior a la fecha de entrada.");
            return;
        }

        try {
            List<Habitacion> disponibles = controlador.buscarHabitacionesDisponibles(hotelSeleccionado, fechaEntrada, fechaSalida);
            habitacionesObservable.setAll(disponibles);

            if (disponibles.isEmpty()) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "No hay habitaciones disponibles para esas fechas.");
            }
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al buscar habitaciones disponibles: " + ex.getMessage());
        }
    }

    private int contarHabitacionesDisponibles() {
        Hotel hotelSeleccionado = cmbHotel.getValue();
        LocalDate fechaEntrada = dpFechaEntrada.getValue();
        LocalDate fechaSalida = dpFechaSalida.getValue();
        if (hotelSeleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona primero un hotel.");
            return 0;
        }
        if (fechaEntrada == null || fechaSalida == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona la fecha de entrada y la fecha de salida.");
            return 0;
        }
        if (!fechaSalida.isAfter(fechaEntrada)) {
            mostrarAlerta(Alert.AlertType.WARNING, "La fecha de salida debe ser posterior a la fecha de entrada.");
            return 0;
        }

        try {
            // Revisa el orden exacto de los parámetros en Controlador y si devuelve int o long
            int total = Math.toIntExact(
                    controlador.contarHabitacionesDisponibles(hotelSeleccionado, fechaEntrada, fechaSalida)
            );
            lblContadorDisponibles.setText("Disponibles: " + total);
            mostrarAlerta(Alert.AlertType.INFORMATION, "Habitaciones disponibles: " + total);
            return total;
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al contar habitaciones disponibles: " + ex.getMessage());
            return 0;
        }
    }

    private Class<? extends Habitacion> resolverClaseTipo(String tipo) {
        if (tipo == null) {
            return null;
        }
        return switch (tipo) {
            case "Suite" -> Suite.class;
            case "DobleTerraza" -> DobleTerraza.class;
            case "DobleVistaMar" -> DobleVistaMar.class;
            default -> null;
        };
    }

    private List<Habitacion> filtrarPorTipo() {
        Hotel hotelSeleccionado = cmbHotel.getValue();
        String tipoTexto = cmbTipoFiltro.getValue();

        if (hotelSeleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona primero un hotel.");
            return List.of();
        }
        if (tipoTexto == null || tipoTexto.isBlank()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona un tipo de habitación.");
            return List.of();
        }

        Class<? extends Habitacion> claseTipo = resolverClaseTipo(tipoTexto);
        if (claseTipo == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Tipo de habitación no válido: " + tipoTexto);
            return List.of();
        }

        try {
            List<Habitacion> resultados = controlador.filtrarHabitacionesPorTipo(hotelSeleccionado, claseTipo);
            habitacionesObservable.setAll(resultados);
            return resultados;
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al filtrar por tipo: " + ex.getMessage());
            return List.of();
        }
    }

    private List<Habitacion> filtrarDisponiblesPorTipo() {
        Hotel hotelSeleccionado = cmbHotel.getValue();
        String tipoTexto = cmbTipoFiltro.getValue();
        LocalDate fechaEntrada = dpFechaEntrada.getValue();
        LocalDate fechaSalida = dpFechaSalida.getValue();

        if (hotelSeleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona primero un hotel.");
            return List.of();
        }
        if (tipoTexto == null || tipoTexto.isBlank()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona un tipo de habitación.");
            return List.of();
        }
        if (fechaEntrada == null || fechaSalida == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selecciona la fecha de entrada y la fecha de salida.");
            return List.of();
        }
        if (!fechaSalida.isAfter(fechaEntrada)) {
            mostrarAlerta(Alert.AlertType.WARNING, "La fecha de salida debe ser posterior a la fecha de entrada.");
            return List.of();
        }

        Class<? extends Habitacion> claseTipo = resolverClaseTipo(tipoTexto);
        if (claseTipo == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Tipo de habitación no válido: " + tipoTexto);
            return List.of();
        }

        try {
            // Comprueba el nombre exacto en Controlador: buscarHabitacionesDisponiblesPorTipo o filtrarDisponiblesPorTipo
            List<Habitacion> resultados = controlador.buscarHabitacionesDisponiblesPorTipo(hotelSeleccionado,fechaEntrada, fechaSalida, claseTipo);
            habitacionesObservable.setAll(resultados);
            return resultados;
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al filtrar disponibles por tipo: " + ex.getMessage());
            return List.of();
        }
    }

    public void cargarHoteles() {
        Hotel previo = cmbHotel.getValue();
        cmbHotel.getItems().setAll(controlador.listarHoteles());
        if (previo != null) {
            cmbHotel.getSelectionModel().select(previo);
        } else if (!cmbHotel.getItems().isEmpty()) {
            cmbHotel.getSelectionModel().selectFirst();
        }
    }

    public List<Habitacion> refrescarHabitaciones() {
        Hotel hotelSeleccionado = cmbHotel.getValue();
        if (hotelSeleccionado == null) {
            habitacionesObservable.clear();
            return List.of();
        }
        try {
            // Ajusta el nombre del método en Controlador si se llama distinto (p. ej. listarHabitacionesPorHotel)
            List<Habitacion> habitaciones = controlador.listarHabitaciones(hotelSeleccionado);
            habitacionesObservable.setAll(habitaciones);
            return habitaciones;
        } catch (Exception ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error al cargar habitaciones: " + ex.getMessage());
            return List.of();
        }
    }

    private void limpiarCamposAlta() {
        txtNumero.clear();
        txtCapacidad.clear();
        txtPrecio.clear();
        chkExtra.setSelected(false);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje) {
        Alert alert = new Alert(tipo, mensaje, ButtonType.OK);
        alert.showAndWait();
    }
}
