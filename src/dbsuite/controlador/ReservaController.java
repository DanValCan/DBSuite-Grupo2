
package dbsuite.controlador;

import dbsuite.modelo.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ReservaController {

    private Datos datos;
    private HabitacionController habitacionController;

    public ReservaController(Datos datos) {

        this.datos = datos;

        habitacionController = new HabitacionController(datos);
    }

    // Listar todas las reservas
    public List<Reserva> listarReservas() {

        return datos.getReservas();
    }

    // Buscar una reserva por su ID
    public Reserva buscarReservaPorId(int idReserva) {

        return datos.buscarReservaPorId(idReserva);
    }

    // Calcular el importe total de la estancia
    public double calcularImporte(
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            List<Habitacion> habitaciones) {

        long noches = ChronoUnit.DAYS.between(
                fechaEntrada,
                fechaSalida
        );

        double precioPorNoche = 0;

        for (Habitacion habitacion : habitaciones) {

            precioPorNoche += habitacion.getPrecioPorNoche();
        }

        return noches * precioPorNoche;
    }

    // Validar las fechas de la reserva
    public boolean validarFechas(
            LocalDate fechaEntrada,
            LocalDate fechaSalida) {

        return fechaEntrada != null
                && fechaSalida != null
                && fechaSalida.isAfter(fechaEntrada);
    }

    // Crear una nueva reserva
    public Reserva crearReserva(
            Cliente cliente,
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            int numeroPersonas,
            List<Habitacion> habitaciones)
            throws FechaReservaInvalidaException,
            HabitacionNoDisponibleException {

        if (cliente == null || numeroPersonas <= 0) {
            return null;
        }

        if (habitaciones == null
                || habitaciones.isEmpty()
                || hayHabitacionesNulas(habitaciones)) {

            return null;
        }

        if (hayHabitacionesDuplicadas(habitaciones)) {
            return null;
        }

        if (!pertenecenAlMismoHotel(habitaciones)) {
            return null;
        }

        if (!validarCapacidad(habitaciones, numeroPersonas)) {
            return null;
        }

        if (fechaEntrada == null || fechaSalida == null) {

            throw new FechaReservaInvalidaException(
                    "Las fechas de entrada y salida son obligatorias."
            );
        }

        if (!validarFechas(fechaEntrada, fechaSalida)) {

            throw new FechaReservaInvalidaException(
                    "Fechas inválidas. Entrada: "
                            + fechaEntrada
                            + ", salida: "
                            + fechaSalida
            );
        }

        // Comprobar la disponibilidad de todas las habitaciones
        for (Habitacion habitacion : habitaciones) {

            if (!habitacionController.estaHabitacionDisponible(
                    habitacion,
                    fechaEntrada,
                    fechaSalida
            )) {

                throw new HabitacionNoDisponibleException(
                        "La habitación "
                                + habitacion.getNumeroHabitacion()
                                + " no está disponible "
                                + "para las fechas seleccionadas."
                );
            }
        }

        double importeTotal = calcularImporte(
                fechaEntrada,
                fechaSalida,
                habitaciones
        );

        Reserva reserva = new Reserva(
                cliente.getIdCliente(),
                fechaEntrada,
                fechaSalida,
                numeroPersonas,
                importeTotal,
                EstadoReserva.CONFIRMADA
        );

        return datos.agregarReserva(reserva, habitaciones);
    }

    // Cancelar una reserva existente
    public boolean cancelarReserva(int idReserva)
            throws ReservaNoEncontradaException {

        Reserva reserva = datos.buscarReservaPorId(idReserva);

        if (reserva == null) {

            throw new ReservaNoEncontradaException(
                    "No se ha encontrado una reserva con el ID "
                            + idReserva
            );
        }

        if (reserva.getEstado() == EstadoReserva.CANCELADA) {

            return false;
        }

        return datos.cambiarEstadoReserva(
                idReserva,
                EstadoReserva.CANCELADA
        );
    }

    // Modificar una reserva existente
    public Reserva modificarReserva(
            int idReserva,
            Reserva nuevosDatos,
            List<Habitacion> habitaciones)
            throws ReservaNoEncontradaException,
            FechaReservaInvalidaException,
            HabitacionNoDisponibleException {

        Reserva reservaOriginal =
                datos.buscarReservaPorId(idReserva);

        if (reservaOriginal == null) {

            throw new ReservaNoEncontradaException(
                    "No se ha encontrado una reserva con el ID "
                            + idReserva
            );
        }

        // Impedir la modificación de reservas canceladas
        if (reservaOriginal.getEstado() == EstadoReserva.CANCELADA) {

            return null;
        }

        if (nuevosDatos == null
                || nuevosDatos.getNumeroPersonas() <= 0) {

            return null;
        }

        if (habitaciones == null
                || habitaciones.isEmpty()
                || hayHabitacionesNulas(habitaciones)) {

            return null;
        }

        if (hayHabitacionesDuplicadas(habitaciones)) {
            return null;
        }

        if (!pertenecenAlMismoHotel(habitaciones)) {
            return null;
        }

        // Validar la capacidad según el nuevo número de personas
        if (!validarCapacidad(
                habitaciones,
                nuevosDatos.getNumeroPersonas()
        )) {

            return null;
        }

        LocalDate fechaEntrada = nuevosDatos.getFechaEntrada();
        LocalDate fechaSalida = nuevosDatos.getFechaSalida();

        if (!validarFechas(fechaEntrada, fechaSalida)) {

            throw new FechaReservaInvalidaException(
                    "Las fechas de la reserva no son válidas."
            );
        }

        // Comprobar disponibilidad ignorando la propia reserva
        for (Habitacion habitacion : habitaciones) {

            if (!habitacionController.estaHabitacionDisponible(
                    habitacion,
                    fechaEntrada,
                    fechaSalida,
                    idReserva
            )) {

                throw new HabitacionNoDisponibleException(
                        "La habitación "
                                + habitacion.getNumeroHabitacion()
                                + " no está disponible "
                                + "para las fechas seleccionadas."
                );
            }
        }

        double importeTotal = calcularImporte(
                fechaEntrada,
                fechaSalida,
                habitaciones
        );

        nuevosDatos.setImporteTotal(importeTotal);

        // Conservar el estado original de la reserva
        nuevosDatos.setEstado(reservaOriginal.getEstado());

        return datos.modificarReserva(
                idReserva,
                nuevosDatos,
                habitaciones
        );
    }

    // Buscar reservas por cliente
    public List<Reserva> buscarReservasPorCliente(int idCliente) {

        return datos.buscarReservasPorCliente(idCliente);
    }

    // Buscar reservas por hotel
    public List<Reserva> buscarReservasPorHotel(int idHotel) {

        return datos.buscarReservasPorHotel(idHotel);
    }

    // Buscar reservas por fecha de entrada
    public List<Reserva> buscarReservasPorFechaEntrada(
            LocalDate fechaEntrada) {

        return datos.buscarReservasPorFechaEntrada(fechaEntrada);
    }

    // Buscar reservas por fecha de salida
    public List<Reserva> buscarReservasPorFechaSalida(
            LocalDate fechaSalida) {

        return datos.buscarReservasPorFechaSalida(fechaSalida);
    }

    // Buscar reservas por estado
    public List<Reserva> buscarReservasPorEstado(
            EstadoReserva estado) {

        return datos.buscarReservasPorEstado(estado);
    }

    // Comprobar la capacidad total de las habitaciones
    private boolean validarCapacidad(
            List<Habitacion> habitaciones,
            int numeroPersonas) {

        int capacidadTotal = 0;

        for (Habitacion habitacion : habitaciones) {

            capacidadTotal += habitacion.getCapacidad();
        }

        return capacidadTotal >= numeroPersonas;
    }

    // Comprobar si hay habitaciones duplicadas
    private boolean hayHabitacionesDuplicadas(
            List<Habitacion> habitaciones) {

        Set<Integer> idsHabitaciones = new HashSet<>();

        for (Habitacion habitacion : habitaciones) {

            if (!idsHabitaciones.add(
                    habitacion.getIdHabitacion()
            )) {

                return true;
            }
        }

        return false;
    }

    // Comprobar si hay habitaciones nulas
    private boolean hayHabitacionesNulas(
            List<Habitacion> habitaciones) {

        for (Habitacion habitacion : habitaciones) {

            if (habitacion == null) {
                return true;
            }
        }

        return false;
    }

    // Comprobar que todas las habitaciones sean del mismo hotel
    private boolean pertenecenAlMismoHotel(
            List<Habitacion> habitaciones) {

        int idHotel = habitaciones.getFirst().getIdHotel();

        for (Habitacion habitacion : habitaciones) {

            if (habitacion.getIdHotel() != idHotel) {

                return false;
            }
        }

        return true;
    }

    // Eliminar una reserva
    public boolean eliminarReserva(int idReserva) {

        return datos.eliminarReserva(idReserva);
    }
}

