package dbsuite;

import dbsuite.controlador.Controlador;
import dbsuite.vista.VistaClientes;
import dbsuite.vista.VistaHoteles;
import dbsuite.vista.VistaMenu;
import dbsuite.vista.VistaReserva;

public class Main{

    public static void main(String[] args){

        /*Hotel hotel1 = new Hotel(1, "Hotel desilusión", "Palma", "07010");
        Hotel hotel2 = new Hotel(2, "Hotel BCN", "Barcelona", "08800");

        hotel1.imprimirHoteles();
        hotel2.imprimirHoteles();

        Reserva reserva1 = new Reserva(1, LocalDate.of(2026, 10, 8),
                LocalDate.of(2026,10,10), 2,
                153.0, EstadoReserva.CONFIRMADA);
        Reserva reserva2 = new Reserva(2, LocalDate.of(2026, 11, 14),
                LocalDate.of(2026,11,17), 2,
                186.0, EstadoReserva.CONFIRMADA);

        reserva1.imprimirReservas();
        reserva2.imprimirReservas();

        Cliente cliente1 = new Cliente(1, "Pepito", "Palotes", "+34817436478",
                "pepito23@palotes.com", "07008", TipoDocumento.DNI, "41324345T");
        Cliente cliente2 = new Cliente(2, "Juan", "Palomo", "+34956874354",
                "juan36@palomo.com", "47300", TipoDocumento.NIE, "X52968741");

        cliente1.imprimirClientes();
        cliente2.imprimirClientes();*/

        Controlador controlador = new Controlador();

        /*VistaClientes vistaClientes = new VistaClientes(controlador);
        vistaClientes.agregarCliente();
        vistaClientes.listarClientes();

        VistaHoteles vistaHoteles = new VistaHoteles(controlador);
        vistaHoteles.agregarHotel();
        vistaHoteles.listarHoteles();
        */
        //VistaReserva vistaReserva = new VistaReserva(controlador);
        //vistaReserva.agregarReserva();
        //vistaReserva.listarReservas();

        VistaMenu vistaMenu = new VistaMenu(controlador);
        vistaMenu.menuPrincipal();
    }
}
