package dbsuite.modelo;

public class HabitacionNoDisponibleException extends IllegalArgumentException {

    public HabitacionNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}
