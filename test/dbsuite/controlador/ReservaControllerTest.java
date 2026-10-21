package dbsuite.controlador;

import dbsuite.modelo.*;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReservaControllerTest
{
    @Test
    void calcularImporteTresNoches()
    {
        // ARRANGE
        Datos datos = new Datos();

        ReservaController controller =
                new ReservaController(datos);

        Habitacion habitacion =
                new Suite(
                        true,
                        false,
                        1,
                        101,
                        2,
                        100.0
                );

        List<Habitacion> habitaciones =
                List.of(habitacion);

        LocalDate entrada =
                LocalDate.of(2026, 11, 10);

        LocalDate salida =
                LocalDate.of(2026, 11, 13);

        // ACT
        double resultado =
                controller.calcularImporte(
                        entrada,
                        salida,
                        habitaciones
                );

        // ASSERT
        assertEquals(
                300.0,
                resultado
        );
    }
}