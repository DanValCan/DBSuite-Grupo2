package dbsuite.vista;

import dbsuite.controlador.Controlador;

public class Main
{
    public static void main(String[] args)
    {
        Controlador controlador =
                new Controlador();

        Vista vista =
                new Vista(controlador);

        vista.iniciar();
    }
}