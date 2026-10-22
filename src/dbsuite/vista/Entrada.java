package dbsuite.vista;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public final class Entrada {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private Entrada() {
    }

    public static String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = SCANNER.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El campo no puede estar vacío.");
        }
    }

    public static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(SCANNER.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Introduce un número entero válido.");
            }
        }
    }

    public static int leerEnteroEnRango(String mensaje, int minimo, int maximo) {
        while (true) {
            int numero = leerEntero(mensaje);
            if (numero >= minimo && numero <= maximo) {
                return numero;
            }
            System.out.println("El número debe estar entre " + minimo + " y " + maximo + ".");
        }
    }

    public static int leerEnteroPositivo(String mensaje) {
        return leerEnteroEnRango(mensaje, 1, Integer.MAX_VALUE);
    }

    public static double leerDecimalPositivo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double numero = Double.parseDouble(SCANNER.nextLine().trim().replace(',', '.'));
                if (numero > 0) {
                    return numero;
                }
                System.out.println("El número debe ser mayor que 0.");
            } catch (NumberFormatException e) {
                System.out.println("Introduce un número válido (por ejemplo 99.50).");
            }
        }
    }

    public static LocalDate leerFecha(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return LocalDate.parse(SCANNER.nextLine().trim(), FORMATO_FECHA);
            } catch (DateTimeParseException e) {
                System.out.println("Fecha no válida. Usa el formato dd-MM-yyyy (por ejemplo 25-12-2026).");
            }
        }
    }

    public static boolean leerSiNo(String mensaje) {
        while (true) {
            System.out.print(mensaje + " (s/n): ");
            String respuesta = SCANNER.nextLine().trim();
            if (respuesta.equalsIgnoreCase("s")) {
                return true;
            }
            if (respuesta.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Responde con s o n.");
        }
    }

    public static List<Integer> leerListaEnteros(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = SCANNER.nextLine().trim();
            List<Integer> numeros = new ArrayList<>();
            boolean correcto = !linea.isEmpty();
            if (correcto) {
                for (String parte : linea.split(",")) {
                    try {
                        numeros.add(Integer.parseInt(parte.trim()));
                    } catch (NumberFormatException e) {
                        correcto = false;
                        break;
                    }
                }
            }
            if (correcto) {
                return numeros;
            }
            System.out.println("Escribe números separados por comas (por ejemplo 1,2,3).");
        }
    }
}