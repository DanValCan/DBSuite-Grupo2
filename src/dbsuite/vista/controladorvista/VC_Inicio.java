package dbsuite.vista.controladorvista;

import dbsuite.vista.Navegacion;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class VC_Inicio {

    @FXML
    private VBox vbox;


    @FXML
    private void irAClientes(ActionEvent event) {
        try {
            Node origen = (Node) event.getSource();
            Navegacion.cambiarVista(
                    origen,
                    "/style/fxml/menu_clientes.fxml",
                    "DBSuite - Gestión de clientes"
            );
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void salir(ActionEvent event) {
        Node origen = (Node) event.getSource();
        origen.getScene().getWindow().hide();
    }

    @FXML
    private void irAHoteles(ActionEvent event) {

        try {
            Node origen = (Node) event.getSource();

            Navegacion.cambiarVista(
                    origen,
                    "/style/fxml/menu_hoteles.fxml",
                    "DBSuite - Gestión de hoteles"
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}