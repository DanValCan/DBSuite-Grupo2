/*
        package dbsuite.vista;

import dbsuite.controlador.Controlador;
import dbsuite.utilidad.JPAUtil;

public class Main
{
    public static void main(String[] args)
    {
        try{
            Controlador controlador =
                    new Controlador();

            Vista vista =
                    new Vista(controlador);

            vista.iniciar();
        } finally {
            JPAUtil.cerrar();
        }
    }
}

 */

package dbsuite.vista;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/style/fxml/inicio.fxml")
        );

        Parent root = loader.load();

        Scene escena = new Scene(root);

        stage.setTitle("DBSuite - Gestión hotelera");
        stage.setScene(escena);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}