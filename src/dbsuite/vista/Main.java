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