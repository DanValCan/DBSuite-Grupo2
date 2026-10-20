package dbsuite;

import dbsuite.controlador.ControladorClientes;
import dbsuite.controlador.ControladorHabitaciones;
import dbsuite.controlador.ControladorHoteles;
import dbsuite.controlador.ControladorReservas;
import dbsuite.modelo.Datos;
import dbsuite.vista.VistaClientes;
import dbsuite.vista.VistaMenu;

public class Main{

    public static void main(String[] args){

        Datos datos = new Datos();

        datos.cargarDatosPrueba();

        ControladorClientes controladorClientes = new ControladorClientes(datos);
        ControladorHoteles controladorHoteles = new ControladorHoteles(datos);
        ControladorHabitaciones controladorHabitaciones = new ControladorHabitaciones(datos);
        ControladorReservas controladorReservas = new ControladorReservas(datos);


        VistaMenu vistaMenu = new VistaMenu(controladorClientes,controladorHabitaciones,controladorHoteles,controladorReservas);
        vistaMenu.menuPrincipal();

    }
}
