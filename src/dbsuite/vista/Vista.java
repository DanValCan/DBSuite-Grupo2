package dbsuite.vista;

import dbsuite.controlador.Controlador;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

//import java.util.Scanner;

public class Vista {
    /*private final Scanner scanner;
    private final Controlador controlador;

    private final MenuClientes menuClientes;
    private final MenuHoteles menuHoteles;
    private final MenuHabitaciones menuHabitaciones;
    private final MenuReservas menuReservas;

    public Vista(Controlador controlador) {
        this.controlador = controlador;
        this.scanner = new Scanner(System.in);

        this.menuClientes = new MenuClientes(controlador, scanner);
        this.menuHoteles = new MenuHoteles(controlador, scanner);
        this.menuHabitaciones = new MenuHabitaciones(controlador, scanner);
        this.menuReservas = new MenuReservas(controlador, scanner);
    }

    public void iniciar() {
        int opcion;

        do {
            mostrarMenuPrincipal();

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> menuClientes.mostrar();
                case 2 -> menuHoteles.mostrar();
                case 3 -> menuHabitaciones.mostrar();
                case 4 -> menuReservas.mostrar();

                case 0 -> System.out.println("Cerrando DBSuite...");

                default -> System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        scanner.close();
    }

    private void mostrarMenuPrincipal() {
        System.out.println("""
                
                ╭──────────────────────────╮
                │       DBSUITE HOTEL      │
                ╰──────────────────────────╯
                ╭──────────────────────────╮
                │1. Gestión de clientes    │
                │2. Gestión de hoteles     │
                │3. Gestión de habitaciones│
                │4. Gestión de reservas    │
                │                          │
                │0. Salir                  │
                │                          │
                ╰──────────────────────────╯
                """);
    }

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);


            String entrada = scanner.nextLine();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("""
                        ╭───────────────────────────────────╮
                        │ Debes introducir un número válido │
                        ╰───────────────────────────────────╯
                        """);
            }
        }
    }*/

    private final Controlador controlador;

    public Vista(Controlador controlador) {
        this.controlador = controlador;
    }

    public void iniciar() {
        AppJavaFX.setControlador(controlador);
        Application.launch(AppJavaFX.class);
    }

    public static class AppJavaFX extends Application {
        private static Controlador controladorApp;

        private BorderPane root;
        private VBox menuPrincipalView;

        private ClientesTab clientesTab;
        private HotelesTab hotelesTab;
        private HabitacionesTab habitacionesTab;
        private ReservasTab reservasTab;

        public static void setControlador(Controlador controlador) {
            controladorApp = controlador;
        }

        @Override
        public void start(Stage stage) {

            root = new BorderPane();

            clientesTab = new ClientesTab(controladorApp);
            hotelesTab = new HotelesTab(controladorApp);
            habitacionesTab = new HabitacionesTab(controladorApp);
            reservasTab = new ReservasTab(controladorApp);

            menuPrincipalView = crearMenuPrincipal();
            mostrarMenuPrincipal();

            stage.setTitle("DBSuite - Menú Principal");
            stage.setScene(new Scene(root, 1024, 680));
            stage.show();

        }

        private VBox crearMenuPrincipal() {
            Label titulo = new Label("DBSuite - Gestión Hotelera");
            titulo.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

            Label subtitulo = new Label("Elige una opción para continuar:");

            Button btnClientes = new Button("Gestión de Clientes");
            btnClientes.setMaxWidth(Double.MAX_VALUE);
            btnClientes.setOnAction(e -> abrirSeccion("Gestión de Clientes", clientesTab.getContent(), () -> {}));

            Button btnHoteles = new Button("Gestión de Hoteles");
            btnHoteles.setMaxWidth(Double.MAX_VALUE);
            btnHoteles.setOnAction(e -> abrirSeccion("Gestión de Hoteles", hotelesTab.getContent(), hotelesTab::refrescarTabla));

            Button btnHabitaciones = new Button("Gestión de Habitaciones");
            btnHabitaciones.setMaxWidth(Double.MAX_VALUE);
            btnHabitaciones.setOnAction(e -> abrirSeccion("Gestión de Habitaciones", habitacionesTab.getContent(), () -> {
                habitacionesTab.cargarHoteles();
                habitacionesTab.refrescarHabitaciones();
            }));

            Button btnReservas = new Button("Gestión de Reservas");
            btnReservas.setMaxWidth(Double.MAX_VALUE);
            btnReservas.setOnAction(e -> abrirSeccion("Gestión de Reservas", reservasTab.getContent(), () -> {
                reservasTab.cargarSelectores();
                reservasTab.refrescarReservas();
            }));

            VBox botones = new VBox(12, btnClientes, btnHoteles, btnHabitaciones, btnReservas);
            botones.setMaxWidth(320);

            VBox caja = new VBox(16, titulo, subtitulo, botones);
            caja.setAlignment(Pos.CENTER);
            caja.setPadding(new Insets(24));
            return caja;
        }

        private void abrirSeccion(String tituloSeccion, Node contenidoSeccion, Runnable alAbrir) {
            if (alAbrir != null) {
                alAbrir.run();
            }

            Button btnVolver = new Button("← Menú principal");
            btnVolver.setOnAction(e -> mostrarMenuPrincipal());

            Label lblTitulo = new Label(tituloSeccion);
            lblTitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

            HBox barraSuperior = new HBox(12, btnVolver, lblTitulo);
            barraSuperior.setAlignment(Pos.CENTER_LEFT);
            barraSuperior.setPadding(new Insets(10, 12, 10, 12));

            root.setTop(barraSuperior);
            root.setCenter(contenidoSeccion);
        }

        private void mostrarMenuPrincipal() {
            root.setTop(null);
            root.setCenter(menuPrincipalView);
        }
    }
            /*TabPane menuPrincipal = new TabPane();
            menuPrincipal.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

            ClientesTab clientesTab = new ClientesTab(controladorApp);
            HotelesTab hotelesTab = new HotelesTab(controladorApp);
            HabitacionesTab habitacionesTab = new HabitacionesTab(controladorApp);
            ReservasTab reservasTab = new ReservasTab(controladorApp);

            Tab menuPrincipalTab = crearTabMenuPrincipal(menuPrincipal, clientesTab, hotelesTab, habitacionesTab, reservasTab);
            menuPrincipal.getTabs().addAll(menuPrincipalTab,clientesTab, hotelesTab, habitacionesTab, reservasTab);

            menuPrincipal.getSelectionModel().selectedItemProperty().addListener((obs, oldTab, newTab) -> {
                if (newTab == hotelesTab) {
                    hotelesTab.refrescarTabla();
                } else if (newTab == habitacionesTab) {
                    habitacionesTab.cargarHoteles();
                    habitacionesTab.refrescarHabitaciones();
                } else if (newTab == reservasTab) {
                    reservasTab.cargarSelectores();
                    reservasTab.refrescarReservas();
                }
            });

            stage.setTitle("DBSuite - Gestión Hotelera");
            stage.setScene(new Scene(menuPrincipal, 1024, 680));
            stage.show();
        }

        private Tab crearTabMenuPrincipal(
                TabPane tabPane,
                Tab clientesTab,
                Tab hotelesTab,
                Tab habitacionesTab,
                Tab reservasTab
        ) {
            Tab tab = new Tab("Menú principal");
            tab.setClosable(false);

            javafx.scene.control.Label titulo = new javafx.scene.control.Label("DBSuite - Menú Principal");
            titulo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

            javafx.scene.control.Label subtitulo = new javafx.scene.control.Label("Selecciona el módulo que deseas gestionar:");

            javafx.scene.control.Button btnClientes = new javafx.scene.control.Button("Gestión de Clientes");
            btnClientes.setMaxWidth(Double.MAX_VALUE);
            btnClientes.setOnAction(e -> tabPane.getSelectionModel().select(clientesTab));

            javafx.scene.control.Button btnHoteles = new javafx.scene.control.Button("Gestión de Hoteles");
            btnHoteles.setMaxWidth(Double.MAX_VALUE);
            btnHoteles.setOnAction(e -> tabPane.getSelectionModel().select(hotelesTab));

            javafx.scene.control.Button btnHabitaciones = new javafx.scene.control.Button("Gestión de Habitaciones");
            btnHabitaciones.setMaxWidth(Double.MAX_VALUE);
            btnHabitaciones.setOnAction(e -> tabPane.getSelectionModel().select(habitacionesTab));

            javafx.scene.control.Button btnReservas = new javafx.scene.control.Button("Gestión de Reservas");
            btnReservas.setMaxWidth(Double.MAX_VALUE);
            btnReservas.setOnAction(e -> tabPane.getSelectionModel().select(reservasTab));

            javafx.scene.layout.VBox botones = new javafx.scene.layout.VBox(10, btnClientes, btnHoteles, btnHabitaciones, btnReservas);
            botones.setMaxWidth(320);

            javafx.scene.layout.VBox contenedor = new javafx.scene.layout.VBox(16, titulo, subtitulo, botones);
            contenedor.setAlignment(javafx.geometry.Pos.CENTER);
            contenedor.setPadding(new javafx.geometry.Insets(24));

            tab.setContent(contenedor);
            return tab;
        }*/
}
