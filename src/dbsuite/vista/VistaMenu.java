package dbsuite.vista;

import dbsuite.controlador.Controlador;

import java.util.Scanner;

public class VistaMenu {

    private Controlador controlador;
    private Scanner scanner;

    public VistaMenu(Controlador controlador) {
        this.controlador = controlador;
        this.scanner = new Scanner (System.in);
    }

    public void menuPrincipal(){

        int opcion;

        do{
            System.out.println();
            System.out.println("Menú Principal: ");
            System.out.println("__________________________________");
            System.out.println("1. Gestión de hoteles");
            System.out.println("2. Gestión de habitaciones");
            System.out.println("3. Gestión de Clientes");
            System.out.println("4. Gestión de Reservas");
            System.out.println("5. Salir");
            System.out.println("__________________________________");
            System.out.printf("Opción: ");
            opcion = Integer.parseInt(scanner.next());

            switch (opcion) {
                case 1:
                    System.out.println();
                    gestionHoteles();
                    break;
                case 2:
                    System.out.println();
                    System.out.println("¡¡Gestionamos los habitaciones!!");
                    System.out.println();
                    break;
                case 3:
                    System.out.println();
                    System.out.println("¡¡Gestionamos los clientes!!");
                    System.out.println();
                    break;
                case 4:
                    System.out.println();
                    System.out.println("¡¡Gestionamos los reservas!!");
                    System.out.println();
                    break;
                case 5:
                    System.out.println();
                    System.out.println("¡¡HASTA PRONTO!!");
                    System.out.println();
                    break;
                default:
                    throw new IllegalArgumentException("Opción no válida");
            }

        }while(opcion != 5);
    }

    public void gestionHoteles(){

        int opcion;
        VistaHoteles vistaHoteles = new VistaHoteles(controlador);

        do{
            System.out.println();
            System.out.println("Gestión Hoteles");
            System.out.println("__________________________________");
            System.out.println("1. Agregar un hotel");
            System.out.println("2. Listar hoteles");
            System.out.println("3. Salir");
            System.out.println("__________________________________");
            System.out.printf("Opción: ");
            opcion = Integer.parseInt(scanner.next());

            switch (opcion) {
                case 1:
                    vistaHoteles.agregarHotel();
                    break;
                case 2:
                    vistaHoteles.listarHoteles();
                    break;
                case 3:
                    break;
                default:
                    throw new IllegalArgumentException("Opción no válida");
            }

        }while(opcion != 3);

    }
}
