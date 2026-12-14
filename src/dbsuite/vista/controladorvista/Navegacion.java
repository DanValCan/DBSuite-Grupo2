package dbsuite.vista;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

public final class Navegacion {

    // Clase de utilidad: evitamos instanciarla por error
    private Navegacion() {
    }

    /**
     * Cambia la vista actual reemplazando el root de la Scene.
     *
     * @param origen   cualquier nodo de la vista actual (por ejemplo, el botón pulsado)
     * @param rutaFxml ruta en resources empezando por '/', ej.: "/fxml/menu_clientes.fxml"
     * @param titulo   nuevo título de la ventana (si es null, mantiene el actual)
     */
    public static void cambiarVista(Node origen, String rutaFxml, String titulo) throws IOException {
        Objects.requireNonNull(origen, "El nodo origen no puede ser null");
        Scene escena = origen.getScene();
        if (escena == null) {
            throw new IllegalStateException("El nodo origen todavía no pertenece a una Scene");
        }

        Parent nuevaRaiz = cargarFxml(rutaFxml);
        escena.setRoot(nuevaRaiz);

        if (escena.getWindow() instanceof Stage stage) {
            if (titulo != null) {
                stage.setTitle(titulo);
            }
            // Si una vista tiene un tamaño preferido mayor que la escena actual,
            // puedes descomentar estas líneas o ajustar el Stage según convenga:
            // stage.sizeToScene();
        }
    }

    /**
     * Carga un FXML y devuelve su nodo raíz.
     */
    public static Parent cargarFxml(String rutaFxml) throws IOException {
        URL recurso = Navegacion.class.getResource(rutaFxml);
        if (recurso == null) {
            throw new IOException("No se ha encontrado el archivo FXML en resources: " + rutaFxml);
        }
        FXMLLoader loader = new FXMLLoader(recurso);
        return loader.load();
    }

    /**
     * Variante útil si necesitas obtener el controlador de la vista cargada
     * (por ejemplo, para pasarle un objeto o dato antes de mostrarla).
     */
    public static <T> T cambiarVistaYDevolverControlador(Node origen, String rutaFxml, String titulo) throws IOException {
        Objects.requireNonNull(origen, "El nodo origen no puede ser null");
        Scene escena = origen.getScene();
        if (escena == null) {
            throw new IllegalStateException("El nodo origen todavía no pertenece a una Scene");
        }

        URL recurso = Navegacion.class.getResource(rutaFxml);
        if (recurso == null) {
            throw new IOException("No se ha encontrado el archivo FXML en resources: " + rutaFxml);
        }

        FXMLLoader loader = new FXMLLoader(recurso);
        Parent nuevaRaiz = loader.load();
        escena.setRoot(nuevaRaiz);

        if (titulo != null && escena.getWindow() instanceof Stage stage) {
            stage.setTitle(titulo);
        }

        return loader.getController();
    }
}