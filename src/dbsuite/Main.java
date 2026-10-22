package dbsuite;

import dbsuite.controlador.Controlador;
import dbsuite.vista.VistaClientes;
import dbsuite.vista.VistaHoteles;
import dbsuite.vista.VistaMenu;
import dbsuite.vista.VistaReserva;

public class Main{

    public static void main(String[] args){



        Controlador controlador = new Controlador();



        VistaMenu vistaMenu = new VistaMenu(controlador);
        vistaMenu.menuPrincipal();
    }
}
