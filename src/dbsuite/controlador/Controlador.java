package dbsuite.controlador;

import dbsuite.modelo.Cliente;
import dbsuite.modelo.TipoDocumento;
import dbsuite.modelo.Datos;
import dbsuite.modelo.Hotel;
import dbsuite.modelo.EstadoReserva;
import dbsuite.modelo.Reserva;

import java.time.LocalDate;
import java.util.ArrayList;

public class Controlador {

    //Declarar Variables
    private Datos datosCliente;
    private Datos datosHotel;
    private Datos datosReserva;

    //Constructor.
    public Controlador() {
        datosCliente = new Datos();
        datosHotel = new Datos();
        datosReserva = new Datos();
    }
}
