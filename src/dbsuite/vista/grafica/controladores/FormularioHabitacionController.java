package dbsuite.vista.grafica.controladores;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.StringConverter;

public class FormularioHabitacionController {

    private Controlador controlador;
    private boolean guardado = false;

    @FXML
    private ComboBox<Hotel> comboHotel;

    @FXML
    private TextField campoNumero;

    @FXML
    private TextField campoCapacidad;

    @FXML
    private TextField campoPrecio;

    @FXML
    private ComboBox<String> comboTipoHabitacion;

    @FXML
    private Label labelCaracteristicas;

    @FXML
    private VBox contenedorCaracteristicas;

    @FXML
    private CheckBox checkCaracteristica1;

    @FXML
    private CheckBox checkCaracteristica2;

    @FXML
    private Button botonGuardar;

    @FXML
    private Button botonCancelar;

    @FXML
    public void initialize() {

        configurarSelectorHotel();
        configurarTiposHabitacion();

        comboTipoHabitacion.setOnAction(
                event -> actualizarCaracteristicas()
        );

        botonGuardar.setOnAction(
                event -> guardarHabitacion()
        );

        botonCancelar.setOnAction(
                event -> cerrarVentana()
        );
    }

    // Recibe el controlador y el hotel seleccionado
    public void setControlador(Controlador controlador, Hotel hotelSeleccionado) {

        this.controlador = controlador;

        comboHotel.getItems().setAll(controlador.listarHoteles());

        if (hotelSeleccionado != null) {

            for (Hotel hotel : comboHotel.getItems()) {

                if (hotel.getIdHotel() == hotelSeleccionado.getIdHotel()) {

                    comboHotel.setValue(hotel);
                    break;
                }
            }
        }

        if (comboHotel.getValue() == null
                && !comboHotel.getItems().isEmpty()) {

            comboHotel.getSelectionModel().selectFirst();
        }
    }

    // Configura cómo se muestran los hoteles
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

    // Carga los tipos de habitación disponibles
    private void configurarTiposHabitacion() {

        comboTipoHabitacion.getItems().setAll(
                "Suite",
                "Doble terraza",
                "Doble vista mar"
        );
    }

    // Actualiza las características según el tipo seleccionado
    private void actualizarCaracteristicas() {

        String tipo = comboTipoHabitacion.getValue();

        checkCaracteristica1.setSelected(false);
        checkCaracteristica2.setSelected(false);

        if (tipo == null) {

            contenedorCaracteristicas.setVisible(false);

            labelCaracteristicas.setText(
                    "Selecciona un tipo de habitación."
            );

            return;
        }

        switch (tipo) {

            case "Suite" -> {

                checkCaracteristica1.setText("Cama King");
                checkCaracteristica2.setText("Camas Twin");
            }

            case "Doble terraza" -> {

                checkCaracteristica1.setText("Balcón");
                checkCaracteristica2.setText("Terraza");
            }

            case "Doble vista mar" -> {

                checkCaracteristica1.setText("Playa grande");
                checkCaracteristica2.setText("Playa pequeña");
            }
        }

        labelCaracteristicas.setText(
                "Selecciona las características de la habitación."
        );

        contenedorCaracteristicas.setVisible(true);
    }

    // Valida los datos y registra la habitación
    private void guardarHabitacion() {

        Hotel hotel = comboHotel.getValue();
        String tipo = comboTipoHabitacion.getValue();

        String textoNumero = campoNumero.getText().trim();
        String textoCapacidad = campoCapacidad.getText().trim();
        String textoPrecio = campoPrecio.getText().trim();

        // Validación de campos obligatorios
        if (hotel == null
                || tipo == null
                || textoNumero.isEmpty()
                || textoCapacidad.isEmpty()
                || textoPrecio.isEmpty()) {

            mostrarAviso("Completa todos los campos obligatorios.");
            return;
        }

        int numero;
        int capacidad;
        double precio;

        // Conversión de los campos numéricos
        try {

            numero = Integer.parseInt(textoNumero);
            capacidad = Integer.parseInt(textoCapacidad);

            precio = Double.parseDouble(
                    textoPrecio.replace(',', '.')
            );

        } catch (NumberFormatException e) {

            mostrarAviso("Introduce valores numéricos válidos.");
            return;
        }

        // Validación de valores positivos
        if (numero <= 0) {

            mostrarAviso("El número de habitación debe ser mayor que 0.");
            return;
        }

        if (capacidad <= 0) {

            mostrarAviso("La capacidad debe ser mayor que 0.");
            return;
        }

        if (!Double.isFinite(precio) || precio <= 0) {

            mostrarAviso("El precio por noche debe ser un número válido mayor que 0.");
            return;
        }

        boolean caracteristica1 = checkCaracteristica1.isSelected();
        boolean caracteristica2 = checkCaracteristica2.isSelected();

        try {

            // Comprueba que el número no esté repetido en el hotel
            for (Habitacion existente : controlador.listarHabitaciones(hotel)) {

                if (existente.getNumeroHabitacion() == numero) {

                    mostrarAviso(
                            "Ya existe una habitación con ese número en el hotel seleccionado."
                    );

                    return;
                }
            }

            // Crea la habitación según su tipo
            Habitacion habitacion = switch (tipo) {

                case "Suite" -> new Suite(
                        caracteristica1,
                        caracteristica2,
                        numero,
                        capacidad,
                        precio,
                        hotel.getIdHotel()
                );

                case "Doble terraza" -> new DobleTerraza(
                        caracteristica1,
                        caracteristica2,
                        numero,
                        capacidad,
                        precio,
                        hotel.getIdHotel()
                );

                case "Doble vista mar" -> new DobleVistaMar(
                        caracteristica1,
                        caracteristica2,
                        numero,
                        capacidad,
                        precio,
                        hotel.getIdHotel()
                );

                default -> null;
            };

            if (habitacion == null) {

                mostrarAviso("Selecciona un tipo de habitación válido.");
                return;
            }

            // Guarda la habitación mediante el controlador
            boolean resultado = controlador.agregarHabitacion(
                    hotel,
                    habitacion
            );

            if (resultado) {

                guardado = true;
                cerrarVentana();

            } else {

                mostrarAviso("No se pudo guardar la habitación.");
            }

        } catch (RuntimeException e) {

            e.printStackTrace();

            mostrarAviso("Se ha producido un error al guardar la habitación.");
        }
    }

    // Indica si la habitación se ha guardado correctamente
    public boolean isGuardado() {
        return guardado;
    }

    // Devuelve el hotel seleccionado en el formulario
    public Hotel getHotelSeleccionado() {
        return comboHotel.getValue();
    }

    // Muestra un mensaje de advertencia
    private void mostrarAviso(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.WARNING);

        alerta.setTitle("Aviso");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);

        alerta.showAndWait();
    }

    // Cierra la ventana del formulario
    private void cerrarVentana() {

        Stage ventana = (Stage) botonCancelar.getScene().getWindow();

        ventana.close();
    }
}
