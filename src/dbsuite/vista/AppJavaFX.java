package dbsuite.vista;

import dbsuite.controlador.Controlador;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class AppJavaFX extends Application {

    private Controlador controlador;

    @Override
    public void init() {
        controlador = new Controlador();
    }

    @Override
    public void start(Stage stage) {
        TabPane tabs = new TabPane();
        tabs.getTabs().addAll(
                new ClientesTab(controlador),
                new HotelesTab(controlador),
                new HabitacionesTab(controlador),
                new ReservasTab(controlador)
        );

        BorderPane root = new BorderPane(tabs);
        stage.setTitle("DBSuite - Gestión Hotelera");
        stage.setScene(new Scene(root, 1024, 680));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
