
package dbsuite.vista.grafica.controladores;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.*;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class FormularioReservaController {

    private Controlador controlador;
    private Reserva reservaOriginal;
    private boolean guardado = false;

    private final Map<Integer, BooleanProperty> selecciones =
            new HashMap<>();

    @FXML
    private Label tituloFormulario;

    @FXML
    private Label subtituloFormulario;

    @FXML
    private ComboBox<Cliente> comboCliente;

    @FXML
    private ComboBox<Hotel> comboHotel;

    @FXML
    private DatePicker fechaEntrada;

    @FXML
    private DatePicker fechaSalida;

    @FXML
    private TextField campoPersonas;

    @FXML
    private Button botonBuscarHabitaciones;

    @FXML
    private TableView<Habitacion> tablaHabitaciones;

    @FXML
    private TableColumn<Habitacion, Boolean> columnaSeleccion;

    @FXML
    private TableColumn<Habitacion, Integer> columnaNumero;

    @FXML
    private TableColumn<Habitacion, String> columnaTipo;

    @FXML
    private TableColumn<Habitacion, Integer> columnaCapacidad;

    @FXML
    private TableColumn<Habitacion, Double> columnaPrecio;

    @FXML
    private Label labelHabitaciones;

    @FXML
    private Label labelCapacidad;

    @FXML
    private Label labelNoches;

    @FXML
    private Label labelImporte;

    @FXML
    private Button botonCancelar;

    @FXML
    private Button botonGuardar;

    // Inicialización del formulario
    @FXML
    public void initialize() {

        configurarSelectores();
        configurarTabla();

        botonBuscarHabitaciones.setOnAction(
                event -> buscarHabitaciones()
        );

        botonGuardar.setOnAction(
                event -> guardarReserva()
        );

        botonCancelar.setOnAction(
                event -> cerrarVentana()
        );

        // Invalidar las habitaciones si cambian el hotel o las fechas
        comboHotel.valueProperty().addListener(
                (observable, anterior, nuevo) ->
                        limpiarHabitaciones()
        );

        fechaEntrada.valueProperty().addListener(
                (observable, anterior, nuevo) ->
                        limpiarHabitaciones()
        );

        fechaSalida.valueProperty().addListener(
                (observable, anterior, nuevo) ->
                        limpiarHabitaciones()
        );

        actualizarResumen();
    }

    // Recibir el controlador principal
    public void setControlador(Controlador controlador) {

        this.controlador = controlador;

        comboCliente.getItems().setAll(
                controlador.listarClientes()
        );

        comboHotel.getItems().setAll(
                controlador.listarHoteles()
        );
    }

    // Configuración de los selectores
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

                return hotel.getNombre() + " - "
                        + hotel.getCiudad();
            }

            @Override
            public Hotel fromString(String texto) {
                return null;
            }
        });
    }

    // Configuración de la tabla de habitaciones
    private void configurarTabla() {

        tablaHabitaciones.setEditable(true);

        columnaSeleccion.setEditable(true);

        columnaSeleccion.setCellValueFactory(datos ->
                selecciones.get(
                        datos.getValue().getIdHabitacion()
                )
        );

        columnaSeleccion.setCellFactory(
                CheckBoxTableCell.forTableColumn(columnaSeleccion)
        );

        columnaNumero.setCellValueFactory(
                new PropertyValueFactory<>("numeroHabitacion")
        );

        columnaCapacidad.setCellValueFactory(
                new PropertyValueFactory<>("capacidad")
        );

        columnaPrecio.setCellValueFactory(
                new PropertyValueFactory<>("precioPorNoche")
        );

        columnaTipo.setCellValueFactory(datos ->
                new SimpleStringProperty(
                        obtenerTipoHabitacion(datos.getValue())
                )
        );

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

    // Obtener el tipo de habitación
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

        return "Habitación";
    }

    // Preparar el formulario para modificar una reserva
    public void setReserva(Reserva reserva) {

        this.reservaOriginal = reserva;

        tituloFormulario.setText("Modificar reserva");

        subtituloFormulario.setText(
                "Modifica los datos de la reserva con ID "
                        + reserva.getIdReserva() + "."
        );

        botonGuardar.setText("Guardar cambios");

        // Seleccionar el cliente original
        for (Cliente cliente : comboCliente.getItems()) {

            if (cliente.getIdCliente() == reserva.getIdCliente()) {

                comboCliente.setValue(cliente);
                break;
            }
        }

        // Recuperar las habitaciones originales
        List<Habitacion> habitaciones =
                controlador.obtenerHabitacionesPorReserva(reserva);

        Set<Integer> idsSeleccionados = new HashSet<>();

        if (habitaciones != null && !habitaciones.isEmpty()) {

            int idHotel = habitaciones.getFirst().getIdHotel();

            for (Hotel hotel : comboHotel.getItems()) {

                if (hotel.getIdHotel() == idHotel) {

                    comboHotel.setValue(hotel);
                    break;
                }
            }

            for (Habitacion habitacion : habitaciones) {

                idsSeleccionados.add(
                        habitacion.getIdHabitacion()
                );
            }
        }

        fechaEntrada.setValue(reserva.getFechaEntrada());
        fechaSalida.setValue(reserva.getFechaSalida());

        campoPersonas.setText(
                String.valueOf(reserva.getNumeroPersonas())
        );

        if (comboHotel.getValue() != null
                && fechasValidas()) {

            cargarHabitacionesDisponibles(idsSeleccionados);
        }
    }

    // Comprobar que las fechas sean válidas
    private boolean fechasValidas() {

        LocalDate entrada = fechaEntrada.getValue();
        LocalDate salida = fechaSalida.getValue();

        return entrada != null
                && salida != null
                && salida.isAfter(entrada);
    }

    // Buscar habitaciones disponibles
    private void buscarHabitaciones() {

        if (controlador == null) {
            return;
        }

        if (comboHotel.getValue() == null) {

            mostrarAviso("Selecciona un hotel.");
            return;
        }

        if (!fechasValidas()) {

            mostrarAviso(
                    "Introduce unas fechas válidas. "
                            + "La salida debe ser posterior a la entrada."
            );

            return;
        }

        Set<Integer> idsSeleccionados = new HashSet<>();

        for (Habitacion habitacion : obtenerHabitacionesSeleccionadas()) {

            idsSeleccionados.add(
                    habitacion.getIdHabitacion()
            );
        }

        cargarHabitacionesDisponibles(idsSeleccionados);
    }

    // Cargar habitaciones disponibles para las fechas seleccionadas
    private void cargarHabitacionesDisponibles(
            Set<Integer> idsSeleccionados) {

        Hotel hotel = comboHotel.getValue();

        LocalDate entrada = fechaEntrada.getValue();
        LocalDate salida = fechaSalida.getValue();

        try {

            List<Habitacion> disponibles;

            if (reservaOriginal == null) {

                disponibles =
                        controlador.buscarHabitacionesDisponibles(
                                hotel,
                                entrada,
                                salida
                        );

            } else {

                // Ignorar la propia reserva al comprobar disponibilidad
                disponibles = new ArrayList<>();

                for (Habitacion habitacion :
                        controlador.listarHabitaciones(hotel)) {

                    if (controlador.estaHabitacionDisponible(
                            habitacion,
                            entrada,
                            salida,
                            reservaOriginal.getIdReserva()
                    )) {

                        disponibles.add(habitacion);
                    }
                }
            }

            tablaHabitaciones.getItems().clear();
            selecciones.clear();

            for (Habitacion habitacion : disponibles) {

                BooleanProperty seleccionada =
                        new SimpleBooleanProperty(
                                idsSeleccionados.contains(
                                        habitacion.getIdHabitacion()
                                )
                        );

                seleccionada.addListener(
                        (observable, anterior, nuevo) ->
                                actualizarResumen()
                );

                selecciones.put(
                        habitacion.getIdHabitacion(),
                        seleccionada
                );
            }

            tablaHabitaciones.getItems().setAll(disponibles);

            actualizarResumen();

            if (disponibles.isEmpty()) {

                mostrarAviso(
                        "No hay habitaciones disponibles "
                                + "para las fechas seleccionadas."
                );
            }

        } catch (RuntimeException e) {

            limpiarHabitaciones();

            e.printStackTrace();

            mostrarAviso(
                    "No se pudo consultar la disponibilidad."
            );
        }
    }

    // Limpiar la selección de habitaciones
    private void limpiarHabitaciones() {

        tablaHabitaciones.getItems().clear();
        selecciones.clear();

        actualizarResumen();
    }

    // Obtener las habitaciones marcadas
    private List<Habitacion> obtenerHabitacionesSeleccionadas() {

        List<Habitacion> habitaciones = new ArrayList<>();

        for (Habitacion habitacion : tablaHabitaciones.getItems()) {

            BooleanProperty seleccionada =
                    selecciones.get(
                            habitacion.getIdHabitacion()
                    );

            if (seleccionada != null && seleccionada.get()) {

                habitaciones.add(habitacion);
            }
        }

        return habitaciones;
    }

    // Actualizar capacidad, noches e importe
    private void actualizarResumen() {

        List<Habitacion> habitaciones =
                obtenerHabitacionesSeleccionadas();

        int capacidad = habitaciones.stream()
                .mapToInt(Habitacion::getCapacidad)
                .sum();

        long noches = 0;
        double importe = 0;

        if (fechasValidas()) {

            noches = ChronoUnit.DAYS.between(
                    fechaEntrada.getValue(),
                    fechaSalida.getValue()
            );

            if (controlador != null && !habitaciones.isEmpty()) {

                importe = controlador.calcularImporte(
                        fechaEntrada.getValue(),
                        fechaSalida.getValue(),
                        habitaciones
                );
            }
        }

        labelHabitaciones.setText(
                "Habitaciones seleccionadas: " + habitaciones.size()
        );

        labelCapacidad.setText(
                "Capacidad total: " + capacidad + " personas"
        );

        labelNoches.setText(
                "Número de noches: " + noches
        );

        labelImporte.setText(
                String.format("%.2f €", importe)
        );
    }

    // Guardar una reserva nueva o modificada
    private void guardarReserva() {

        if (controlador == null) {
            return;
        }

        Cliente cliente = comboCliente.getValue();
        Hotel hotel = comboHotel.getValue();

        if (cliente == null || hotel == null) {

            mostrarAviso("Selecciona un cliente y un hotel.");
            return;
        }

        if (!fechasValidas()) {

            mostrarAviso(
                    "La fecha de salida debe ser posterior "
                            + "a la fecha de entrada."
            );

            return;
        }

        int personas;

        try {

            personas = Integer.parseInt(
                    campoPersonas.getText().trim()
            );

        } catch (NumberFormatException e) {

            mostrarAviso(
                    "Introduce un número de personas válido."
            );

            return;
        }

        if (personas <= 0) {

            mostrarAviso(
                    "El número de personas debe ser mayor que cero."
            );

            return;
        }

        List<Habitacion> habitaciones =
                obtenerHabitacionesSeleccionadas();

        if (habitaciones.isEmpty()) {

            mostrarAviso(
                    "Selecciona al menos una habitación."
            );

            return;
        }

        int capacidad = habitaciones.stream()
                .mapToInt(Habitacion::getCapacidad)
                .sum();

        if (capacidad < personas) {

            mostrarAviso(
                    "Las habitaciones seleccionadas no tienen "
                            + "capacidad suficiente."
            );

            return;
        }

        try {

            Reserva resultado;

            if (reservaOriginal == null) {

                resultado = controlador.crearReserva(
                        cliente,
                        fechaEntrada.getValue(),
                        fechaSalida.getValue(),
                        personas,
                        habitaciones
                );

            } else {

                Reserva nuevosDatos = new Reserva(
                        reservaOriginal.getIdReserva(),
                        cliente.getIdCliente(),
                        fechaEntrada.getValue(),
                        fechaSalida.getValue(),
                        personas,
                        0,
                        reservaOriginal.getEstado()
                );

                resultado = controlador.modificarReserva(
                        reservaOriginal.getIdReserva(),
                        nuevosDatos,
                        habitaciones
                );
            }

            if (resultado != null) {

                guardado = true;
                cerrarVentana();

            } else {

                mostrarAviso(
                        "No se pudo guardar la reserva. "
                                + "Comprueba los datos introducidos."
                );
            }

        } catch (FechaReservaInvalidaException
                 | HabitacionNoDisponibleException
                 | ReservaNoEncontradaException e) {

            mostrarAviso(e.getMessage());

        } catch (RuntimeException e) {

            e.printStackTrace();

            mostrarAviso(
                    "Se produjo un error al guardar la reserva."
            );
        }
    }

    // Comprobar si se ha guardado la reserva
    public boolean isGuardado() {

        return guardado;
    }

    // Mostrar mensajes de advertencia
    private void mostrarAviso(String mensaje) {

        Alert aviso = new Alert(Alert.AlertType.WARNING);

        aviso.setTitle("Aviso");
        aviso.setHeaderText(null);
        aviso.setContentText(mensaje);

        if (botonGuardar.getScene() != null) {

            aviso.initOwner(
                    botonGuardar.getScene().getWindow()
            );
        }

        aviso.showAndWait();
    }

    // Cerrar el formulario
    private void cerrarVentana() {

        Stage ventana = (Stage)
                botonCancelar.getScene().getWindow();

        ventana.close();
    }
}
