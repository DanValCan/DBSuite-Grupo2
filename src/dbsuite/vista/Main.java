package dbsuite.vista;

import dbsuite.controlador.Controlador;
import dbsuite.utilidad.JPAUtil;
import javafx.application.Application;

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
            //Application.launch(AppJavaFX.class, args);
        } finally {
            JPAUtil.cerrar();
        }
    }
}