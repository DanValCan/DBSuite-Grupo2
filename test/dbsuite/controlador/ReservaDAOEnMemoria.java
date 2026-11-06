package dbsuite.controlador;

import dbsuite.modelo.EstadoReserva;
import dbsuite.modelo.Reserva;
import dbsuite.modelo.dao.ReservaDAO;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class ReservaDAOEnMemoria implements ReservaDAO
{
    private final List<Reserva> reservas = new ArrayList<>();
    private int siguienteId = 1;

    List<Reserva> getReservas()
    {
        return reservas;
    }

    void agregar(Reserva reserva)
    {
        reservas.add(reserva);
    }

    @Override
    public void insertar(Reserva reserva)
    {
        reserva.setIdReserva(siguienteId++);
        reservas.add(reserva);
    }

    @Override
    public boolean actualizar(Reserva reserva)
    {
        for (int i = 0; i < reservas.size(); i++)
        {
            if (reservas.get(i).getIdReserva() == reserva.getIdReserva())
            {
                reservas.set(i, reserva);
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean cancelar(int idReserva)
    {
        Reserva reserva = buscarPorId(idReserva);

        if (reserva == null)
        {
            return false;
        }

        reserva.setEstado(EstadoReserva.CANCELADA);
        return true;
    }

    @Override
    public Reserva buscarPorId(int idReserva)
    {
        for (Reserva reserva : reservas)
        {
            if (reserva.getIdReserva() == idReserva)
            {
                return reserva;
            }
        }

        return null;
    }

    @Override
    public List<Reserva> listar()
    {
        return new ArrayList<>(reservas);
    }

    @Override
    public List<Reserva> buscarPorCliente(int idCliente)
    {
        List<Reserva> encontradas = new ArrayList<>();

        for (Reserva reserva : reservas)
        {
            if (reserva.getCliente().getIdCliente() == idCliente)
            {
                encontradas.add(reserva);
            }
        }

        return encontradas;
    }

    @Override
    public List<Reserva> buscarPorHotel(int idHotel)
    {
        List<Reserva> encontradas = new ArrayList<>();

        for (Reserva reserva : reservas)
        {
            if (reserva.getHotel() != null
                    && reserva.getHotel().getIdHotel() == idHotel)
            {
                encontradas.add(reserva);
            }
        }

        return encontradas;
    }

    @Override
    public List<Reserva> buscarPorEstado(EstadoReserva estado)
    {
        List<Reserva> encontradas = new ArrayList<>();

        for (Reserva reserva : reservas)
        {
            if (reserva.getEstado() == estado)
            {
                encontradas.add(reserva);
            }
        }

        return encontradas;
    }

    @Override
    public List<Reserva> buscarPorFechaEntrada(LocalDate fechaEntrada)
    {
        List<Reserva> encontradas = new ArrayList<>();

        for (Reserva reserva : reservas)
        {
            if (reserva.getFechaEntrada().equals(fechaEntrada))
            {
                encontradas.add(reserva);
            }
        }

        return encontradas;
    }

    @Override
    public List<Reserva> buscarPorFechaSalida(LocalDate fechaSalida)
    {
        List<Reserva> encontradas = new ArrayList<>();

        for (Reserva reserva : reservas)
        {
            if (reserva.getFechaSalida().equals(fechaSalida))
            {
                encontradas.add(reserva);
            }
        }

        return encontradas;
    }
}
