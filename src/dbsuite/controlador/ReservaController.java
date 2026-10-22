package dbsuite.controlador;

import dbsuite.modelo.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ReservaController
{
    private Datos datos;
    private HabitacionController habitacionController;

    public ReservaController(Datos datos)
    {
        this.datos = datos;
        this.habitacionController = new HabitacionController(datos);
    }

    public List<Reserva> listarReservas()
    {
        return datos.getReservas();
    }

    public Reserva buscarReservaPorId(int idReserva)
    {
        for (Reserva reserva : datos.getReservas())
        {
            if (reserva.getIdReserva() == idReserva)
            {
                return reserva;
            }
        }

        return null;
    }

    public double calcularImporte(
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            List<Habitacion> habitaciones)
    {
        long noches = ChronoUnit.DAYS.between(
                fechaEntrada,
                fechaSalida
        );

        double precioPorNocheTotal = 0;

        for (Habitacion habitacion : habitaciones)
        {
            precioPorNocheTotal += habitacion.getPrecioPorNoche();
        }

        return noches * precioPorNocheTotal;
    }

    public boolean validarFechas(
            LocalDate fechaEntrada,
            LocalDate fechaSalida)
    {
        return fechaSalida.isAfter(fechaEntrada);
    }

    public boolean crearReserva(
            int idReserva,
            Cliente cliente,
            Hotel hotel,
            LocalDate fechaEntrada,
            LocalDate fechaSalida,
            int numeroPersonas,
            List<Habitacion> habitaciones)
            throws FechaReservaInvalidaException,
            HabitacionNoDisponibleException
    {
        if (buscarReservaPorId(idReserva) != null)
        {
            return false;
        }

        if (numeroPersonas <= 0)
        {
            return false;
        }

        if (cliente == null || hotel == null)
        {
            return false;
        }

        if (!datos.getClientes().contains(cliente)
                || !datos.getHoteles().contains(hotel))
        {
            return false;
        }

        if (habitaciones == null
                || habitaciones.isEmpty()
                || hayHabitacionesNulas(habitaciones))
        {
            return false;
        }

        if (hayHabitacionesDuplicadas(habitaciones))
        {
            return false;
        }

        if (!validarCapacidad(habitaciones, numeroPersonas))
        {
            return false;
        }

        if (fechaEntrada == null || fechaSalida == null)
        {
            throw new FechaReservaInvalidaException(
                    "Las fechas de entrada y salida son obligatorias."
            );
        }

        if (!validarFechas(fechaEntrada, fechaSalida))
        {
            throw new FechaReservaInvalidaException(
                    "Fechas inválidas. Entrada: "
                            + fechaEntrada
                            + ", salida: "
                            + fechaSalida
            );
        }

        for (Habitacion habitacion : habitaciones)
        {
            if (habitacion.getHotel() != hotel)
            {
                return false;
            }

            if (!habitacionController.estaHabitacionDisponible(
                    habitacion,
                    fechaEntrada,
                    fechaSalida))
            {
                throw new HabitacionNoDisponibleException(
                        "La habitación "
                                + habitacion.getNumeroHabitacion()
                                + " no está disponible para las fechas seleccionadas."
                );
            }
        }

        double importeTotal = calcularImporte(
                fechaEntrada,
                fechaSalida,
                habitaciones
        );

        Reserva reserva = new Reserva(
                idReserva,
                cliente,
                hotel,
                fechaEntrada,
                fechaSalida,
                numeroPersonas,
                importeTotal,
                EstadoReserva.CONFIRMADA
        );

        reserva.setHabitaciones(habitaciones);

        datos.agregarReserva(reserva);

        return true;
    }

    public boolean cancelarReserva(int idReserva)
            throws ReservaNoEncontradaException
    {
        Reserva reserva = buscarReservaPorId(idReserva);

        if (reserva == null)
        {
            throw new ReservaNoEncontradaException(
                    "No se ha encontrado una reserva con el ID "
                            + idReserva
            );
        }

        if (reserva.getEstado() == EstadoReserva.CANCELADA)
        {
            return false;
        }

        reserva.setEstado(EstadoReserva.CANCELADA);

        return true;
    }

    public boolean modificarReserva(
            int idReserva,
            Reserva nuevosDatos)
            throws ReservaNoEncontradaException,
            FechaReservaInvalidaException,
            HabitacionNoDisponibleException
    {
        Reserva reserva = buscarReservaPorId(idReserva);

        if (reserva == null)
        {
            throw new ReservaNoEncontradaException(
                    "No se ha encontrado una reserva con el ID "
                            + idReserva
            );
        }

        if (nuevosDatos == null)
        {
            return false;
        }

        if (nuevosDatos.getNumeroPersonas() <= 0)
        {
            return false;
        }

        if (nuevosDatos.getCliente() == null
                || nuevosDatos.getHotel() == null)
        {
            return false;
        }

        if (!datos.getClientes().contains(nuevosDatos.getCliente())
                || !datos.getHoteles().contains(nuevosDatos.getHotel()))
        {
            return false;
        }

        if (nuevosDatos.getHabitaciones() == null
                || nuevosDatos.getHabitaciones().isEmpty()
                || hayHabitacionesNulas(
                        nuevosDatos.getHabitaciones()))
        {
            return false;
        }

        if (hayHabitacionesDuplicadas(
                nuevosDatos.getHabitaciones()))
        {
            return false;
        }

        if (!validarCapacidad(
                nuevosDatos.getHabitaciones(),
                nuevosDatos.getNumeroPersonas()))
        {
            return false;
        }

        if (nuevosDatos.getFechaEntrada() == null
                || nuevosDatos.getFechaSalida() == null)
        {
            throw new FechaReservaInvalidaException(
                    "Las fechas de entrada y salida son obligatorias."
            );
        }

        if (!validarFechas(
                nuevosDatos.getFechaEntrada(),
                nuevosDatos.getFechaSalida()))
        {
            throw new FechaReservaInvalidaException(
                    "Fechas inválidas. Entrada: "
                            + nuevosDatos.getFechaEntrada()
                            + ", salida: "
                            + nuevosDatos.getFechaSalida()
            );
        }

        for (Habitacion habitacion
                : nuevosDatos.getHabitaciones())
        {
            if (habitacion.getHotel()
                    != nuevosDatos.getHotel())
            {
                return false;
            }

            if (!habitacionController.estaHabitacionDisponible(
                    habitacion,
                    nuevosDatos.getFechaEntrada(),
                    nuevosDatos.getFechaSalida(),
                    idReserva))
            {
                throw new HabitacionNoDisponibleException(
                        "La habitación "
                                + habitacion.getNumeroHabitacion()
                                + " no está disponible para las fechas seleccionadas."
                );
            }
        }

        double nuevoImporte = calcularImporte(
                nuevosDatos.getFechaEntrada(),
                nuevosDatos.getFechaSalida(),
                nuevosDatos.getHabitaciones()
        );

        reserva.setCliente(
                nuevosDatos.getCliente()
        );

        reserva.setHotel(
                nuevosDatos.getHotel()
        );

        reserva.setFechaEntrada(
                nuevosDatos.getFechaEntrada()
        );

        reserva.setFechaSalida(
                nuevosDatos.getFechaSalida()
        );

        reserva.setNumeroPersonas(
                nuevosDatos.getNumeroPersonas()
        );

        reserva.setHabitaciones(
                nuevosDatos.getHabitaciones()
        );

        reserva.setImporteTotal(nuevoImporte);

        return true;
    }

    public List<Reserva> buscarReservasPorCliente(
            int idCliente)
    {
        List<Reserva> encontradas = new ArrayList<>();

        for (Reserva reserva : datos.getReservas())
        {
            if (reserva.getCliente().getIdCliente()
                    == idCliente)
            {
                encontradas.add(reserva);
            }
        }

        return encontradas;
    }

    public List<Reserva> buscarReservasPorHotel(
            int idHotel)
    {
        List<Reserva> encontradas = new ArrayList<>();

        for (Reserva reserva : datos.getReservas())
        {
            if (reserva.getHotel().getIdHotel()
                    == idHotel)
            {
                encontradas.add(reserva);
            }
        }

        return encontradas;
    }

    public List<Reserva> buscarReservasPorFechaEntrada(
            LocalDate fechaEntrada)
    {
        List<Reserva> encontradas = new ArrayList<>();

        for (Reserva reserva : datos.getReservas())
        {
            if (reserva.getFechaEntrada().equals(fechaEntrada))
            {
                encontradas.add(reserva);
            }
        }

        return encontradas;
    }

    public List<Reserva> buscarReservasPorFechaSalida(
            LocalDate fechaSalida)
    {
        List<Reserva> encontradas = new ArrayList<>();

        for (Reserva reserva : datos.getReservas())
        {
            if (reserva.getFechaSalida().equals(fechaSalida))
            {
                encontradas.add(reserva);
            }
        }

        return encontradas;
    }

    public List<Reserva> buscarReservasPorEstado(
            EstadoReserva estado)
    {
        List<Reserva> encontradas = new ArrayList<>();

        for (Reserva reserva : datos.getReservas())
        {
            if (reserva.getEstado() == estado)
            {
                encontradas.add(reserva);
            }
        }

        return encontradas;
    }

    private boolean validarCapacidad(
            List<Habitacion> habitaciones,
            int numeroPersonas)
    {
        int capacidadTotal = 0;

        for (Habitacion habitacion : habitaciones)
        {
            capacidadTotal += habitacion.getCapacidad();
        }

        return capacidadTotal >= numeroPersonas;
    }

    private boolean hayHabitacionesDuplicadas(
            List<Habitacion> habitaciones)
    {
        Set<Integer> idsHabitaciones = new HashSet<>();

        for (Habitacion habitacion : habitaciones)
        {
            if (!idsHabitaciones.add(
                    habitacion.getIdHabitacion()))
            {
                return true;
            }
        }

        return false;
    }

    private boolean hayHabitacionesNulas(
            List<Habitacion> habitaciones)
    {
        for (Habitacion habitacion : habitaciones)
        {
            if (habitacion == null)
            {
                return true;
            }
        }

        return false;
    }
}
