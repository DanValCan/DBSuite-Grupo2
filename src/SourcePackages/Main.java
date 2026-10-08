import SourcePackages.*;

void main()
{
    Hotel hotel1 = new Hotel(1, "SourcePackages.Hotel desilusión", "Palma", "07010");
    System.out.println(hotel1);

    Reserva reserva1 = new Reserva(1, LocalDate.of(2026, 10, 8),
            LocalDate.of(2026,10,10), 2,
            153.0, EstadoReserva.CONFIRMADA);
    System.out.println(reserva1);

    Cliente cliente1 = new Cliente(1, "Pepito", "Palotes", "+3481743647",
            "pepito23@palotes.com", "07008", TipoDocumento.DNI, "413243456T");
    System.out.println(cliente1);
}
