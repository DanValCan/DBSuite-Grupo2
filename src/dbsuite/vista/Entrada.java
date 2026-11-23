package dbsuite.vista;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Entrada
{
    private final Scanner scanner;

    public Entrada(Scanner scanner)
    {
        this.scanner = scanner;
    }

    public String leerTexto(String mensaje)
    {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    public int leerEntero(String mensaje)
    {
        while (true)
        {
            try
            {
                return Integer.parseInt(leerTexto(mensaje));
            }
            catch (NumberFormatException e)
            {
                System.out.println("Introduce un número entero válido.");
            }
        }
    }

    public double leerDouble(String mensaje)
    {
        while (true)
        {
            try
            {
                return Double.parseDouble(
                        leerTexto(mensaje).replace(',', '.')
                );
            }
            catch (NumberFormatException e)
            {
                System.out.println("Introduce un número válido.");
            }
        }
    }

    public LocalDate leerFecha(String mensaje)
    {
        while (true)
        {
            try
            {
                return LocalDate.parse(leerTexto(mensaje));
            }
            catch (DateTimeParseException e)
            {
                System.out.println(
                        "Formato incorrecto. Usa AAAA-MM-DD."
                );
            }
        }
    }
}