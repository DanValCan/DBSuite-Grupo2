package dbsuite.vista.controladorvista;

import dbsuite.controlador.Controlador;
import dbsuite.modelo.Hotel;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.util.List;
import java.util.Optional;

public class VC_Hoteles {

    private final Controlador controlador = new Controlador();

    @FXML
    private ListView<Hotel> lv_lista_hoteles;

    @FXML
    private ListView<String> lv_datos_hotel;

    @FXML
    private TextField tf_buscar_hotel_ciudad;

    @FXML
    private TextField tf_buscar_hotel_id;


    // INICIALIZACIÓN

    @FXML
    private void initialize() {

        lv_lista_hoteles.setPlaceholder(
                new Label("No se han encontrado hoteles.")
        );

        configurarListaHoteles();
        configurarSeleccionHotel();
        cargarHoteles();
    }


    // CARGAR HOTELES

    private void cargarHoteles() {

        List<Hotel> hoteles = controlador.listarHoteles();

        lv_lista_hoteles.setItems(
                FXCollections.observableArrayList(hoteles)
        );
    }


    // CONFIGURAR REPRESENTACIÓN DE LOS HOTELES

    private void configurarListaHoteles() {

        lv_lista_hoteles.setCellFactory(lista -> new ListCell<Hotel>() {

            @Override
            protected void updateItem(Hotel hotel, boolean empty) {

                super.updateItem(hotel, empty);

                if (empty || hotel == null) {
                    setText(null);
                } else {
                    setText(
                            hotel.getIdHotel() + " - " +
                                    hotel.getNombre() + " (" +
                                    hotel.getCiudad() + ")"
                    );
                }
            }
        });
    }


    // DETECTAR SELECCIÓN DE HOTELES

    private void configurarSeleccionHotel() {

        lv_lista_hoteles.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, anterior, seleccionado) -> {

                    mostrarDatosHotel(seleccionado);

                });
    }


    // MOSTRAR DATOS DEL HOTEL SELECCIONADO

    private void mostrarDatosHotel(Hotel hotel) {

        lv_datos_hotel.getItems().clear();

        if (hotel != null) {

            lv_datos_hotel.getItems().addAll(
                    "ID: " + hotel.getIdHotel(),
                    "Nombre: " + hotel.getNombre(),
                    "Ciudad: " + hotel.getCiudad(),
                    "Código postal: " + hotel.getCodigoPostal()
            );
        }
    }


    // BUSCAR HOTELES

    @FXML
    private void buscarHotel() {

        String ciudad = tf_buscar_hotel_ciudad.getText().trim();
        String id = tf_buscar_hotel_id.getText().trim();

        lv_lista_hoteles.getSelectionModel().clearSelection();
        lv_datos_hotel.getItems().clear();

        // BUSCAR POR ID

        if (!id.isEmpty()) {

            try {

                int idHotel = Integer.parseInt(id);

                Hotel hotel = controlador.buscarHotelPorId(idHotel);

                lv_lista_hoteles.getItems().clear();

                if (hotel != null) {
                    lv_lista_hoteles.getItems().add(hotel);
                }

            } catch (NumberFormatException e) {

                mostrarAviso("El ID debe ser un número entero.");

            }

            // BUSCAR POR CIUDAD

        } else if (!ciudad.isEmpty()) {

            List<Hotel> hoteles =
                    controlador.buscarHotelesPorCiudad(ciudad);

            lv_lista_hoteles.getItems().setAll(hoteles);

            // MOSTRAR TODOS LOS HOTELES

        } else {

            cargarHoteles();

        }
    }


    // NUEVO HOTEL

    @FXML
    private void nuevoHotel() {

        Optional<Hotel> resultado = mostrarFormularioHotel();

        resultado.ifPresent(hotel -> {

            try {

                controlador.agregarHotel(hotel);

                tf_buscar_hotel_ciudad.clear();
                tf_buscar_hotel_id.clear();

                cargarHoteles();

            } catch (RuntimeException e) {

                mostrarAviso("No se ha podido registrar el hotel.");
                e.printStackTrace();

            }
        });
    }


    // FORMULARIO NUEVO HOTEL

    private Optional<Hotel> mostrarFormularioHotel() {

        Dialog<Hotel> dialogo = new Dialog<>();

        dialogo.setTitle("Nuevo hotel");
        dialogo.setHeaderText("Introduce los datos del nuevo hotel");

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
        TextField ciudad = new TextField();
        TextField codigoPostal = new TextField();

        // ORGANIZAR FORMULARIO

        GridPane formulario = new GridPane();

        formulario.setHgap(15);
        formulario.setVgap(15);
        formulario.setPadding(new Insets(20));

        formulario.add(new Label("Nombre:"), 0, 0);
        formulario.add(nombre, 1, 0);

        formulario.add(new Label("Ciudad:"), 0, 1);
        formulario.add(ciudad, 1, 1);

        formulario.add(new Label("Código postal:"), 0, 2);
        formulario.add(codigoPostal, 1, 2);

        dialogo.getDialogPane().setContent(formulario);

        // VALIDAR CAMPOS

        Button guardar = (Button) dialogo.getDialogPane()
                .lookupButton(botonGuardar);

        guardar.disableProperty().bind(
                javafx.beans.binding.Bindings.createBooleanBinding(
                        () -> nombre.getText().isBlank()
                                || ciudad.getText().isBlank()
                                || codigoPostal.getText().isBlank(),
                        nombre.textProperty(),
                        ciudad.textProperty(),
                        codigoPostal.textProperty()
                )
        );

        // CREAR OBJETO HOTEL

        dialogo.setResultConverter(boton -> {

            if (boton == botonGuardar) {

                return new Hotel(
                        nombre.getText().trim(),
                        ciudad.getText().trim(),
                        codigoPostal.getText().trim()
                );
            }

            return null;
        });

        return dialogo.showAndWait();
    }


    // MOSTRAR AVISOS

    private void mostrarAviso(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.WARNING);

        alerta.setTitle("Aviso");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);

        alerta.showAndWait();
    }
}