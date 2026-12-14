package dbsuite.vista.grafica.controladores;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.*;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.util.StringConverter;

import java.time.LocalDate;
import java.util.List;

public class HabitacionesFXController {

    private Controlador controlador;

    @FXML
    private ComboBox<Hotel> comboHotel;

    @FXML
    private ComboBox<String> comboTipoBusqueda;

    @FXML
    private TextField campoBusqueda;

    @FXML
    private ComboBox<String> comboTipoHabitacion;

    @FXML
    private DatePicker fechaEntrada;

    @FXML
    private DatePicker fechaSalida;

    @FXML
    private HBox contenedorFechas;

    @FXML
    private TableView<Habitacion> tablaHabitaciones;

    @FXML
    private TableColumn<Habitacion, Integer> columnaId;

    @FXML
    private TableColumn<Habitacion, Integer> columnaNumero;

    @FXML
    private TableColumn<Habitacion, String> columnaTipo;

    @FXML
    private TableColumn<Habitacion, Integer> columnaCapacidad;

    @FXML
    private TableColumn<Habitacion, Double> columnaPrecio;

    @FXML
    private TableColumn<Habitacion, String> columnaCaracteristicas;

    @FXML
    private TableColumn<Habitacion, String> columnaHotel;

    @FXML
    private Label labelResultados;

    @FXML
    private Button botonBuscar;

    @FXML
    private Button botonMostrarTodas;

    @FXML
    private Button botonAgregar;

    @FXML
    private Button botonEliminar;

    @FXML
    private void initialize() {

        configurarTabla();
        configurarSelectorHotel();
        configurarBusqueda();

        comboHotel.setOnAction(event -> cargarHabitaciones());

        comboTipoBusqueda.setOnAction(
                event -> actualizarCamposBusqueda());

        botonBuscar.setOnAction(event -> buscarHabitaciones());

        botonMostrarTodas.setOnAction(event -> mostrarTodas());

        campoBusqueda.setOnAction(event -> buscarHabitaciones());

        botonAgregar.setOnAction(event -> agregarHabitacion());
        botonEliminar.setOnAction(event -> eliminarHabitacion());

        actualizarCamposBusqueda();
    }

    public void setControlador(Controlador controlador) {
        this.controlador = controlador;
        cargarHoteles();
    }

    private void configurarTabla() {

        columnaId.setCellValueFactory(
                new PropertyValueFactory<>("idHabitacion"));

        columnaNumero.setCellValueFactory(
                new PropertyValueFactory<>("numeroHabitacion"));

        columnaCapacidad.setCellValueFactory(
                new PropertyValueFactory<>("capacidad"));

        columnaPrecio.setCellValueFactory(
                new PropertyValueFactory<>("precioPorNoche"));

        columnaTipo.setCellValueFactory(datos ->
                new SimpleStringProperty(
                        obtenerTipoHabitacion(datos.getValue())));

        columnaCaracteristicas.setCellValueFactory(datos ->
                new SimpleStringProperty(
                        obtenerCaracteristicas(datos.getValue())));

        columnaHotel.setCellValueFactory(datos ->
                new SimpleStringProperty(
                        obtenerNombreHotel(datos.getValue().getIdHotel())));

        columnaPrecio.setCellFactory(columna -> new TableCell<>() {

            @Override
            protected void updateItem(Double precio, boolean empty) {

                super.updateItem(precio, empty);

                if (empty || precio == null) {
                    setText(null);
                } else {
                    setText(String.format("%.2f €", precio));
                }
            }
        });
    }

    private void configurarSelectorHotel() {

        comboHotel.setConverter(new StringConverter<Hotel>() {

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
    }

    private void configurarBusqueda() {

        comboTipoBusqueda.getItems().addAll(
                "ID",
                "Capacidad",
                "Tipo",
                "Disponibilidad",
                "Contar disponibles",
                "Disponibilidad por tipo"
        );

        comboTipoBusqueda.setValue("ID");

        comboTipoHabitacion.getItems().addAll(
                "Doble vista mar",
                "Doble terraza",
                "Suite"
        );
    }

    private void actualizarCamposBusqueda() {

        String busqueda = comboTipoBusqueda.getValue();

        boolean necesitaTexto =
                "ID".equals(busqueda)
                        || "Capacidad".equals(busqueda);

        boolean necesitaTipo =
                "Tipo".equals(busqueda)
                        || "Disponibilidad por tipo".equals(busqueda);

        boolean necesitaFechas =
                "Disponibilidad".equals(busqueda)
                        || "Contar disponibles".equals(busqueda)
                        || "Disponibilidad por tipo".equals(busqueda);

        campoBusqueda.setVisible(necesitaTexto);
        campoBusqueda.setManaged(necesitaTexto);

        comboTipoHabitacion.setVisible(necesitaTipo);
        comboTipoHabitacion.setManaged(necesitaTipo);

        contenedorFechas.setVisible(necesitaFechas);
        contenedorFechas.setManaged(necesitaFechas);

        campoBusqueda.clear();

        if ("ID".equals(busqueda)) {
            campoBusqueda.setPromptText("ID de la habitación...");
        }

        if ("Capacidad".equals(busqueda)) {
            campoBusqueda.setPromptText("Número de personas...");
        }

        if (necesitaTipo
                && comboTipoHabitacion.getValue() == null) {

            comboTipoHabitacion.getSelectionModel().selectFirst();
        }
    }

    private void cargarHoteles() {

        comboHotel.getItems().setAll(controlador.listarHoteles());

        if (!comboHotel.getItems().isEmpty()) {
            comboHotel.getSelectionModel().selectFirst();
        }

        cargarHabitaciones();
    }

    private void cargarHabitaciones() {

        Hotel hotel = comboHotel.getValue();

        if (controlador == null || hotel == null) {

            tablaHabitaciones.getItems().clear();
            actualizarContador();
            return;
        }

        tablaHabitaciones.getItems().setAll(
                controlador.listarHabitaciones(hotel));

        actualizarContador();
    }

    private void buscarHabitaciones() {

        String busqueda = comboTipoBusqueda.getValue();
        Hotel hotel = comboHotel.getValue();

        if (busqueda == null) {
            mostrarAviso("Selecciona un tipo de búsqueda.");
            return;
        }

        if (!"ID".equals(busqueda) && hotel == null) {
            mostrarAviso("Selecciona un hotel.");
            return;
        }

        try {

            switch (busqueda) {

                case "ID" -> buscarPorId();

                case "Capacidad" -> filtrarPorCapacidad(hotel);

                case "Tipo" -> filtrarPorTipo(hotel);

                case "Disponibilidad" -> buscarDisponibles(hotel);

                case "Contar disponibles" -> contarDisponibles(hotel);

                case "Disponibilidad por tipo" ->
                        buscarDisponiblesPorTipo(hotel);
            }

        } catch (NumberFormatException e) {

            mostrarAviso("Introduce un número entero válido.");

        } catch (RuntimeException e) {

            e.printStackTrace();

            mostrarAviso("No se pudo realizar la búsqueda.");
        }
    }

    private void buscarPorId() {

        int id = Integer.parseInt(campoBusqueda.getText().trim());

        if (id <= 0) {
            mostrarAviso("El ID debe ser mayor que 0.");
            return;
        }

        Habitacion habitacion =
                controlador.buscarHabitacionPorId(id);

        tablaHabitaciones.getItems().clear();

        if (habitacion != null) {
            tablaHabitaciones.getItems().add(habitacion);
        }

        actualizarContador();
    }

    private void filtrarPorCapacidad(Hotel hotel) {

        int capacidad =
                Integer.parseInt(campoBusqueda.getText().trim());

        if (capacidad <= 0) {
            mostrarAviso("La capacidad debe ser mayor que 0.");
            return;
        }

        mostrarHabitaciones(
                controlador.filtrarHabitacionesPorCapacidad(
                        hotel, capacidad));
    }

    private void filtrarPorTipo(Hotel hotel) {

        Class<? extends Habitacion> tipo =
                obtenerClaseTipoHabitacion();

        if (tipo == null) {
            mostrarAviso("Selecciona un tipo de habitación.");
            return;
        }

        mostrarHabitaciones(
                controlador.filtrarHabitacionesPorTipo(
                        hotel, tipo));
    }

    private void buscarDisponibles(Hotel hotel) {

        if (!validarFechas()) {
            return;
        }

        mostrarHabitaciones(
                controlador.buscarHabitacionesDisponibles(
                        hotel,
                        fechaEntrada.getValue(),
                        fechaSalida.getValue()));
    }

    private void contarDisponibles(Hotel hotel) {

        if (!validarFechas()) {
            return;
        }

        int cantidad =
                controlador.contarHabitacionesDisponibles(
                        hotel,
                        fechaEntrada.getValue(),
                        fechaSalida.getValue());

        tablaHabitaciones.getItems().clear();

        labelResultados.setText(
                "Habitaciones disponibles: " + cantidad);

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle("Disponibilidad");
        alerta.setHeaderText(null);
        alerta.setContentText(
                "Habitaciones disponibles: " + cantidad);

        alerta.showAndWait();
    }

    private void buscarDisponiblesPorTipo(Hotel hotel) {

        if (!validarFechas()) {
            return;
        }

        Class<? extends Habitacion> tipo =
                obtenerClaseTipoHabitacion();

        if (tipo == null) {
            mostrarAviso("Selecciona un tipo de habitación.");
            return;
        }

        mostrarHabitaciones(
                controlador.buscarHabitacionesDisponiblesPorTipo(
                        hotel,
                        fechaEntrada.getValue(),
                        fechaSalida.getValue(),
                        tipo));
    }

    private boolean validarFechas() {

        LocalDate entrada = fechaEntrada.getValue();
        LocalDate salida = fechaSalida.getValue();

        if (entrada == null || salida == null) {

            mostrarAviso(
                    "Selecciona la fecha de entrada y de salida.");

            return false;
        }

        if (!salida.isAfter(entrada)) {

            mostrarAviso(
                    "La fecha de salida debe ser posterior "
                            + "a la fecha de entrada.");

            return false;
        }

        return true;
    }

    private Class<? extends Habitacion> obtenerClaseTipoHabitacion() {

        String tipo = comboTipoHabitacion.getValue();

        if (tipo == null) {
            return null;
        }

        return switch (tipo) {

            case "Suite" -> Suite.class;

            case "Doble terraza" -> DobleTerraza.class;

            case "Doble vista mar" -> DobleVistaMar.class;

            default -> null;
        };
    }

    private void mostrarHabitaciones(List<Habitacion> habitaciones) {

        tablaHabitaciones.getItems().setAll(habitaciones);

        actualizarContador();
    }

    private void agregarHabitacion() {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/formularioHabitacion.fxml"));

            Parent contenido = loader.load();

            FormularioHabitacionController formulario = loader.getController();
            formulario.setControlador(controlador, comboHotel.getValue());

            Stage ventana = new Stage();
            ventana.setTitle("Añadir habitación");
            ventana.initOwner(tablaHabitaciones.getScene().getWindow());
            ventana.initModality(Modality.WINDOW_MODAL);
            ventana.setScene(new Scene(contenido));
            ventana.setResizable(false);
            ventana.showAndWait();

            if (formulario.isGuardado()) {
                Hotel hotelGuardado = formulario.getHotelSeleccionado();

                cargarHoteles();

                for (Hotel hotel : comboHotel.getItems()) {
                    if (hotel.getIdHotel() == hotelGuardado.getIdHotel()) {
                        comboHotel.setValue(hotel);
                        break;
                    }
                }

                mostrarTodas();
            }

        } catch (IOException | RuntimeException e) {
            e.printStackTrace();
            mostrarAviso("No se pudo abrir el formulario o actualizar las habitaciones.");
        }
    }

    // Solicita confirmación y elimina la habitación seleccionada
    private void eliminarHabitacion() {
        Habitacion habitacion = tablaHabitaciones.getSelectionModel().getSelectedItem();

        if (habitacion == null) {
            mostrarAviso("Selecciona una habitación para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Eliminar habitación");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Quieres eliminar la habitación "
                + habitacion.getNumeroHabitacion() + " (ID: "
                + habitacion.getIdHabitacion() + ")?");

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK) {
            return;
        }

        try {
            if (controlador.eliminarHabitacion(habitacion.getIdHabitacion())) {
                mostrarTodas();
            } else {
                mostrarAviso("No se pudo eliminar la habitación. Es posible que tenga reservas asociadas.");
            }
        } catch (RuntimeException e) {
            e.printStackTrace();
            mostrarAviso("Se ha producido un error al eliminar la habitación.");
        }
    }

    private void mostrarTodas() {

        campoBusqueda.clear();
        comboTipoHabitacion.getSelectionModel().clearSelection();

        fechaEntrada.setValue(null);
        fechaSalida.setValue(null);

        actualizarCamposBusqueda();

        cargarHabitaciones();
    }

    private String obtenerTipoHabitacion(Habitacion habitacion) {

        if (habitacion instanceof Suite) {
            return "Suite";
        }

        if (habitacion instanceof DobleTerraza) {
            return "Doble terraza";
        }

        if (habitacion instanceof DobleVistaMar) {
            return "Doble vista mar";
        }

        return "Desconocido";
    }

    private String obtenerCaracteristicas(Habitacion habitacion) {

        if (habitacion instanceof Suite suite) {

            return "Cama King: " + siNo(suite.isKingBed())
                    + " | Camas Twin: " + siNo(suite.isTwinBed());
        }

        if (habitacion instanceof DobleTerraza dobleTerraza) {

            return "Balcón: " + siNo(dobleTerraza.isBalcon())
                    + " | Terraza: " + siNo(dobleTerraza.isTerraza());
        }

        if (habitacion instanceof DobleVistaMar dobleVistaMar) {

            return "Playa grande: " + siNo(dobleVistaMar.isPlayaGrande())
                    + " | Playa pequeña: " + siNo(dobleVistaMar.isPlayaPequena());
        }

        return "";
    }

    private String obtenerNombreHotel(int idHotel) {

        for (Hotel hotel : comboHotel.getItems()) {

            if (hotel.getIdHotel() == idHotel) {
                return hotel.getNombre();
            }
        }

        return "Hotel " + idHotel;
    }

    private String siNo(boolean valor) {
        return valor ? "Sí" : "No";
    }

    private void actualizarContador() {

        labelResultados.setText(
                "Habitaciones mostradas: "
                        + tablaHabitaciones.getItems().size());
    }

    private void mostrarAviso(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.WARNING);

        alerta.setTitle("Aviso");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);

        alerta.showAndWait();
    }
}
